package com.example.expense

import java.math.BigDecimal
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeParseException
import java.util.TreeMap

class ExpenseService(
    private val repository: ExpenseRepository
) {
    fun add(
        amountText: String,
        category: String,
        dateText: String,
        description: String
    ): String {
        val amount = try {
            BigDecimal(amountText)
        } catch (exception: NumberFormatException) {
            return "Error: amount must be a valid number."
        }

        if (amount <= BigDecimal.ZERO) {
            return "Error: amount must be greater than zero."
        }

        if (category.isBlank()) {
            return "Error: category cannot be empty."
        }

        val date = try {
            LocalDate.parse(dateText)
        } catch (exception: DateTimeParseException) {
            return "Error: date must use yyyy-MM-dd format."
        }

        if (description.isBlank()) {
            return "Error: description cannot be empty."
        }

        val expense = Expense(
            id = repository.nextId(),
            amount = amount,
            category = category,
            date = date,
            description = description
        )

        repository.save(expense)

        return "Added expense #${expense.id}: ${expense.amount} ${expense.category}"
    }

    fun list(): String {
        val expenses = repository.findAll()

        if (expenses.isEmpty()) {
            return "No expenses found."
        }

        return buildString {
            appendLine("ID | Amount | Category | Date | Description")
            appendLine("---------------------------------------------")

            expenses.forEach { expense ->
                appendLine(
                    "${expense.id} | " +
                            "${expense.amount} | " +
                            "${expense.category} | " +
                            "${expense.date} | " +
                            expense.description
                )
            }
        }
    }

    fun delete(idText: String): String {
        val id = idText.toLongOrNull()
            ?: return "Error: id must be a whole number."

        return if (repository.delete(id)) {
            "Deleted expense #$id."
        } else {
            "Error: expense #$id was not found."
        }
    }

    fun summary(monthText: String): String {
        val month = try {
            YearMonth.parse(monthText)
        } catch (exception: DateTimeParseException) {
            return "Error: month must use yyyy-MM format."
        }

        val monthlyExpenses = repository.findAll()
            .filter { YearMonth.from(it.date) == month }

        if (monthlyExpenses.isEmpty()) {
            return "No expenses found for $month."
        }

        val categoryTotals = TreeMap<String, BigDecimal>()

        monthlyExpenses.forEach { expense ->
            categoryTotals[expense.category] =
                (categoryTotals[expense.category] ?: BigDecimal.ZERO) + expense.amount
        }

        val total = monthlyExpenses
            .map { it.amount }
            .fold(BigDecimal.ZERO, BigDecimal::add)

        return buildString {
            appendLine("Summary for $month")
            appendLine("------------------")

            categoryTotals.forEach { (category, amount) ->
                appendLine("$category: $amount")
            }

            appendLine("------------------")
            appendLine("Total: $total")
        }
    }
}
