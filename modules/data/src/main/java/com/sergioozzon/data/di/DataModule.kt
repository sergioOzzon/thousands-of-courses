package com.sergioozzon.data.di

import com.sergioozzon.data.GetCoursesUseCase
import com.sergioozzon.data.GetCoursesUseCaseImpl
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.bind
import org.koin.dsl.module

val dataModule = module {

    factoryOf(::GetCoursesUseCaseImpl) bind GetCoursesUseCase::class

}