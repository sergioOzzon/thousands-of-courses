package com.sergioozzon.thousandsofcourses.di

import com.sergioozzon.thousandsofcourses.ui.courses.CoursesViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val coursesModule = module {
    viewModelOf(::CoursesViewModel)

}