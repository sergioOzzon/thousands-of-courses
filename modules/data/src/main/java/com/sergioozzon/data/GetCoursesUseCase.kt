package com.sergioozzon.data

import com.sergioozzon.data.mappers.toDTO
import com.sergioozzon.domain.courses.CourseDTO
import com.sergioozzon.thousandsofcourses.ApiService

interface GetCoursesUseCase {
    suspend operator fun invoke(): Result<List<CourseDTO>>
}

internal class GetCoursesUseCaseImpl(
    private val apiService: ApiService,
) : GetCoursesUseCase {
    override suspend operator fun invoke(): Result<List<CourseDTO>> {
        return runCatching {
            apiService.getCourses().courses.mapNotNull {
                it.toDTO()
            }
        }

    }

}