package com.example.nodocivico.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.nodocivico.models.Report

@Dao
interface ReportDao {

    @Insert
    suspend fun insertReport(report: Report)

    @Query("SELECT * FROM reports ORDER BY date DESC")
    suspend fun getAllReports(): List<Report>
}