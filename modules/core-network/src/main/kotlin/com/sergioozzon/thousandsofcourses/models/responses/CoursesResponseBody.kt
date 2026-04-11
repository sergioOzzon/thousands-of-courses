package com.sergioozzon.thousandsofcourses.models.responses

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class CoursesResponseBody(
    @SerializedName("courses") val courses: List<CourseResponseBody>,
)

@Serializable
data class CourseResponseBody(
    @SerializedName("id") val id: Int?,
    @SerializedName("title") val title: String?,
    @SerializedName("text") val text: String?,
    @SerializedName("price") val price: String?,
    @SerializedName("rate") val rate: String?,
    @SerializedName("startDate") val startDate: String?,
    @SerializedName("hasLike") val hasLike: Boolean?,
    @SerializedName("publishDate") val publishDate: String?,
)

//    {
//      "id": 100,
//      "title": "Java-разработчик с нуля",
//      "text": "Освойте backend-разработку и программирование на Java, фреймворки Spring и Maven, работу с базами данных и API. Создайте свой собственный проект, собрав портфолио и став востребованным специалистом для любой IT компании.",
//      "price": "999",
//      "rate": "4.9",
//      "startDate": "2024-05-22",
//      "hasLike": false,
//      "publishDate": "2024-02-02"
//    }