package com.example.lab

import android.app.Application
import com.example.lab.data.AppContainer

class AdventureTrackerApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()

        container =
            AppContainer(
                applicationContext
            )
    }
}