package com.onyx.unityeditorandroidport

data class RuntimeService(val name: String, val description: String, val initialState: String = "Não instalado")

/** Descriptive catalog only: this scaffold does not launch runtime processes. */
object ServiceCatalog {
    val items = listOf(
        RuntimeService("Wine", "Compatibilidade com APIs do Windows"),
        RuntimeService("Box64", "Tradução de binários Linux x86-64 em ARM64"),
        RuntimeService("Box64 JIT", "Recompilação dinâmica de código x86-64 para ARM64; depende de permissões de memória executável e suporte do dispositivo"),
        RuntimeService("DXVK", "Direct3D 9/10/11 para Vulkan"),
        RuntimeService("vkd3d-proton", "Direct3D 12 para Vulkan"),
        RuntimeService("Vulkan", "Backend Vulkan do dispositivo"),
        RuntimeService("OpenGL / OpenGL ES", "Backend OpenGL disponível no dispositivo"),
        RuntimeService("Unity Hub", "Gerenciamento de projetos e versões do Editor"),
        RuntimeService("Unity Licensing", "Licenciamento oficial do Unity"),
        RuntimeService("Unity Package Manager", "Gerenciamento de pacotes"),
        RuntimeService("Unity Build Pipeline", "Geração de Builds para módulos instalados")
    )
}
