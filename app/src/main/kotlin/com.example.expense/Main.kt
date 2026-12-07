package com.example.expense

import java.nio.file.Paths

fun main() {
    val repository = ExpenseRepository(
        Paths.get("data", "expenses.db")
    )

    val service = ExpenseService(repository)
    val parser = CommandParser()

    println("Expense Tracker")
    println("Type 'help' to see available commands.")

    while (true) {
        print("> ")

        val input = readlnOrNull() ?: break
        val command = parser.parse(input)

        when (command) {
            is Command.Add -> {
                println(
                    service.add(
                        amountText = command.amount,
                        category = command.category,
                        dateText = command.date,
                        description = command.description
                    )
                )
            }

            Command.ListExpenses -> {
                println(service.list())
            }

            is Command.Delete -> {
                println(service.delete(command.id))
            }

            is Command.Summary -> {
                println(service.summary(command.month))
            }

            Command.Help -> {
                println(
                    """
                    Available commands:
                    
                    add <amount> <category> <yyyy-MM-dd> <description>
                    list
                    delete <id>
                    summary <yyyy-MM>
                    help
                    exit
                    
                    Examples:
                    add 25.50 food 2026-11-30 lunch
                    list 
                    summary 2026-11
                    delete 1
                    """.trimIndent()
                )
            }

            Command.Exit -> {
                println("Goodbye.")
                return
            }

            is Command.Invalid -> {
                println("Error: ${command.message}")
            }
        }
    }
}
