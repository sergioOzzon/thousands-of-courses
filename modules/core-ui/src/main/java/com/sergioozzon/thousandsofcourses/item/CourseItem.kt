package com.sergioozzon.thousandsofcourses.item

import com.sergioozzon.domain.courses.CourseDTO
import com.sergioozzon.thousandsofcourses.base.Item
import com.sergioozzon.thousandsofcourses.core.ui.R

data class CourseItem(
    val id: Int,
    val title: String,
    val text: String?,
    val price: String?,
    val rate: String?,
    val startDate: String?,
    val hasLike: Boolean?,
    val publishDate: String?,
    val coverResId: Int?,
) : Item {

    companion object {
        val VIEW_TYPE = R.layout.item_course
    }

    override val viewType: Int = VIEW_TYPE

    override fun <T : Item> areItemsTheSame(newItem: T): Boolean {
        return newItem is CourseItem && id == newItem.id
    }

    override fun <T : Item> areContentsTheSame(newItem: T): Boolean {
        return newItem is CourseItem && this == newItem
    }
}

fun CourseDTO.toItem(): CourseItem {
    return CourseItem(
        id = id,
        title = title,
        text = text,
        price = price,
        rate = rate,
        startDate = startDate,
        hasLike = hasLike,
        publishDate = publishDate,
        coverResId = courseCoverResId
    )
}
