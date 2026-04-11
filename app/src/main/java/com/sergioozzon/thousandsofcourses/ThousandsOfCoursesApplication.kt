package com.sergioozzon.thousandsofcourses

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import com.sergioozzon.thousandsofcourses.di.appModule
import com.sergioozzon.thousandsofcourses.di.coursesModule
import com.sergioozzon.thousandsofcourses.di.networkModule
import org.koin.core.context.startKoin

class ThousandsOfCoursesApplication : Application() {

    override fun onCreate() {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
        super.onCreate()

        startKoin {
            modules(
                appModule,
                networkModule,
                coursesModule
            )
        }

    }
}