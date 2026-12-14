#!/usr/bin/env python3
"""手动构建管线：aapt2 link -> javac -> d8 -> 合入 dex -> zipalign -> apksigner。
不依赖 Gradle/网络，全部使用本机已装工具。"""
import os, re, shutil, subprocess, sys, zipfile

ROOT = os.path.dirname(os.path.abspath(__file__))

def exe(name):
    return name + (".exe" if os.name == "nt" else "")

def first_existing(paths):
    for p in paths:
        if p and os.path.exists(p):
            return p
    return paths[0]

# Android SDK：环境变量 > 作者 Windows 路径 > 常见 Linux/macOS 路径
SDK = first_existing([
    os.environ.get("ANDROID_SDK_ROOT"),
    os.environ.get("ANDROID_HOME"),
    r"C:\Users\yuanhua\AppData\Local\Android\Sdk",
    os.path.expanduser("~/Android/Sdk"),
    "/opt/android-sdk",
    "/usr/lib/android-sdk",
])

# Build Tools：优先 34.0.0，否则选已安装的最高稳定版（跳过 rc 预览版）
def pick_build_tools(sdk):
    base = os.path.join(sdk, "build-tools")
    if not os.path.isdir(base):
        return os.path.join(base, "34.0.0")
    found = []
    for name in os.listdir(base):
        m = re.match(r"^(\d+)\.(\d+)\.(\d+)$", name)
        if m and os.path.isfile(os.path.join(base, name, exe("aapt2"))):
            found.append((tuple(map(int, m.groups())), name))
    for ver, name in found:
        if ver == (34, 0, 0):
            return os.path.join(base, name)
    return os.path.join(base, max(found)[1]) if found else os.path.join(base, "34.0.0")

BT = pick_build_tools(SDK)
AAPT2 = os.path.join(BT, exe("aapt2"))
ZIPALIGN = os.path.join(BT, exe("zipalign"))

# android.jar：优先 android-23，否则用已安装的最高版本
def pick_android_jar(sdk):
    preferred = os.path.join(sdk, "platforms", "android-23", "android.jar")
    if os.path.exists(preferred):
        return preferred
    base = os.path.join(sdk, "platforms")
    found = []
    if os.path.isdir(base):
        for name in os.listdir(base):
            m = re.match(r"^android-(\d+)$", name)
            jar = os.path.join(base, name, "android.jar")
            if m and os.path.exists(jar):
                found.append((int(m.group(1)), jar))
    return max(found)[1] if found else preferred

ANDROID_JAR = pick_android_jar(SDK)

# JDK：作者 Windows 路径 > JAVA_HOME > PATH 中的 javac 反推
def pick_jdk():
    win = r"C:\Users\yuanhua\.jdks\corretto-17.0.21.1"
    if os.path.isfile(os.path.join(win, "bin", exe("javac"))):
        return win
    jhome = os.environ.get("JAVA_HOME")
    if jhome and os.path.isfile(os.path.join(jhome, "bin", exe("javac"))):
        return jhome
    javac_path = shutil.which("javac")
    if javac_path:
        return os.path.dirname(os.path.dirname(os.path.realpath(javac_path)))
    return win

JDK = pick_jdk()
JAVAC = os.path.join(JDK, "bin", exe("javac"))
KEYTOOL = os.path.join(JDK, "bin", exe("keytool"))
JAVA = os.path.join(JDK, "bin", exe("java"))
D8_JAR = os.path.join(BT, "lib", "d8.jar")
APKSIGNER_JAR = os.path.join(BT, "lib", "apksigner.jar")

BUILD = os.path.join(ROOT, "build")
OUT_APK = os.path.join(ROOT, "qing-launcher.apk")
KS = os.path.join(ROOT, "debug.keystore")

def run(cmd, **kw):
    print("+", " ".join('"%s"' % c if " " in c else c for c in cmd))
    subprocess.run(cmd, check=True, **kw)

def main():
    shutil.rmtree(BUILD, ignore_errors=True)
    os.makedirs(os.path.join(BUILD, "gen"))
    os.makedirs(os.path.join(BUILD, "classes"))
    os.makedirs(os.path.join(BUILD, "dex"))

    # 1. 编译资源并生成 R.java
    flat = os.path.join(BUILD, "res.zip")
    run([AAPT2, "compile", "--dir", os.path.join(ROOT, "res"), "-o", flat])
    unaligned = os.path.join(BUILD, "app-unaligned.apk")
    run([AAPT2, "link",
         "-o", unaligned,
         "-I", ANDROID_JAR,
         "--manifest", os.path.join(ROOT, "AndroidManifest.xml"),
         "-A", os.path.join(ROOT, "assets"),
         "--java", os.path.join(BUILD, "gen"),
         flat])

    # 2. 编译 Java
    sources = []
    for base in (os.path.join(ROOT, "src"), os.path.join(BUILD, "gen")):
        for dp_, _, fns in os.walk(base):
            sources += [os.path.join(dp_, f) for f in fns if f.endswith(".java")]
    run([JAVAC, "-encoding", "UTF-8", "-source", "8", "-target", "8",
         "-cp", ANDROID_JAR, "-d", os.path.join(BUILD, "classes")] + sources)

    # 3. dex
    classes = []
    for dp_, _, fns in os.walk(os.path.join(BUILD, "classes")):
        classes += [os.path.join(dp_, f) for f in fns if f.endswith(".class")]
    run([JAVA, "-cp", D8_JAR, "com.android.tools.r8.D8",
         "--min-api", "23", "--lib", ANDROID_JAR,
         "--output", os.path.join(BUILD, "dex")] + classes)

    # 4. dex 合入 apk
    with zipfile.ZipFile(unaligned, "a", zipfile.ZIP_DEFLATED) as z:
        z.write(os.path.join(BUILD, "dex", "classes.dex"), "classes.dex")

    # 5. 对齐
    aligned = os.path.join(BUILD, "app-aligned.apk")
    run([ZIPALIGN, "-f", "4", unaligned, aligned])

    # 6. 签名（首次生成 keystore）
    if not os.path.exists(KS):
        run([KEYTOOL, "-genkeypair", "-keystore", KS, "-alias", "launcher",
             "-keyalg", "RSA", "-keysize", "2048", "-validity", "10000",
             "-storepass", "android", "-keypass", "android",
             "-dname", "CN=QingLauncher, O=Personal, C=CN"])
    if os.path.exists(OUT_APK):
        os.remove(OUT_APK)
    run([JAVA, "-cp", APKSIGNER_JAR, "com.android.apksigner.ApkSignerTool", "sign",
         "--ks", KS, "--ks-pass", "pass:android", "--key-pass", "pass:android",
         "--out", OUT_APK, aligned])
    run([JAVA, "-cp", APKSIGNER_JAR, "com.android.apksigner.ApkSignerTool", "verify",
         "--print-certs", OUT_APK])
    print("BUILD_OK", OUT_APK)

if __name__ == "__main__":
    main()
