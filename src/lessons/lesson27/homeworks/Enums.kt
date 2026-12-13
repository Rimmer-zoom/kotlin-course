package lessons.lesson27.homeworks

enum class Status {
    PASSED,
    BROKEN,
    FAILED
}

enum class RealEstate(val title: String) {
    ROOM("Комната"),
    APARTMENT("Квартира"),
    HOUSE("Дом"),
    GARAGE("Гараж"),
    NON_RESIDENTIAL_PREMISES("Нежилая недвижимость"),
}

enum class Planet(
    val distanceAu: Double, // расстояние до Солнца в а.е.
    val massKg: Double      // масса в кг
) {
    MERCURY(0.39, 3.30e23),
    VENUS(0.72, 4.87e24),
    EARTH(1.00, 5.97e24),
    MARS(1.52, 6.42e23),
    JUPITER(5.20, 1.90e27),
    SATURN(9.58, 5.68e26),
    URANUS(19.20, 8.68e25),
    NEPTUNE(30.05, 1.02e26)
}

// Задача 2: названия недвижимости по возрастанию длины имени enum
fun printRealEstateSortedByNameLength() {
    RealEstate.entries
        .sortedBy { it.name.length }
        .forEach { println(it.title) }
}

// Задача 3: статус теста по результату выполнения лямбды
fun runTest(fnc: () -> Unit): Status {
    return try {
        fnc()
        Status.PASSED
    } catch (e: AssertionError) {
        Status.FAILED
    } catch (e: Throwable) {
        Status.BROKEN
    }
}

// Задача 4: первая планета, подходящая под фильтр
fun findPlanet(fnc: (Planet) -> Boolean): Planet {
    return Planet.entries
        .firstOrNull(fnc)
        ?: throw RuntimeException("Подходящей планеты не найдено")
}

fun main() {
    println("=== Задача 2 ===")
    printRealEstateSortedByNameLength()

    println("=== Задача 3 ===")
    println(runTest { println("Тест прошёл") })                       // PASSED
    println(runTest { throw AssertionError("Assertion failed") })                    // FAILED (AssertionError)
    println(runTest { throw RuntimeException("упало") })             // BROKEN

    println("=== Задача 4 ===")
    println(findPlanet { it.distanceAu > 5 })                        // JUPITER
    println(findPlanet { it.massKg > 1e26 })                         // JUPITER
    println(findPlanet { it.distanceAu < 1 })                        // MERCURY
    try {
        findPlanet { it.distanceAu > 100 }                           // исключение
    } catch (e: RuntimeException) {
        println(e.message)
    }
}

