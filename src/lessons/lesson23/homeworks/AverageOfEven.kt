package lessons.lesson23.homeworks

fun averageOfEven(list: List<Int>): Double {
    require(list.isNotEmpty())
    return list.filter { it % 2 == 0 }.average()
}

fun main() {
    // анонимная функция
    val anon = fun(list: List<Int>): Double {
        require(list.isNotEmpty())
        return list.filter { it % 2 == 0 }.average()
    }

    // лямбда с указанием типа
    val withType: (List<Int>) -> Double = { list ->
        require(list.isNotEmpty())
        list.filter { it % 2 == 0 }.average()
    }

    // лямбда без указания типа переменной
    val noType = { list: List<Int> ->
        require(list.isNotEmpty())
        list.filter { it % 2 == 0 }.average()
    }

    println(noType(listOf(1, 2, 3, 4, 5, 6))) // 4.0
    println(noType(listOf(2, 4, 6)))          // 4.0
    println(noType(listOf(1)))                // NaN — чётных нет
    try {
        noType(emptyList())                   // IllegalArgumentException
    } catch (e: IllegalArgumentException) {
        println("Поймано исключение: список пустой")
    }
}