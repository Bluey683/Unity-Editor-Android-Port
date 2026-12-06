# Unity-Editor-Android-Port

Experimental Android launcher and compatibility-runtime project for Unity Hub/Editor workflows.

## Included
- Native Android launcher screen.
- Project/file picker entry point.
- Android folder picker for the future Unity Build output.
- Wine runtime folder selection and persisted Android storage permission.
- Box64 runtime folder selection and persisted Android storage permission.
- Saved Box64 JIT preference.
- Service catalog for Wine, Box64, DXVK, vkd3d-proton, Vulkan, OpenGL, Unity Hub, licensing, Package Manager, and Build Pipeline.

## Runtime status
The app can remember folders selected for Wine and Box64, but it does **not** yet download, install, validate, or execute those runtimes. Box64 requires a compatible Linux x86-64 userspace and Wine environment to run Windows x86-64 programs. The JIT switch is currently a preference only.

Unity Hub/Editor execution, real service start/stop, process supervision, graphics translation, and the Unity Build pipeline still require implementation and device testing. Unity licensing must use official Unity flows.

See [ARCHITECTURE.md](ARCHITECTURE.md) for the runtime plan and compatibility constraints.

## Build the Android app
Open this repository in Android Studio with JDK 17 and Android SDK 35, then build the `app` module.
