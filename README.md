# Komi Store

<div align="center">
  <img src="media-resources/app_icon.png" width="160" alt="Komi Store app icon" />
</div>

Komi Store 是一个面向 GitHub、Codeberg 及其他 Forgejo / Gitea 平台 Release 的跨平台应用商店客户端，用于发现、浏览并安装开源软件。

当前版本：**1.10.0**（versionCode 27，arm64-v8a）

---

## 功能

- **智能发现**：最近发布、热门应用浏览
- **Release 浏览器**：版本列表、更新日志与资产下载
- **下载镜像系统**：镜像测速、手动选择、失败自动切换
- **应用管理**：已安装应用检测、重新绑定仓库、自更新
- **详情页**：截图、README 渲染、评分与评论
- **收藏与稍后查看**、**本地偏好设置**
- **多语言**：14 种语言本地化
- **网络与性能优化**

---

## 最近版本变更

| 版本 | 变更内容 |
|---|---|
| 1.10.0 (27) | 基础依赖统一到最新：Gradle 9.8.1、AGP 9.4.1、Kotlin 2.4.20、compileSdk/targetSdk 37、JDK 17；中版本升级 |
| 1.9.7 (26) | 支持从 fork 源自更新；release 签名改为可配置（支持外部 keystore 参数） |
| 1.9.6 | 允许将已安装应用重新绑定到其他仓库 |
| 1.9.5 | 库页新增半屏镜像选择器、默认镜像加速、仅保留 arm64-v8a |

---

## 构建

统一构建环境：

- JDK 17
- Android SDK Platform 37（Build Tools 37.0.0）
- Gradle 9.8.1（wrapper 已内置）
- Kotlin 2.4.20 / AGP 9.4.1

产出 Release APK：

```bash
export JAVA_HOME=/path/to/jdk17
export ANDROID_HOME=/path/to/android-sdk

./gradlew :androidApp:assembleRelease \
  -PkomiKeystorePath=/path/to/release.jks \
  -PkomiStorePassword=****** \
  -PkomiKeyAlias=****** \
  -PkomiKeyPassword=******
```

未传签名参数时产出未签名 APK；产物路径：`androidApp/build/outputs/apk/release/androidApp-release.apk`。

---

## 截图

| 1 | 2 | 3 | 4 | 5 | 6 |
| --- | --- | --- | --- | --- | --- |
| ![](media-resources/screenshots/mobile/01.jpg) | ![](media-resources/screenshots/mobile/02.jpg) | ![](media-resources/screenshots/mobile/03.jpg) | ![](media-resources/screenshots/mobile/04.jpg) | ![](media-resources/screenshots/mobile/05.jpg) | ![](media-resources/screenshots/mobile/06.jpg) |

---

## 免责声明

Komi Store 仅用于发现并下载第三方开发者已公开发布的 Release 资产。下载内容的安全性、合法性由对应作者与分发方负责；用户需自行判断并安装，本项目不对任何第三方安装包做担保。
