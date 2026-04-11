package com.sergioozzon.thousandsofcourses

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import org.koin.core.context.startKoin

class ThousandsOfCoursesApplication : Application() {

    override fun onCreate() {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
        super.onCreate()

        startKoin {
            modules()
        }

    }
}