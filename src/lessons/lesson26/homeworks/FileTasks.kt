package lessons.lesson26.homeworks

import java.io.File

// Задача 1
fun task1() {
    File("workspace/task1/example.txt").apply {
        parentFile?.mkdirs()
        createNewFile()
        writeText("Hello, Kotlin!")
        println(if (exists()) "Файл существует" else "Файл не найден")
    }
}

// Задача 2
fun task2() {
    File("workspace/task2/testDir").apply {
        mkdirs()
        println(if (isDirectory) "Это директория" else "Это не директория")
        println(absolutePath)
    }
}

// Задача 3
fun task3() {
    with(File("workspace/task3/structure")) {
        mkdirs()
        resolve("myDir")
    }.apply {
        mkdir()
        resolve("subDir1").mkdir()
        resolve("subDir2").mkdir()
        val dirs = list()?.toSet() ?: emptySet()
        if (dirs.containsAll(setOf("subDir1", "subDir2"))) {
            println("Директории найдены")
        } else {
            println("Директории не найдены в $dirs")
        }
    }
}

// Задача 4
fun task4() {
    File("workspace/task4/temp").apply {
        mkdirs()
        mapOf(
            "dir1" to true,
            "file1" to false,
            "dir2" to true,
            "dir3" to true,
            "file2" to false,
            "file3" to false
        ).forEach { (name, isDirectory) ->
            resolve(name).also {
                if (isDirectory) it.mkdir() else it.createNewFile()
            }
        }
        check(list()?.size == 6) { "Список файлов и директорий не полный: ${list()?.joinToString()}" }
        parentFile.deleteRecursively()
    }
    check(!File("workspace/task4").exists())
}

// Задача 5
fun task5() {
    with(File("workspace/task5/config/config.txt")) {
        parentFile?.mkdirs()
        createNewFile()
        writeText(listOf("param1=true", "param2=false").joinToString("\n"))
        readLines()
            .map { it.split("=").getOrNull(1)?.trim() ?: "" }
            .also { println("Значения: ${it.joinToString()}") }
    }
}

// Задача 6
fun task6() {
    File("workspace").walk()
        .groupBy { if (it.isDirectory) "dir" else "file" }
        .also {
            println("Directories")
            println(it["dir"]?.joinToString("\n"))
            println("Files")
            println(it["file"]?.joinToString("\n"))
        }
}

// Задача 7
fun task7() {
    val phrase = "This is a README file."
    File("workspace/task7/docs/readme.md").apply {
        parentFile?.mkdirs()
        if (!exists()) {
            createNewFile()
            writeText(phrase)
        }
        check(readText() == phrase)
        println("readme.md создан и проверен")
    }
}

// Задача 8
fun task8() {
    File("workspace/task8").deleteRecursively()
    listOf(
        "workspace/task8/data/1/4/prod/data14.mysql",
        "workspace/task8/data/2/3/prod/data23.mysql",
        "workspace/task8/data/5/2/prod/data52.mysql",
    ).forEach {
        File(it).apply {
            parentFile?.mkdirs()
            createNewFile()
        }
    }
    val backup = File("workspace/task8/backup").also { it.mkdirs() }
    File("workspace/task8/data").apply {
        walk().filter { it.isFile }.forEach {
            it.copyTo(backup.resolve(it.relativeTo(this)))
        }
    }
    println("Задача 8: скопировано ${backup.walk().count { it.isFile }} файла(ов)")
}

fun main() {
    task1(); task2(); task3(); task4(); task5(); task6(); task7(); task8()
}

