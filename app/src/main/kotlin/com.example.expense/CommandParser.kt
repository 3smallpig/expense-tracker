package com.example.expense

class CommandParser {
    fun parse(input: String): Command {
        val parts = input.trim().split(Regex("\\s+"))

        if (parts.isEmpty() || parts[0].isBlank()) {
            return Command.Invalid("Command cannot be empty.")
        }

        return when (parts[0].lowercase()) {
            "add" -> {
                if (parts.size < 5) {
                    Command.Invalid(
                        "Usage: add <amount> <category> <yyyy-MM-dd> <description>"
                    )
                } else {
                    Command.Add(
                        amount = parts[1],
                        category = parts[2],
                        date = parts[3],
                        description = parts.drop(4).joinToString(" ")
                    )
                }
            }

            "list" -> Command.ListExpenses

            "delete" -> {
                if (parts.size != 2) {
                    Command.Invalid("Usage: delete <id>")
                } else {
                    Command.Delete(parts[1])
                }
            }

            "summary" -> {
                if (parts.size != 2) {
                    Command.Invalid("Usage: summary <yyyy-MM>")
                } else {
                    Command.Summary(parts[1])
                }
            }

            "help" -> Command.Help

            "exit", "quit" -> Command.Exit

            else -> Command.Invalid("Unknown command. Type help.")
        }
    }
}

sealed class Command {
    data class Add(
        val amount: String,
        val category: String,
        val date: String,
        val description: String
    ) : Command()

    object ListExpenses : Command()

    data class Delete(
        val id: String
    ) : Command()

    data class Summary(
        val month: String
    ) : Command()

    object Help : Command()

    object Exit : Command()

    data class Invalid(
        val message: String
    ) : Command()
}
