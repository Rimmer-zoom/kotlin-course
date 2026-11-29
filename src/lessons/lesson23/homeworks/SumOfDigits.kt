package lessons.lesson23.homeworks

fun sumOfDigits(bigNumber: Long): Int {
    require(bigNumber > 0) { "Число должно быть больше нуля" }
    return "$bigNumber".sumOf { it.digitToInt() }
}

fun main() {
    // анонимная функция
    val anon = fun(bigNumber: Long): Int {
        require(bigNumber > 0) { "Число должно быть больше нуля" }
        return "$bigNumber".sumOf { it.digitToInt() }
    }

    // лямбда с указанием типа
    val withType: (Long) -> Int = { number ->
        require(number > 0) { "Число должно быть больше нуля" }
        "$number".sumOf { it.digitToInt() }
    }

    // лямбда без указания типа переменной
    val noType = { number: Long ->
        require(number > 0) { "Число должно быть больше нуля" }
        "$number".sumOf { it.digitToInt() }
    }

    println(noType(12345L))              // 15
    println(noType(9876543210L))         // 45
    println(noType(7L))                  // 7
    try {
        noType(-5L)                      // IllegalArgumentException
    } catch (e: IllegalArgumentException) {
        println("Поймано исключение: ${e.message}")
    }
}