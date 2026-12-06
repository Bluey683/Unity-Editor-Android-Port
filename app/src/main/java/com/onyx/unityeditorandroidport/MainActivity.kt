package com.onyx.unityeditorandroidport

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var outputFolder: TextView
    private lateinit var wineRuntimeFolder: TextView
    private lateinit var box64RuntimeFolder: TextView
    private val folderRequest = 1001
    private val wineFolderRequest = 1003
    private val box64FolderRequest = 1004

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val page = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(28, 28, 28, 28); setBackgroundColor(0xFF111827.toInt()) }
        fun title(value: String) { page.addView(TextView(this).apply { text = value; textSize = 22f; setTextColor(0xFFFFFFFF.toInt()); setPadding(0, 18, 0, 8) }) }
        fun note(value: String) { page.addView(TextView(this).apply { text = value; textSize = 14f; setTextColor(0xFFD1D5DB.toInt()); setPadding(0, 4, 0, 8) }) }
        fun button(value: String, action: () -> Unit) { page.addView(Button(this).apply { text = value; setOnClickListener { action() } }, ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT) }
        title("Unity Editor Android Port")
        note("Launcher experimental para projetos Unity e ambiente de compatibilidade.")
        title("Projetos e Unity Hub")
        button("Importar projeto") { openFilePicker() }
        button("Abrir Unity Hub") { unavailable("A integração do Unity Hub ainda não foi implementada.") }
        button("Iniciar Unity Editor") { unavailable("Wine, Box64 e o Unity Editor ainda não estão integrados.") }
        title("Ambiente Termux")
        note("Use o Termux instalado separadamente como ambiente Linux ARM64. No Termux, habilite Settings → Allow external apps para permitir comandos iniciados por este app.")
        button("Abrir Termux") { openTermux() }
        button("Preparar Termux (pkg update + ferramentas)") {
            runTermuxCommand("pkg update -y && pkg install -y proot-distro git curl wget")
        }
        button("Instalar Ubuntu no Termux") {
            runTermuxCommand("proot-distro install ubuntu")
        }
        button("Entrar no Ubuntu (Termux)") {
            runTermuxCommand("proot-distro login ubuntu")
        }
        note("Os comandos só são enviados quando você toca nos botões. A instalação do Termux e da distribuição Linux é feita pelo próprio Termux.")
        title("Runtimes Wine + Box64")
        val runtimePrefs = getSharedPreferences("runtime", MODE_PRIVATE)
        wineRuntimeFolder = TextView(this).apply {
            text = runtimeFolderLabel(runtimePrefs.getString("wine_runtime_uri", null), "Wine: pasta não selecionada")
            setTextColor(0xFFFFFFFF.toInt())
            setPadding(0, 6, 0, 6)
        }
        page.addView(wineRuntimeFolder)
        button("Selecionar pasta do Wine") { selectRuntimeFolder(wineFolderRequest) }
        box64RuntimeFolder = TextView(this).apply {
            text = runtimeFolderLabel(runtimePrefs.getString("box64_runtime_uri", null), "Box64: pasta não selecionada")
            setTextColor(0xFFFFFFFF.toInt())
            setPadding(0, 6, 0, 6)
        }
        page.addView(box64RuntimeFolder)
        button("Selecionar pasta do Box64") { selectRuntimeFolder(box64FolderRequest) }
        note("Selecione diretórios que contenham runtimes Android/ARM64 compatíveis. Para executar programas Windows x86-64, Wine e Box64 precisam ser empacotados com bibliotecas e ambiente Linux compatíveis.")
        note("As pastas e permissões são salvas no Android. A inicialização dos processos Wine/Box64 ainda não está conectada.")
        title("Box64 JIT")
        val jitEnabled = getSharedPreferences("runtime", MODE_PRIVATE).getBoolean("box64_jit_enabled", true)
        val jitToggle = android.widget.Switch(this).apply {
            text = "Ativar JIT do Box64 (quando disponível)"
            setTextColor(0xFFFFFFFF.toInt())
            isChecked = jitEnabled
            setOnCheckedChangeListener { _, enabled ->
                getSharedPreferences("runtime", MODE_PRIVATE).edit().putBoolean("box64_jit_enabled", enabled).apply()
                Toast.makeText(this@MainActivity, if (enabled) "JIT selecionado para o futuro runtime Box64" else "JIT desativado nas preferências", Toast.LENGTH_SHORT).show()
            }
        }
        page.addView(jitToggle)
        note("A preferência fica salva. O JIT real só funcionará após integrar e validar o Box64; esta tela ainda não executa código JIT.")
        title("Backend gráfico")
        note("D3D11 via DXVK → Vulkan | D3D12 via vkd3d-proton → Vulkan | Vulkan | OpenGL")
        note("As opções são planejadas. A compatibilidade depende do driver, runtime e versão do Unity.")
        title("Build")
        outputFolder = TextView(this).apply { text = "Destino: não selecionado"; setTextColor(0xFFFFFFFF.toInt()) }
        page.addView(outputFolder)
        button("Escolher pasta de saída") { startActivityForResult(Intent(Intent.ACTION_OPEN_DOCUMENT_TREE), folderRequest) }
        button("Build do projeto") { unavailable("O pipeline de Build ainda não está conectado ao Unity Editor.") }
        title("Serviços")
        ServiceCatalog.items.forEach { service -> note(service.name + " — " + service.description + " | Estado: " + service.initialState) }
        title("Explorador de arquivos")
        button("Abrir arquivos do Android") { openFilePicker() }
        note("Explorer.exe será integrado ao Wine quando o runtime estiver disponível.")
        title("Estado do projeto")
        note("Base inicial da interface. Wine, Box64, DXVK, vkd3d-proton, serviços reais do Unity e execução de Builds ainda não estão incluídos.")
        setContentView(ScrollView(this).apply { addView(page) })
    }
    private fun openTermux() {
        val launchIntent = packageManager.getLaunchIntentForPackage("com.termux")
        if (launchIntent == null) {
            unavailable("Termux não está instalado. Instale o Termux e abra-o uma vez antes de continuar.")
            return
        }
        startActivity(launchIntent)
    }

    private fun runTermuxCommand(command: String) {
        val launchIntent = packageManager.getLaunchIntentForPackage("com.termux")
        if (launchIntent == null) {
            unavailable("Termux não está instalado. Instale o Termux primeiro.")
            return
        }
        try {
            val intent = Intent("com.termux.app.RUN_COMMAND").apply {
                setClassName("com.termux", "com.termux.app.RunCommandService")
                putExtra("com.termux.RUN_COMMAND_PATH", "/data/data/com.termux/files/usr/bin/bash")
                putExtra("com.termux.RUN_COMMAND_ARGUMENTS", arrayOf("-lc", command))
                putExtra("com.termux.RUN_COMMAND_WORKDIR", "/data/data/com.termux/files/home")
                putExtra("com.termux.RUN_COMMAND_BACKGROUND", false)
            }
            startService(intent)
            Toast.makeText(this, "Comando enviado ao Termux. Confira a sessão no Termux.", Toast.LENGTH_LONG).show()
        } catch (error: SecurityException) {
            unavailable("Permissão negada. Abra o Termux e habilite Settings → Allow external apps.")
        } catch (error: Exception) {
            unavailable("Não foi possível iniciar o comando no Termux: ${error.message}")
        }
    }

    private fun selectRuntimeFolder(requestCode: Int) {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT_TREE)
        startActivityForResult(intent, requestCode)
    }

    private fun runtimeFolderLabel(uri: String?, emptyLabel: String): String =
        if (uri.isNullOrBlank()) emptyLabel else "Pasta configurada: $uri"

    private fun openFilePicker() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply { addCategory(Intent.CATEGORY_OPENABLE); type = "*/*" }
        startActivityForResult(intent, 1002)
    }
    private fun unavailable(message: String) = Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    @Deprecated("Initial scaffold uses activity result API")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode != RESULT_OK || data?.data == null) return
        val uri = data.data!!
        if (requestCode == folderRequest || requestCode == wineFolderRequest || requestCode == box64FolderRequest) {
            val permissionFlags = data.flags and (Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION)
            contentResolver.takePersistableUriPermission(uri, permissionFlags)
            when (requestCode) {
                folderRequest -> outputFolder.text = "Destino selecionado: $uri"
                wineFolderRequest -> {
                    getSharedPreferences("runtime", MODE_PRIVATE).edit().putString("wine_runtime_uri", uri.toString()).apply()
                    wineRuntimeFolder.text = runtimeFolderLabel(uri.toString(), "Wine: pasta não selecionada")
                }
                box64FolderRequest -> {
                    getSharedPreferences("runtime", MODE_PRIVATE).edit().putString("box64_runtime_uri", uri.toString()).apply()
                    box64RuntimeFolder.text = runtimeFolderLabel(uri.toString(), "Box64: pasta não selecionada")
                }
            }
        } else Toast.makeText(this, "Arquivo selecionado: " + uri.toString(), Toast.LENGTH_LONG).show()
    }
}
