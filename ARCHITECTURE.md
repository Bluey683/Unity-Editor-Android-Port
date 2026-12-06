# Architecture and implementation status

## Included in this initial scaffold
- Native Android launcher screen.
- File selection entry point.
- Android folder picker for a user-selected Build output location.
- Descriptive catalog of planned services.
- Android Gradle project configuration.

## Runtime layers still to implement
1. Android process supervisor and persistent runtime storage.
2. ARM64 Wine build and Android integration.
3. Box64 build and compatible Linux userspace.
4. Vulkan capability and driver detection.
5. DXVK and vkd3d-proton integration.
6. Unity Hub/Editor installation, licensing, and version discovery.
7. Project import and editor lifecycle management.
8. Unity Build invocation and export to the selected folder.
9. Wine explorer.exe integration and Android Storage Access Framework bridge.
10. Service health, dependency ordering, logs, graceful shutdown, and child-process cleanup.

## Compatibility constraints
- Box64 is not a Windows compatibility layer; Wine and a compatible userspace are also needed.
- DXVK and vkd3d-proton require a working Vulkan implementation and compatible drivers.
- D3D11 and D3D12 are translation paths, not native Android Direct3D support.
- OpenGL ES on Android does not guarantee that a desktop Unity Editor build can use it.
- Running Unity Hub/Editor on Android through Wine/Box64 is experimental and is not guaranteed across devices or Unity versions.
- Licensing must use official Unity flows; this project will not bypass licensing.
- The service catalog is descriptive only. No runtime service is started by this scaffold.

## Build
Open the repository in Android Studio with JDK 17 and Android SDK 35, then build the app module.
