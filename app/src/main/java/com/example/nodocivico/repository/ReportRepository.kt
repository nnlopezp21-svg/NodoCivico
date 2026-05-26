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

    suspend fun updateReport(report: Report) {
        reportDao.updateReport(report)
    }

    suspend fun deleteReport(report: Report) {
        reportDao.deleteReport(report)
    }
}