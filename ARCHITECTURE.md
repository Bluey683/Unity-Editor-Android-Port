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
4. Box64 JIT dynamic recompiler configuration, executable-memory capability checks, and a safe interpreter/fallback path.
4. Vulkan capability and driver detection.
5. DXVK and vkd3d-proton integration.
6. Unity Hub/Editor installation, licensing, and version discovery.
7. Project import and editor lifecycle management.
8. Unity Build invocation and export to the selected folder.
9. Wine explorer.exe integration and Android Storage Access Framework bridge.
10. Service health, dependency ordering, logs, graceful shutdown, and child-process cleanup.

## Compatibility constraints
- Box64 is not a Windows compatibility layer; Wine and a compatible userspace are also needed.
- JIT is intended for Box64's x86-64-to-ARM64 dynamic recompilation. Android/device memory protections may prevent or limit executable-memory mappings; runtime capability checks and a non-JIT fallback are required.
- The JIT switch currently stores a user preference only. It does not enable a working JIT engine until Box64 is integrated.
- DXVK and vkd3d-proton require a working Vulkan implementation and compatible drivers.
- D3D11 and D3D12 are translation paths, not native Android Direct3D support.
- OpenGL ES on Android does not guarantee that a desktop Unity Editor build can use it.
- Running Unity Hub/Editor on Android through Wine/Box64 is experimental and is not guaranteed across devices or Unity versions.
- Licensing must use official Unity flows; this project will not bypass licensing.
- The service catalog is descriptive only. No runtime service is started by this scaffold.

## Build
Open the repository in Android Studio with JDK 17 and Android SDK 35, then build the app module.
