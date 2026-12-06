# Architecture and implementation status

## Included
- Termux app discovery and launch.
- Explicit Termux RUN_COMMAND integration for user-triggered setup commands.
- Optional Termux commands to update packages, install proot-distro/git/curl/wget, install Ubuntu, and open an Ubuntu login session.
- Native Android launcher screen.
- Project/file selection entry point.
- Android folder picker for the future Unity Build output.
- Wine and Box64 runtime folder selection using Android Storage Access Framework.
- Persisted read/write URI permissions and saved runtime folder references.
- Box64 JIT preference toggle.
- Descriptive service catalog.

## Runtime layers still to implement
- Detect and report Termux API/permission state more precisely; validate the installed Termux distribution and supported RUN_COMMAND service version.
- Add a managed, documented bridge for passing selected project folders into Termux without assuming Android shared-storage paths are directly executable.
1. Package or build a Wine distribution and its complete Android-compatible ARM64 userspace.
2. Package or build Box64 for Android ARM64, including its required libraries and configuration.
3. Connect the selected runtime folders to a process supervisor and launch Wine/Box64 safely.
4. Validate runtime binaries, ABI, dependencies, executable-memory support, and JIT availability before launch.
5. Create and manage Wine prefixes and Windows environment variables.
6. Vulkan capability and driver detection.
7. DXVK and vkd3d-proton integration.
8. Unity Hub/Editor installation, licensing, and version discovery.
9. Project import and editor lifecycle management.
10. Unity Build invocation and export to the selected folder.
11. Wine explorer.exe integration and Android Storage Access Framework bridge.
12. Service health, dependency ordering, logs, graceful shutdown, and child-process cleanup.

## Termux integration constraints
- Termux is a separate Android application; this project does not bundle or redistribute it.
- The user must install Termux, launch it once, and enable **Settings → Allow external apps** before RUN_COMMAND requests can work.
- Setup actions are explicit buttons; the app does not silently install packages or Linux distributions.
- Ubuntu under proot-distro is a userspace environment, not a virtual machine and not a substitute for Android ARM64 native binaries.
- proot-distro does not provide root access, a full kernel, or guaranteed support for all Wine/Box64 features. Runtime compatibility and JIT memory behavior must be tested on the device.
- Wine/Box64 execution is not yet wired to the selected Termux environment; the current buttons prepare Termux only.
 
## Compatibility constraints
- The app currently lets the user select and persist Wine and Box64 folders; it does not download, install, validate, or execute either runtime yet.
- Box64 translates Linux x86-64 binaries to ARM64. It is not itself a Windows compatibility layer; Wine and a compatible Linux userspace are also required.
- A Windows x86-64 application generally needs a compatible x86-64 Wine environment running through a translation layer such as Box64. A random Wine ARM64 folder is not sufficient.
- The Box64 JIT switch currently stores a user preference only. It does not enable a working JIT engine until Box64 is integrated and tested.
- Android/device memory protections may prevent or limit executable-memory mappings; runtime capability checks and a safe fallback are required.
- DXVK and vkd3d-proton require a working Vulkan implementation and compatible drivers.
- D3D11 and D3D12 are translation paths, not native Android Direct3D support.
- OpenGL ES on Android does not guarantee that a desktop Unity Editor build can use it.
- Running Unity Hub/Editor on Android through Wine/Box64 is experimental and is not guaranteed across devices or Unity versions.
- Licensing must use official Unity flows; this project will not bypass licensing.
- The service catalog is descriptive only. No runtime service is started by this scaffold.

## Build
Open the repository in Android Studio with JDK 17 and Android SDK 35, then build the app module.
