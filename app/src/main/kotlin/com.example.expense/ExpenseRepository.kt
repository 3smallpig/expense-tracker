package com.example.expense

import java.math.BigDecimal
import java.nio.file.Files
import java.nio.file.Path
import java.time.LocalDate

class ExpenseRepository(
    private val file: Path
) {
    private val expenses = LinkedHashMap<Long, Expense>()

    init {
        load()
    }

    fun findAll(): List<Expense> {
        return expenses.values.toList()
    }

    fun findById(id: Long): Expense? {
        return expenses[id]
    }

    fun save(expense: Expense) {
        expenses[expense.id] = expense
        persist()
    }

    fun delete(id: Long): Boolean {
        val removed = expenses.remove(id) != null
        if (removed) {
            persist()
        }
        return removed
    }

    fun nextId(): Long {
        return (expenses.keys.maxOrNull() ?: 0L) + 1L
    }

    private fun load() {
        if (!Files.exists(file)) {
            return
        }

        Files.readAllLines(file)
            .filter { it.isNotBlank() }
            .forEach { line ->
                try {
                    val parts = line.split("|")

                    if (parts.size == 5) {
                        val expense = Expense(
                            id = parts[0].toLong(),
                            amount = BigDecimal(parts[1]),
                            category = parts[2],
                            date = LocalDate.parse(parts[3]),
                            description = parts[4]
                        )

                        expenses[expense.id] = expense
                    }
                } catch (exception: Exception) {
                    println("Warning: skipped invalid data line: ${exception.message}")
                }
            }
    }

    private fun persist() {
        val parent = file.parent

        if (parent != null) {
            Files.createDirectories(parent)
        }

        val lines = expenses.values.map { expense ->
            listOf(
                expense.id.toString(),
                expense.amount.toPlainString(),
                expense.category.replace("|", "/"),
                expense.date.toString(),
                expense.description.replace("|", "/")
            ).joinToString("|")
        }

        Files.write(file, lines)
    }
}
