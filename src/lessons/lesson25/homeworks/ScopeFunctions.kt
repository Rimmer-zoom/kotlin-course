package lessons.lesson25.homeworks

// Задание 3: печать Person через with
fun printPerson(person: Person) {
    with(person) {
        println(
            """
            Name: $name
            Age: $age
            Email: $email
            """.trimIndent()
        )
    }
}

// Задание 6: let для безопасного преобразования
fun Person?.toEmployee(position: String, department: String): Employee? {
    return this?.let {
        Employee(it.name, it.age, position).apply {
            email = it.email
            this.department = department
        }
    }
}

fun main() {
    // Задание 2: apply для инициализации Employee
    val employee2 = Employee("Ivan", 23, "QA Engineer").apply {
        email = "ivan@gm.com"
        department = "dep1"
    }
    println("Задание 2: ${employee2.name}, ${employee2.email}, ${employee2.department}")

    // Задание 3: also для почты и печати
    Person("Anna", 26).also {
        it.email = "anna@gm.com"
        printPerson(it)
    }

    // Задание 4: with для преобразования Person -> Employee
    val person4 = Person("Andrew", 32).apply { email = "andrew@gm.com" }
    val employee4 = with(person4) {
        Employee(name, age, "Front dev").also {
            it.email = email
            it.department = "dep2"
        }
    }
    println("Задание 4: ${employee4.name}, ${employee4.position}, ${employee4.email}")

    // Задание 5: то же через run
    val employee5 = person4.run {
        Employee(name, age, "Front dev").also {
            it.email = email
            it.department = "dep2"
        }
    }
    println("Задание 5: ${employee5.name}, ${employee5.position}, ${employee5.email}")

    // Задание 6: toEmployee для nullable Person
    val nonNull: Person? = person4
    val nullPerson: Person? = null
    println("Задание 6: ${nonNull.toEmployee("Backend dev", "dep3")?.email}")
    println("Задание 6 (null): ${nullPerson.toEmployee("Backend dev", "dep3")}")
}