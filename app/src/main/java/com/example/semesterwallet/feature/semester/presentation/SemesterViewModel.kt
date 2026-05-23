package com.example.semesterwallet.feature.semester.presentation

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.semesterwallet.SemesterWalletApp
import com.example.semesterwallet.data.repository.SemesterRepository
import com.example.semesterwallet.feature.semester.domain.SemesterEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

class SemesterViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: SemesterRepository

    init {
        val dao = (application as SemesterWalletApp).database.semesterDao()
        repository = SemesterRepository(dao)
    }

    val semester: StateFlow<SemesterEntity?> =
        repository.getSemester().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    fun saveSemester(startDate: Long, endDate: Long, expectedBudget: Double?) {
        viewModelScope.launch {
            repository.insertSemester(
                SemesterEntity(
                    id = 1,
                    startDate = startDate,
                    endDate = endDate,
                    expectedBudget = expectedBudget
                )
            )
        }
    }

    fun currentWeek(semester: SemesterEntity, now: Long = System.currentTimeMillis()): Int {
        if (now < semester.startDate) return 0
        val elapsed = now - semester.startDate
        val week = TimeUnit.MILLISECONDS.toDays(elapsed) / 7 + 1
        return week.toInt()
    }

    fun totalWeeks(semester: SemesterEntity): Int {
        val duration = semester.endDate - semester.startDate
        val weeks = TimeUnit.MILLISECONDS.toDays(duration) / 7 + 1
        return weeks.toInt()
    }

    fun weeksRemaining(semester: SemesterEntity, now: Long = System.currentTimeMillis()): Int {
        val total = totalWeeks(semester)
        val current = currentWeek(semester, now)
        val remaining = total - current
        return if (remaining < 0) 0 else remaining
    }
}