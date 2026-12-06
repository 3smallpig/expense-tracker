package com.example.expense

import java.nio.file.Files
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class ListExpenseTest {

    private fun newService(): ExpenseService {
        val dir = Files.createTempDirectory("expense-list-test")
        val repository = ExpenseRepository(dir.resolve("expenses.db"))
        return ExpenseService(repository)
    }

    @Test
    fun `list with no expenses returns empty message`() {
        val service = newService()

        assertEquals("No expenses found.", service.list())
    }

    @Test
    fun `list shows the added expense row`() {
        val service = newService()
        service.add("25.50", "food", "2026-11-30", "lunch")

        val output = service.list()

        assertTrue(output.contains("ID | Amount | Category | Date | Description"))
        assertTrue(output.contains("food"))
        assertTrue(output.contains("2026-11-30"))
        assertTrue(output.contains("lunch"))
    }
}
