package lessons.lesson26.homeworks

import java.io.File

interface FileProcessor {
    fun findFilesByExtension(extension: String, directory: File): List<File>
    fun encryptFiles(files: List<File>, encryptor: Encryptor)
    fun moveToBackup(files: List<File>, backupDir: File, base: File)
}

interface Encryptor {
    fun encrypt(content: String): String
}

class FileProcessorImpl : FileProcessor {

    override fun findFilesByExtension(extension: String, directory: File): List<File> {
        return directory.walk()
            .filter { it.isFile && it.extension == extension }
            .toList()
    }

    override fun encryptFiles(files: List<File>, encryptor: Encryptor) {
        files.forEach { file ->
            val encrypted = File("${file.absolutePath}.encrypted")
            encrypted.writeText(encryptor.encrypt(file.readText()))
        }
    }

    override fun moveToBackup(files: List<File>, backupDir: File, base: File) {
        files.forEach { file ->
            val target = backupDir.resolve(file.relativeTo(base))
            target.parentFile?.mkdirs()
            file.copyTo(target)
            file.delete()
        }
    }
}

// Шифр Цезаря: сдвиг букв на shift позиций, остальные символы не трогаем
class EncryptorImpl(private val shift: Int) : Encryptor {
    override fun encrypt(content: String): String {
        return content.map { char ->
            when {
                char in 'a'..'z' -> 'a' + (char - 'a' + shift) % 26
                char in 'A'..'Z' -> 'A' + (char - 'A' + shift) % 26
                else -> char
            }
        }.joinToString("")
    }
}

class EncryptionManager(
    private val fileProcessor: FileProcessor,
    private val encryptor: Encryptor
) {
    fun encryptFilesInDirectory(directory: File, backupDir: File, extension: String) {
        val files = fileProcessor.findFilesByExtension(extension, directory)
        println("Найдено файлов .$extension: ${files.size}")
        fileProcessor.encryptFiles(files, encryptor)
        fileProcessor.moveToBackup(files, backupDir, directory)
    }
}

fun main() {
    val base = File("workspace/encryptor/data")
    File("workspace/encryptor").deleteRecursively()

    // тестовые файлы разных типов и уровней вложенности
    mapOf(
        "notes.txt" to "Hello, Kotlin!",
        "docs/report.txt" to "Annual Report 2026",
        "docs/inner/deep.txt" to "Deeply nested secret",
        "src/code.log" to "this file must not beencrypted"
    ).forEach { (path, content) ->
        base.resolve(path).apply {
            parentFile?.mkdirs()
            writeText(content)
        }
    }

    EncryptionManager(FileProcessorImpl(), EncryptorImpl(3))
        .encryptFilesInDirectory(base, File("workspace/encryptor/backup"), "txt")

    println("\nСтруктура после шифрования:")
    File("workspace/encryptor").walk().forEach { println(it.path) }

    println("\nПример зашифрованного текста:")
    println(File("workspace/encryptor/data/notes.txt.encrypted").readText())
}

