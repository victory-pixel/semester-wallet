package com.example.semesterwallet.data.repository

import com.example.semesterwallet.data.local.IncomeDao
import com.example.semesterwallet.feature.income.domain.IncomeEntity
import kotlinx.coroutines.flow.Flow

class IncomeRepository(
    private val dao: IncomeDao
) {
    fun getAllIncome(): Flow<List<IncomeEntity>> = dao.getAllIncome()

    fun getTotalIncome(): Flow<Double> = dao.getTotalIncome()

    suspend fun insertIncome(income: IncomeEntity) {
        dao.insertIncome(income)
    }

    suspend fun deleteIncome(income: IncomeEntity) {
        dao.deleteIncome(income)
    }
}