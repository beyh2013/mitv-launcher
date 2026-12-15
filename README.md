# 清爽桌面（QingLauncher）

一个面向 Android TV / 小米电视的轻量级桌面（Launcher）替代应用。项目不依赖 Gradle，使用本机 Android SDK 工具链通过 Python 脚本手工构建，最终产物为 `qing-launcher.apk`。

## 界面预览

<table>
  <tr>
    <td align="center"><b>桌面主页</b><br><img src="screenshots/01-home.jpg" width="640"></td>
    <td align="center"><b>壁纸设置</b><br><img src="screenshots/02-wallpaper-settings.jpg" width="640"></td>
  </tr>
  <tr>
    <td align="center"><b>动态壁纸列表</b><br><img src="screenshots/03-video-wallpapers.jpg" width="640"></td>
    <td align="center"><b>应用显示/隐藏</b><br><img src="screenshots/04-app-settings.jpg" width="640"></td>
  </tr>
  <tr>
    <td align="center" colspan="2"><b>图标设置</b><br><img src="screenshots/05-icon-settings.jpg" width="640"></td>
  </tr>
</table>

- 包名：`com.hua.tvlauncher`
- 版本：`1.0.2`（versionCode 3）
- 界面语言：中文
- 屏幕方向：强制横屏
- 最低系统版本：Android 6.0（API 23）

## 功能特性

### 桌面与导航

- 首页包含**信号源、应用、壁纸、桌面设置**四个标签栏，左右键切换标签，上下键在当前标签内选择。
- 信号源标签提供 HDMI1 / HDMI2 / HDMI3 / TV / DTMB 快捷入口，通过 `com.xiaomi.mitv.tvplayer` 的对应 Activity 跳转；未安装该播放器的设备会提示“无法切换信号源”。
- 应用标签展示已安装应用列表，支持：
  - 上下键选择、OK 启动应用；
  - 长按 OK 进入排序模式，上下键移动、OK 保存、返回取消；
  - 在“所有应用”页面隐藏 / 显示应用；
  - 在应用详情中卸载应用（系统应用或不可卸载应用会提示失败）。
- 全部操作围绕遥控器设计，不依赖触摸屏（Manifest 中 `touchscreen` 特性为 non-required）。

### 壁纸

- **静态壁纸**：来源为 APK 内置的 `assets/wallpapers/`，以及外部目录 `/sdcard/wallpager/static/`。支持 `jpg`、`jpeg`、`png`、`webp`、`bmp`。
- **动态壁纸**：从 `/sdcard/wallpager/movie/` 读取视频，使用 `VideoView` 循环播放；支持 `mp4`、`mkv`、`webm`、`avi`、`mov`、`ts`、`3gp`、`m4v`。
- 支持自动生成 / 清理视频缩略图缓存，设置项会在重启后自动恢复。

### 桌面设置

- Dock 图标大小调整（范围 32–1024，默认 64）。
- 是否显示应用名称开关。
- 壁纸选择、清除动态壁纸缓存。
- 所有设置通过 `SharedPreferences`（文件名 `launcher`）持久化，键包括：`wallpaper`、`wallpaper_source`、`video_source`、`app_order`、`app_hidden`、`dock_icon`、`dock_labels`。

## 遥控器操作

| 按键 | 通用行为 |
| --- | --- |
| 左 / 右 | 切换标签栏；在部分页面内切换焦点或调整数值 |
| 上 / 下 | 在当前标签内容中选择项目 |
| OK / 确定 | 确认、启动应用、应用壁纸 |
| 长按 OK | 在应用页进入排序模式 |
| 返回 | 退出当前页面 / 取消排序 / 关闭弹层 |
| 菜单 | 在桌面页打开快捷入口 |

各页面底部有操作提示文案，以实际界面显示为准。

## 目录结构

```text
.
├── AndroidManifest.xml              # 应用声明、权限、HOME/LEANBACK 启动入口
├── build.py                         # 手工构建管线（aapt2 → javac → d8 → zipalign → apksigner）
├── fix1.py                          # 反编译代码的一次性修复脚本（清理 this$0）
├── debug.keystore                   # 调试签名密钥（未纳入版本管理）
├── src/
│   └── com/hua/tvlauncher/
│       └── MainActivity.java        # 主界面与全部交互逻辑（由 Procyon 反编译后修复）
├── res/
│   ├── drawable-xhdpi/banner.png    # Leanback 横幅
│   ├── mipmap-xhdpi/ic_launcher.png # 应用图标
│   └── values/strings.xml           # 应用名称“清爽桌面”
├── assets/
│   └── wallpapers/                  # 内置静态壁纸（wp46.jpg ~ wp50.jpg）
├── screenshots/                     # README 界面预览图
└── qing-launcher.apk                # 构建产物（未纳入版本管理）
```

