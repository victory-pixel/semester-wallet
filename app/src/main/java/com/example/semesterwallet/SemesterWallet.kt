package com.example.semesterwallet

import android.app.Application
import androidx.room.Room
import com.example.semesterwallet.data.local.SemesterWalletDatabase

class SemesterWalletApp : Application() {

    lateinit var database: SemesterWalletDatabase
        private set

    override fun onCreate() {
        super.onCreate()
        database = Room.databaseBuilder(
            applicationContext,
            SemesterWalletDatabase::class.java,
            "semester_wallet_db"
        )
            .fallbackToDestructiveMigration()
            .build()
    }
}