package com.example.semesterwallet.feature.expense.presentation

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.semesterwallet.SemesterWalletApp
import com.example.semesterwallet.data.repository.ExpenseRepository
import com.example.semesterwallet.feature.expense.domain.ExpenseEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ExpenseViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ExpenseRepository

    init {
        val dao = (application as SemesterWalletApp).database.expenseDao()
        repository = ExpenseRepository(dao)
    }

    val expenseList: StateFlow<List<ExpenseEntity>> =
        repository.getAllExpenses().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val totalExpenses: StateFlow<Double> =
        repository.getTotalExpenses().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0.0
        )

    fun addExpense(amount: Double, category: String, note: String?, date: Long) {
        viewModelScope.launch {
            repository.insertExpense(
                ExpenseEntity(
                    amount = amount,
                    category = category,
                    note = note,
                    date = date
                )
            )
        }
    }

    fun deleteExpense(expense: ExpenseEntity) {
        viewModelScope.launch {
            repository.deleteExpense(expense)
        }
    }
    fun spentThisWeek(
        expenses: List<com.example.semesterwallet.feature.expense.domain.ExpenseEntity>,
        now: Long = System.currentTimeMillis()
    ): Double {
        val oneWeekMillis = 7L * 24 * 60 * 60 * 1000
        val weekAgo = now - oneWeekMillis
        return expenses.filter { it.date in weekAgo..now }.sumOf { it.amount }
    }

    fun spentLastWeek(
        expenses: List<com.example.semesterwallet.feature.expense.domain.ExpenseEntity>,
        now: Long = System.currentTimeMillis()
    ): Double {
        val oneWeekMillis = 7L * 24 * 60 * 60 * 1000
        val weekAgo = now - oneWeekMillis
        val twoWeeksAgo = now - (2 * oneWeekMillis)
        return expenses.filter { it.date in twoWeeksAgo..weekAgo }.sumOf { it.amount }
    }
}