## 构建说明

### 环境要求

- Windows / Linux / macOS 均可（构建脚本自动探测工具链路径）
- Python 3.x
- JDK（脚本会依次尝试 Windows 默认路径、`JAVA_HOME`、`PATH` 中的 `javac`）
- Android SDK（脚本依次尝试 `ANDROID_SDK_ROOT`、`ANDROID_HOME`、常见安装目录）：
  - Build Tools：优先 `34.0.0`，否则取已安装的最高稳定版（需含 `aapt2`、`zipalign`、`d8.jar`、`apksigner.jar`）
  - Platform：优先 `android-23`（`android.jar`），否则取已安装的最高版本

> 一般不会手动改路径；若自动探测结果不符合预期，可设置 `ANDROID_HOME` / `JAVA_HOME` 环境变量覆盖。

### 构建步骤

```bash
python build.py
```

脚本依次执行：

1. `aapt2 compile` 编译 `res/` 资源并生成 `R.java`；
2. `aapt2 link` 链接 Manifest、资源与 `assets/`，生成未签名 APK；
3. `javac` 编译 `src/` 与生成的 Java 源码（source/target 8）；
4. `d8` 将 class 转换为 `classes.dex` 并合入 APK；
5. `zipalign` 做 4 字节对齐；
6. `apksigner` 使用 `debug.keystore` 签名并验证，输出 `qing-launcher.apk`。

如果 `debug.keystore` 不存在，脚本会自动生成（alias `launcher`，storepass / keypass 均为 `android`，有效期 10000 天）。**请妥善保管该密钥：丢失后无法对已安装应用进行同名签名更新。**

### 安装

```bash
adb install -r qing-launcher.apk
```

首次安装后可在“设置 → 应用 → 默认应用 → 桌面”中将本应用设为默认桌面；也可用命令设置：

```bash
adb shell cmd package set-home-activity com.hua.tvlauncher/com.hua.tvlauncher.MainActivity
```

## 自定义壁纸

将文件推送到电视的对应目录即可在“壁纸”标签中看到：

```bash
adb push wp01.jpg /sdcard/wallpager/static/
adb push demo.mp4 /sdcard/wallpager/movie/
```

目录不存在时可先创建：

```bash
adb shell mkdir -p /sdcard/wallpager/static /sdcard/wallpager/movie
```

## 技术实现说明

- `MainActivity.java` 是从已有 APK 反编译得到的 Java 代码（文件头标注 Procyon v0.6.0），`fix1.py` 用于清理反编译器产生的 `this$0` 引用。代码可读性有限，修改时建议以功能块为单位逐步验证。
- 不使用 Gradle / 第三方依赖，全部依赖本机 Android SDK 与 JDK 命令行工具。
- 桌面以 `HOME`、`DEFAULT`、`LAUNCHER`、`LEANBACK_LAUNCHER` 四类 Intent 注册，可同时作为电视桌面和普通应用启动。
- 申请了 `READ_EXTERNAL_STORAGE` 与 `WRITE_EXTERNAL_STORAGE` 权限，用于读取外部壁纸。

## 已知限制

- `targetSdkVersion` 为 23，未适配后续 Android 版本的存储权限与后台限制。
- 信号源功能依赖小米电视播放器组件，其他品牌设备无法使用。
- 构建脚本可自动探测 SDK / JDK 路径，但依赖本机已安装对应工具链，未内置自动下载。
- 签名密钥不入库；新克隆的仓库需要自行生成或提供 `debug.keystore`。

## 版本管理

仓库使用 Git 管理，`.gitignore` 已排除构建产物（`build/`、`*.apk`、`*.apk.idsig`、`*.dex`、`*.class`）、签名密钥（`*.keystore`、`*.jks`）、Python 缓存、IDE 配置及工具数据目录。

## 许可证

项目暂未声明开源许可证。如需公开分发或二次开发，请按需补充 `LICENSE` 文件。
