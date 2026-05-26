package com.example.nodocivico.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.example.nodocivico.data.AppDatabase
import com.example.nodocivico.models.Report
import com.example.nodocivico.repository.ReportRepository
import kotlinx.coroutines.launch

class ReportViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ReportRepository

    private val _allReports = MutableLiveData<List<Report>>()
    val allReports: LiveData<List<Report>> = _allReports

    init {
        val dao = AppDatabase.getDatabase(application).reportDao()

        repository = ReportRepository(dao)

        loadReports()
    }

    private fun loadReports() {
        viewModelScope.launch {
            _allReports.value = repository.getAllReports()
        }
    }

    fun insert(report: Report) = viewModelScope.launch {
        repository.insertReport(report)
        loadReports()
    }
}