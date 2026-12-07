package com.example.expense

import java.math.BigDecimal
import java.time.LocalDate

data class Expense(
    val id: Long,
    val amount: BigDecimal,
    val category: String,
    val date: LocalDate,
    val description: String
)
