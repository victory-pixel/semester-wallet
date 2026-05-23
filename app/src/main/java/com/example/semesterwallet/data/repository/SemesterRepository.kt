package com.example.semesterwallet.data.repository

import com.example.semesterwallet.data.local.SemesterDao
import com.example.semesterwallet.feature.semester.domain.SemesterEntity
import kotlinx.coroutines.flow.Flow

class SemesterRepository(
    private val dao: SemesterDao
) {
    fun getSemester(): Flow<SemesterEntity?> = dao.getSemester()

    suspend fun insertSemester(semester: SemesterEntity) {
        dao.insertSemester(semester)
    }
}