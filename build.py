#!/usr/bin/env python3
"""手动构建管线：aapt2 link -> javac -> d8 -> 合入 dex -> zipalign -> apksigner。
不依赖 Gradle/网络，全部使用本机已装工具。"""
import os, shutil, subprocess, sys, zipfile

ROOT = os.path.dirname(os.path.abspath(__file__))
SDK = r"C:\Users\yuanhua\AppData\Local\Android\Sdk"
BT = os.path.join(SDK, "build-tools", "34.0.0")
ANDROID_JAR = os.path.join(SDK, "platforms", "android-23", "android.jar")
JDK = r"C:\Users\yuanhua\.jdks\corretto-17.0.21.1"
JAVAC = os.path.join(JDK, "bin", "javac.exe")
KEYTOOL = os.path.join(JDK, "bin", "keytool.exe")
JAVA = os.path.join(JDK, "bin", "java.exe")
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
    run([os.path.join(BT, "aapt2.exe"), "compile", "--dir", os.path.join(ROOT, "res"), "-o", flat])
    unaligned = os.path.join(BUILD, "app-unaligned.apk")
    run([os.path.join(BT, "aapt2.exe"), "link",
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
    run([os.path.join(BT, "zipalign.exe"), "-f", "4", unaligned, aligned])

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
