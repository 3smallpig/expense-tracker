package com.example.expense

import java.nio.file.Files
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class DeleteExpenseTest {

    private fun newService(): ExpenseService {
        val dir = Files.createTempDirectory("expense-delete-test")
        val repository = ExpenseRepository(dir.resolve("expenses.db"))
        return ExpenseService(repository)
    }

    @Test
    fun `delete with non numeric id returns error`() {
        val service = newService()

        val result = service.delete("abc")

        assertTrue(result.contains("whole number"))
    }

    @Test
    fun `delete existing expense succeeds`() {
        val service = newService()
        service.add("25.50", "food", "2026-11-30", "lunch")

        assertEquals("Deleted expense #1.", service.delete("1"))
    }

    @Test
    fun `delete missing expense returns not found`() {
        val service = newService()

        val result = service.delete("99")

        assertTrue(result.contains("not found"))
    }
}
