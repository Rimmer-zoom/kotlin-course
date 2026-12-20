package lessons.lesson28.homeworks

import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.OffsetDateTime
import java.time.Period
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.Temporal

// Задача 6: эталонные даты — приватные поля файла
private val boomerFrom = LocalDate.of(1946, 1, 1)
private val boomerTo = LocalDate.of(1964, 12, 31)
private val zoomerFrom = LocalDate.of(1997, 1, 1)
private val zoomerTo = LocalDate.of(2012, 12, 31)

// Задача 4 (вариант 1): собственное форматирование
fun formatTemporalCustom(temporal: Temporal): String {
    val formatter = when (temporal) {
        is Instant -> DateTimeFormatter.ISO_INSTANT
        is LocalDate -> DateTimeFormatter.ofPattern("dd.MM.yyyy")
        is LocalTime -> DateTimeFormatter.ofPattern("HH:mm:ss")
        is LocalDateTime -> DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")
        is ZonedDateTime -> DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss z")
        is OffsetDateTime -> DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss ZZZ")
        else -> throw IllegalArgumentException("Неизвестный тип данных: $temporal")
    }
    return formatter.format(temporal)
}

// Задача 4 (вариант 2): форматы из ISO коллекции
fun formatTemporalIso(temporal: Temporal): String {
    val formatter = when (temporal) {
        is Instant -> DateTimeFormatter.ISO_INSTANT
        is LocalDate -> DateTimeFormatter.ISO_LOCAL_DATE
        is LocalTime -> DateTimeFormatter.ISO_LOCAL_TIME
        is LocalDateTime -> DateTimeFormatter.ISO_LOCAL_DATE_TIME
        is ZonedDateTime -> DateTimeFormatter.ISO_ZONED_DATE_TIME
        is OffsetDateTime -> DateTimeFormatter.ISO_OFFSET_DATE_TIME
        else -> throw IllegalArgumentException("Неизвестный тип данных: $temporal")
    }
    return formatter.format(temporal)
}

// Задача 6
fun LocalDate.identifyGeneration() {
    when {
        this in boomerFrom..boomerTo -> println("Бумер")
        this in zoomerFrom..zoomerTo -> println("Зумер")
        else -> println("Не определено")
    }
}

fun main() {
    // Задача 1: текущий момент времени
    val now = Instant.now()
    println(now)

    // Задача 2-3: дата рождения и период (подставь свою дату)
    val birthDate = LocalDate.of(2000, 1, 1) // <-- замени на свою дату рождения
    val period = Period.between(birthDate, LocalDate.now())
    println("Выполнено лет: ${period.years}")

    // Задача 5: все типы дат-времени
    val samples: List<Temporal> = listOf(
        Instant.parse("2025-04-05T15:45:12Z"),
        LocalDate.of(2025, 4, 5),
        LocalTime.of(15, 45, 12),
        LocalDateTime.of(2025, 4, 5, 15, 45, 12),
        ZonedDateTime.of(2025, 4, 5, 15, 45, 12, 0, ZoneId.of("Europe/Amsterdam")),
        OffsetDateTime.of(2025, 4, 5, 15, 45, 12, 0, ZoneOffset.of("+03:00"))
    )
    samples.forEach {
        println("---")
        println("Свой формат: ${formatTemporalCustom(it)}")
        println("ISO формат:  ${formatTemporalIso(it)}")
    }

    // Задача 6
    println("---")
    LocalDate.of(1950, 5, 10).identifyGeneration() // Бумер
    LocalDate.of(2000, 5, 10).identifyGeneration() // Зумер
    LocalDate.of(1990, 5, 10).identifyGeneration() // Не определено

    // Задачи 7-9
    println("---")
    val date1 = LocalDate.of(2023, 2, 25)
    val date2 = LocalDate.of(2024, 2, 25)
    val formatter = DateTimeFormatter.ofPattern("dd.MM")
    println(date1.plusDays(10).format(formatter)) // 07.03
    println(date2.plusDays(10).format(formatter)) // 06.03
}