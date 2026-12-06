package lessons.lesson25.homeworks

fun timeTracker(fnc: () -> Any): Long {
    val start = System.currentTimeMillis()
    fnc()
    return System.currentTimeMillis() - start
}

fun main() {
    val myFunction = {
        val list = List(10_000_000) { (0..10_000).random() }
        list.sorted()
    }
    println("Время выполнения: ${timeTracker(myFunction)} мс")
}