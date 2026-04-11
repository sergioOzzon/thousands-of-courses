package com.sergioozzon.thousandsofcourses

import com.sergioozzon.thousandsofcourses.models.responses.CoursesResponseBody
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {

    @GET("https://drive.usercontent.google.com/u/0/uc?id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q&export=download")
    suspend fun getCourses(): Response<List<CoursesResponseBody>>

}