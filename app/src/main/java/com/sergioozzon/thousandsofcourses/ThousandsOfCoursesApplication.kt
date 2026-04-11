package com.sergioozzon.thousandsofcourses

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import com.sergioozzon.data.di.dataModule
import com.sergioozzon.thousandsofcourses.di.appModule
import com.sergioozzon.thousandsofcourses.di.coursesModule
import com.sergioozzon.thousandsofcourses.di.networkModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class ThousandsOfCoursesApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@ThousandsOfCoursesApplication)
            androidLogger(Level.ERROR)
            modules(
                appModule,
                networkModule,
                dataModule,
                coursesModule
            )
        }

    }
}