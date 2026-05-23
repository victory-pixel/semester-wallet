package com.example.semesterwallet.feature.expense.domain

data class Expense(
    val id: Int,
    val amount: Double,
    val category: String,
    val note: String?,
    val date: Long
)