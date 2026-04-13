package com.sergioozzon.data.mappers

import com.sergioozzon.domain.courses.CourseDTO
import com.sergioozzon.thousandsofcourses.models.responses.CourseResponseBody

internal fun CourseResponseBody.toDTO(): CourseDTO? {
    //считаем, что есть id или названия нет – значит курс невалидный и его нужно убрать из выдачи
    return if (id == null || title == null) {
        null
    } else {
        CourseDTO(
            id = id!!,
            title = title!!,
            text = text,
            price = price,
            rate = rate,
            startDate = startDate,
            hasLike = hasLike,
            publishDate = publishDate,
            courseCoverResId = null
        )
    }
}