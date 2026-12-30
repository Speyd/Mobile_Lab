package com.example.lab.data

import android.content.Context
import androidx.room.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.example.lab.data.local.AppDatabase

class AppContainer(context: Context) {
    private val database =
        Room.databaseBuilder<AppDatabase>(
            context.applicationContext,
            name = "adventure_tracker.db"
        )
            .setDriver(
                AndroidSQLiteDriver()
            )
            .build()

    val adventureRepository =
        AdventureRepository(
            adventureDao = database.adventureDao()
        )
}