package com.example.nodocivico.data

import androidx.room.*
import com.example.nodocivico.models.Report

@Dao
interface ReportDao {

    @Insert
    suspend fun insertReport(report: Report)

    @Query("SELECT * FROM reports ORDER BY date DESC")
    suspend fun getAllReports(): List<Report>

    @Update
    suspend fun updateReport(report: Report)

    @Delete
    suspend fun deleteReport(report: Report)
}