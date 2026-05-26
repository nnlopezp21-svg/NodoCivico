package com.example.nodocivico.network

import android.content.Context
import android.util.Log
import com.example.nodocivico.data.AppDatabase

class SyncManager(
    private val context: Context
) {

    suspend fun syncReports() {

        try {

            val db = AppDatabase.getDatabase(context)

            val reports =
                db.reportDao().getAllReports()

            reports.forEach { report ->

                RetrofitClient
                    .apiService
                    .sendReport(report)
            }

            Log.d(
                "SYNC",
                "Reportes sincronizados"
            )

        } catch (e: Exception) {

            e.printStackTrace()

            Log.e(
                "SYNC",
                "Error sincronizando"
            )
        }
    }
}