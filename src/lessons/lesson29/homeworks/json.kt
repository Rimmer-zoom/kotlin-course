package lessons.lesson29.homeworks

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import java.io.File

// Задание 1
data class Employee(
    val name: String,
    val isEmployed: Boolean,
    val birthDate: String,
    val position: CharacterTypes,
    val subordinates: List<Employee> = emptyList()
)

enum class CharacterTypes {
    CTO,
    UX_UI,
    CRM, // Customer Relationship Manager
    FRONTEND_DEV,
    TEAM_LEAD,
    BACKEND_DEV,
    PM,
    SYSADMIN,
    QA
}

// Задание 2
val frontendTeamLead = Employee(
    name = "Alice",
    isEmployed = true,
    birthDate = "1990-03-12",
    position = CharacterTypes.TEAM_LEAD,
    subordinates = listOf(
        Employee("Bob", true, "1995-06-21", CharacterTypes.UX_UI),
        Employee("Charlie", true, "1993-11-02", CharacterTypes.FRONTEND_DEV),
        Employee("Diana", true, "1996-01-17", CharacterTypes.QA)
    )
)

val backendTeamLead = Employee(
    name = "Ethan",
    isEmployed = true,
    birthDate = "1988-09-08",
    position = CharacterTypes.TEAM_LEAD,
    subordinates = listOf(
        Employee("Frank", true, "1992-04-30", CharacterTypes.BACKEND_DEV),
        Employee("Grace", true, "1994-07-14", CharacterTypes.BACKEND_DEV),
        Employee("Helen", true, "1991-12-05", CharacterTypes.QA),
        Employee("Ivan", true, "1989-02-19", CharacterTypes.SYSADMIN)
    )
)

val pm = Employee(
    name = "Michael",
    isEmployed = true,
    birthDate = "1987-05-10",
    position = CharacterTypes.PM,
    subordinates = listOf(frontendTeamLead, backendTeamLead)
)

val crm = Employee(
    name = "Sophia",
    isEmployed = true,
    birthDate = "1991-08-23",
    position = CharacterTypes.CRM
)

val cto = Employee(
    name = "Oliver",
    isEmployed = true,
    birthDate = "1985-01-01",
    position = CharacterTypes.CTO,
    subordinates = listOf(pm, crm)
)

// Задание 3
fun serializeCtoToFile() {
    val gson = GsonBuilder().setPrettyPrinting().create()
    File("structure.json").writeText(gson.toJson(cto))
    println("Записано в structure.json")
}

// Задание 5: рекурсивный сбор всех сотрудников
fun collectEmployees(employee: Employee): List<Employee> {
    return listOf(employee.copy(subordinates = emptyList())) +
            employee.subordinates.flatMap { collectEmployees(it) }
}

// Задание 4
fun deserializeFromFile() {
    val employee = Gson().fromJson(File("structure.json").readText(), Employee::class.java)
    println(employee)

    // Задание 5: группировка по должностям
    collectEmployees(employee)
        .groupBy { it.position }
        .forEach { (position, employees) ->
            println("$position: ${employees.joinToString { it.name }}")
        }
}

fun main() {
    serializeCtoToFile()
    deserializeFromFile()
}
