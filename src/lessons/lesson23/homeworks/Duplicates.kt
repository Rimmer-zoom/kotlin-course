package lessons.lesson23.homeworks

fun List<Int>.duplicates(): Set<Int> {
    return groupBy { it }
        .filter { it.value.size > 1 }
        .keys
}

fun main() {
    // анонимная функция-расширение
    val anon = fun List<Int>.(): Set<Int> {
        return groupBy { it }
            .filter { it.value.size > 1 }
            .keys
    }

    // лямбда-расширение с указанием типа
    val withType: List<Int>.() -> Set<Int> = {
        groupBy { it }
            .filter { it.value.size > 1 }
            .keys
    }

    val l = listOf(0, 1, 2, 4, 2, 5, 6, 5, 7)
    println(l.withType())                        // [2, 5]
    println(listOf(1, 1, 1, 2, 3, 3).withType()) // [1, 3]
    println(listOf(1, 2, 3).withType())          // []
    println(emptyList<Int>().withType())         // []
}