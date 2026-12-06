package com.example.expense

import java.nio.file.Files
import kotlin.test.Test
import kotlin.test.assertTrue

class MonthlySummaryTest {

    private fun newService(): ExpenseService {
        val dir = Files.createTempDirectory("expense-summary-test")
        val repository = ExpenseRepository(dir.resolve("expenses.db"))
        return ExpenseService(repository)
    }

    @Test
    fun `summary groups categories and shows total`() {
        val service = newService()
        service.add("25.50", "food", "2026-11-30", "lunch")
        service.add("28.00", "transport", "2026-11-30", "taxi")

        val output = service.summary("2026-11")

        assertTrue(output.contains("food: 25.50"))
        assertTrue(output.contains("transport: 28.00"))
        assertTrue(output.contains("Total: 53.50"))
    }

    @Test
    fun `summary for month with no expenses`() {
        val service = newService()

        val output = service.summary("2026-12")

        assertTrue(output.contains("No expenses found for 2026-12"))
    }

    @Test
    fun `summary rejects invalid month format`() {
        val service = newService()

        val output = service.summary("30-11-2026")

        assertTrue(output.contains("yyyy-MM"))
    }
}
