package com.example.semesterwallet.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.semesterwallet.feature.expense.domain.ExpenseEntity
import com.example.semesterwallet.feature.income.domain.IncomeEntity
import com.example.semesterwallet.feature.semester.domain.SemesterEntity

@Database(
    entities = [SemesterEntity::class, IncomeEntity::class, ExpenseEntity::class],
    version = 4,
    exportSchema = false
)
abstract class SemesterWalletDatabase : RoomDatabase() {
    abstract fun semesterDao(): SemesterDao
    abstract fun incomeDao(): IncomeDao
    abstract fun expenseDao(): ExpenseDao
}