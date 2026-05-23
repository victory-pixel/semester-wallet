package com.example.semesterwallet.feature.income.domain

data class Income(
    val id: Int,
    val amount: Double,
    val source: String,
    val date: Long
)