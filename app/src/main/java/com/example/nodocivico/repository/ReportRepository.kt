package com.example.nodocivico.repository

import com.example.nodocivico.data.ReportDao
import com.example.nodocivico.models.Report

class ReportRepository(
    private val reportDao: ReportDao
) {

    suspend fun insertReport(report: Report) {
        reportDao.insertReport(report)
    }

    suspend fun getAllReports(): List<Report> {
        return reportDao.getAllReports()
    }
}