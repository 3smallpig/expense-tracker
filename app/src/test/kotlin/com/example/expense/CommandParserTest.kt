package com.example.expense

import kotlin.test.Test
import kotlin.test.assertEquals

class CommandParserTest {
    private val parser = CommandParser()

    @Test
    fun `valid add command is parsed`() {
        val command = parser.parse("add 25.50 food 2026-11-30 lunch")

        assertEquals(
            Command.Add(
                amount = "25.50",
                category = "food",
                date = "2026-11-30",
                description = "lunch"
            ),
            command
        )
    }

    @Test
    fun `list command is parsed`() {
        val command = parser.parse("list")

        assertEquals(Command.ListExpenses, command)
    }

    @Test
    fun `invalid command returns error`() {
        val command = parser.parse("unknown")

        assertEquals(
            Command.Invalid("Unknown command. Type help."),
            command
        )
    }
}
