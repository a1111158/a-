# 车载热点

一个轻量的横屏 Android 热点设置入口，启动后自动打开系统热点设置页，并提供大按钮作为备用入口，适合车机触屏操作。

## 构建

需要 Java 17、Gradle 8.9 和 Android SDK 35：

```sh
gradle assembleDebug
```

APK 输出在 `app/build/outputs/apk/debug/app-debug.apk`。也可以在 GitHub Actions 的 **Build HotspotSwitch APK** 工作流中手动运行，下载 `hotspot-switch-debug` 构建产物。

应用没有使用 JNI 或第三方原生库，构建出的 APK 可安装在 32 位 ARM（armeabi-v7a）设备上，也兼容 64 位设备；最低支持 Android 5.0（API 21）。

## 热点开关说明

Android 通常不允许普通第三方应用直接开关系统 Wi-Fi 热点。启动应用后会自动打开系统的网络共享/热点设置页，用户仍需在系统页面手动开启或关闭热点；如果设备没有该页面，则打开无线网络设置。应用内按钮可再次打开设置页。无需 root 或额外权限。