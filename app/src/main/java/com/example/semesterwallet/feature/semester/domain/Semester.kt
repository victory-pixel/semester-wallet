package com.example.semesterwallet.feature.semester.domain

data class Semester(
    val id: Int,
    val startDate: Long,
    val endDate: Long,
    val expectedBudget: Double?
)