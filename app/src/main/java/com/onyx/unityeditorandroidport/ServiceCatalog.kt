package com.onyx.unityeditorandroidport

data class RuntimeService(val name: String, val description: String, val initialState: String = "Não instalado")

/** Descriptive catalog only: this scaffold does not launch runtime processes. */
object ServiceCatalog {
    val items = listOf(
        RuntimeService("Termux", "Terminal Linux ARM64 externo; integração por intents e comandos solicitados pelo usuário", "Integração disponível; requer Termux instalado"),
        RuntimeService("proot-distro", "Gerencia distribuições Linux dentro do Termux, sem root", "Instalação solicitada pelo usuário"),
        RuntimeService("Wine", "Runtime de compatibilidade Windows; requer build e bibliotecas compatíveis com Android/ARM64", "Pasta não configurada"),
        RuntimeService("Box64", "Traduz binários Linux x86-64 para ARM64; precisa de userspace e bibliotecas compatíveis", "Pasta não configurada"),
        RuntimeService("Box64 JIT", "Preferência salva no app; recompilador real ainda não integrado", "Preferência disponível"),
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
