package lessons.lesson27.homeworks

enum class Colors(val value: String) {
    RED_COLOR("\u001B[31m"),
    YELLOW_COLOR("\u001B[33m"),
    GREEN_COLOR("\u001B[32m"),
    RESET_COLOR("\u001B[0m")
}

const val LIGHT_SYMBOL = "\u25CF"

enum class TrafficLightSignal(
    val color: Colors,
    val duration: Long,
    val blinkTimes: Int? = null
) {
    RED(Colors.RED_COLOR, 4000),
    YELLOW(Colors.YELLOW_COLOR, 2000),
    GREEN(Colors.GREEN_COLOR, 3000, blinkTimes = 4)
}

fun showSignal(signal: TrafficLightSignal, altDuration: Long? = null) {
    print("\r" + signal.color.value + LIGHT_SYMBOL + Colors.RESET_COLOR.value)
    Thread.sleep(altDuration ?: signal.duration)
}

fun clear() {
    print("\r    ")
    Thread.sleep(300)
}

fun main() {
    while (true) {
        TrafficLightSignal.entries.forEach { signal ->
            showSignal(signal)
            clear()
            signal.blinkTimes?.let { times ->
                repeat(times) {
                    showSignal(signal, 300)
                    clear()
                }
            }
        }
    }
}

