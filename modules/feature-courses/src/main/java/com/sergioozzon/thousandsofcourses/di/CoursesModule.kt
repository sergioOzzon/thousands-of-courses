package com.sergioozzon.thousandsofcourses.di

import com.sergioozzon.thousandsofcourses.ui.courses.CoursesViewModel
import org.koin.dsl.module
import org.koin.plugin.module.dsl.viewModel

val coursesModule = module {
    viewModel<CoursesViewModel>()
}