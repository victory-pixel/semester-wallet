package com.example.semesterwallet.feature.income.presentation

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.semesterwallet.SemesterWalletApp
import com.example.semesterwallet.data.repository.IncomeRepository
import com.example.semesterwallet.feature.income.domain.IncomeEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class IncomeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: IncomeRepository

    init {
        val dao = (application as SemesterWalletApp).database.incomeDao()
        repository = IncomeRepository(dao)
    }

    val incomeList: StateFlow<List<IncomeEntity>> =
        repository.getAllIncome().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val totalIncome: StateFlow<Double> =
        repository.getTotalIncome().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0.0
        )

    fun addIncome(amount: Double, source: String, date: Long) {
        viewModelScope.launch {
            repository.insertIncome(
                IncomeEntity(
                    amount = amount,
                    source = source,
                    date = date
                )
            )
        }
    }

    fun deleteIncome(income: IncomeEntity) {
        viewModelScope.launch {
            repository.deleteIncome(income)
        }
    }
}