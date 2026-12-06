# Unity-Editor-Android-Port

Experimental Android launcher and compatibility-runtime project for Unity Hub/Editor workflows.

## Included
- Termux detection and launch.
- User-triggered Termux commands to prepare packages and install proot-distro.
- Optional Ubuntu installation and login through proot-distro.
- Native Android launcher screen.
- Project/file picker entry point.
- Android folder picker for the future Unity Build output.
- Wine runtime folder selection and persisted Android storage permission.
- Box64 runtime folder selection and persisted Android storage permission.
- Saved Box64 JIT preference.
- Service catalog for Wine, Box64, DXVK, vkd3d-proton, Vulkan, OpenGL, Unity Hub, licensing, Package Manager, and Build Pipeline.

## Termux setup
Install Termux separately, open it once, and enable **Settings → Allow external apps**. In this app, use **Preparar Termux** to install proot-distro and basic tools, then optionally install and enter Ubuntu. Commands run only after the corresponding button is tapped.

Termux is not bundled. proot-distro provides a userspace Linux environment, not a VM or root access. Wine/Box64 are not yet launched from this Termux environment.

## Runtime status
The app can remember folders selected for Wine and Box64, but it does **not** yet download, install, validate, or execute those runtimes. Box64 requires a compatible Linux x86-64 userspace and Wine environment to run Windows x86-64 programs. The JIT switch is currently a preference only.

Unity Hub/Editor execution, real service start/stop, process supervision, graphics translation, and the Unity Build pipeline still require implementation and device testing. Unity licensing must use official Unity flows.

See [ARCHITECTURE.md](ARCHITECTURE.md) for the runtime plan and compatibility constraints.

## Build the Android app
Open this repository in Android Studio with JDK 17 and Android SDK 35, then build the `app` module.
