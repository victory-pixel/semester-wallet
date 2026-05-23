package com.example.semesterwallet.data.repository

import com.example.semesterwallet.data.local.ExpenseDao
import com.example.semesterwallet.feature.expense.domain.ExpenseEntity
import kotlinx.coroutines.flow.Flow

class ExpenseRepository(
    private val dao: ExpenseDao
) {
    fun getAllExpenses(): Flow<List<ExpenseEntity>> = dao.getAllExpenses()

    fun getTotalExpenses(): Flow<Double> = dao.getTotalExpenses()

    suspend fun insertExpense(expense: ExpenseEntity) {
        dao.insertExpense(expense)
    }

    suspend fun deleteExpense(expense: ExpenseEntity) {
        dao.deleteExpense(expense)
    }
}