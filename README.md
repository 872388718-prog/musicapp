# 音乐广场 Android

一个围绕 MusicSquare 网页端制作的 Android 应用外壳，提供音乐软件常见的发现页、搜索入口、歌单卡片、底部导航和迷你播放栏。点击搜索或推荐内容后进入 MusicSquare 在线搜索与播放页面。

## 构建

使用 Android Studio 打开此目录，安装 Android SDK 35 后同步 Gradle，并运行 `app` 模块。最低支持 Android 6.0（API 23）。

## 云端生成 APK

仓库带有 GitHub Actions 工作流 `.github/workflows/android-apk.yml`。把项目文件提交并推送到 GitHub 后，在仓库的 **Actions → Build Android APK → Run workflow** 启动构建。构建完成后，从运行结果的 **Artifacts** 下载 `MusicSquare-debug-apk`，解压得到 `app-debug.apk`，再传到 Android 手机上安装。推送到 `main` 或 `master` 分支也会自动构建。

## 使用说明

在线搜索和播放需要网络连接，并由 MusicSquare 网页提供。请遵守各音乐平台的版权与服务条款；此应用不包含或分发音乐文件。
