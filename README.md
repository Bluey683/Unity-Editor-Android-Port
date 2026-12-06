# Unity-Editor-Android-Port

Experimental Android launcher and compatibility-runtime project for Unity Hub/Editor workflows.

## Included in this first scaffold
- Native Android launcher screen.
- Project/file picker entry point.
- Android folder picker to choose the output location for a future Unity Build.
- Planned service catalog for Wine, Box64, DXVK, vkd3d-proton, Vulkan, OpenGL, Unity Hub, licensing, Package Manager, and Build Pipeline.
- Android Gradle project structure.

## Not implemented yet
The current code does **not** run Unity Hub or Unity Editor. Wine, Box64, DXVK, vkd3d-proton, the Wine explorer.exe bridge, real service start/stop controls, process supervision, and the Unity Build pipeline still need implementation and device testing.

See [ARCHITECTURE.md](ARCHITECTURE.md) for the implementation plan and compatibility constraints.

## Build the Android shell
Open this repository in Android Studio with JDK 17 and Android SDK 35, then build the `app` module.
