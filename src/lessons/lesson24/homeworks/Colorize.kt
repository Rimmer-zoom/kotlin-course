package lessons.lesson24.homeworks

object Colors {
    const val RESET = "\u001B[0m"
    const val RED = "\u001B[31m"
    const val GREEN = "\u001B[32m"
    const val YELLOW = "\u001B[33m"
    const val BLUE = "\u001B[34m"
    const val PURPLE = "\u001B[35m"
    const val CYAN = "\u001B[36m"
    const val WHITE = "\u001B[37m"
}

fun String.colorize(color: String): String {
    return "$color$this${Colors.RESET}"
}

fun String.colorizeWords(fnc: (String) -> String) {
    println(split(" ").joinToString(" ") { fnc(it) })
}

fun main() {
    val colors = listOf(
        Colors.RED, Colors.BLUE, Colors.GREEN,
        Colors.PURPLE, Colors.YELLOW, Colors.CYAN
    )

    val text = "Напиши функцию colorizeWords которая печатает слова из длинного " +
            "предложения разбитого по пробелу разным цветом правило подбора цвета " +
            "для каждого слова нужно передавать в виде функции которая принимает " +
            "слово и возвращает это же слово но уже в цвете через функцию colorize"

    // 1. Цвет по характеристикам слова
    val byCharacteristics = { word: String ->
        word.colorize(
            when {
                word.first().isUpperCase() -> Colors.YELLOW
                word.length < 3 -> Colors.BLUE
                word.length > 6 -> Colors.GREEN
                word.length % 2 == 0 -> Colors.RED
                else -> Colors.PURPLE
            }
        )
    }

    var counter = 0

    // 2. Цвета по кругу через счётчик
    val cyclic = { word: String ->
        if (counter >= colors.size) counter = 0
        word.colorize(colors[counter++])
    }

    // 3. Счётчик туда-сюда через заменяемую функцию (0..size-1..0..)
    var counterFunction: () -> Int = { counter++ }
    val bouncing = { word: String ->
        if (counter == colors.size - 1) {
            counterFunction = { counter-- }
        }
        if (counter < 0) {
            counter++
            counterFunction = { counter++ }
        }
        word.colorize(colors[counterFunction()])
    }

    text.colorizeWords(byCharacteristics)

    counter = 0
    text.colorizeWords(cyclic)

    counter = 0
    counterFunction = { counter++ }
    text.colorizeWords(bouncing)
}

