package com.example.nodocivico.network

import com.example.nodocivico.models.Report
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @GET("posts")
    suspend fun getReports(): List<Report>

    @POST("posts")
    suspend fun sendReport(
        @Body report: Report
    ): Response<Report>
}