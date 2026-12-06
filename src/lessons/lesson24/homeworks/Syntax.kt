package lessons.lesson24.homeworks

// 1: принимает Boolean и функцию (String) -> Unit, возвращает Int
fun ex1(arg: Boolean, fnc: (String) -> Unit): Int {
    return 0
}

// 2: расширение Int, принимает Int.(String) -> List<String>, возвращает List<String>
fun Int.ex2(fnc: Int.(String) -> List<String>): List<String> {
    return fnc("")
}

// 3: расширение первого дженерика, принимает T.() -> R, возвращает R
fun <T, R> T.ex3(fnc: T.() -> R): R {
    return fnc()
}

// 4: принимает String, возвращает () -> String
fun ex4(arg: String): () -> String {
    val fnc: () -> String = { arg }
    return fnc
}

// 5: расширение дженерика, возвращает (String) -> U
fun <U> U.ex5(): (String) -> U {
    val fnc: (String) -> U = { this }
    return fnc
}

fun main() {
    ex1(true) { println(it) }              // печатает строку
    println(5.ex2 { s -> listOf(s, "$this") }) // ["", "5"]
    println("abc".ex3 { length })          // 3
    println(ex4("привет")())               // привет
    println(42.ex5()("ignored"))           // 42
}