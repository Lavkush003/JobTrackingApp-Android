package com.example.jobtrackingapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jobtrackingapp.data.local.entity.Application
import com.example.jobtrackingapp.data.repository.AppRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ApplicationViewModel(private val repository: AppRepository) : ViewModel() {

    val allApplications = repository.getAllApplications()
    val totalApplicants = repository.getTotalApplicantsCount()

    private val _selectedApplication = MutableStateFlow<Application?>(null)
    val selectedApplication: StateFlow<Application?> = _selectedApplication.asStateFlow()

    fun getApplicationsByUser(userId: Long) = repository.getApplicationsByUser(userId)
    fun getApplicationsByJob(jobId: Long) = repository.getApplicationsByJob(jobId)

    fun getApplicationById(id: Long) {
        viewModelScope.launch {
            _selectedApplication.value = repository.getApplicationById(id)
        }
    }

    fun applyForJob(application: Application) {
        viewModelScope.launch {
            repository.insertApplication(application)
        }
    }

    fun updateStatus(applicationId: Long, status: String, notes: String) {
        viewModelScope.launch {
            repository.updateApplicationStatus(applicationId, status, notes)
            // Refresh selected application
            _selectedApplication.value = repository.getApplicationById(applicationId)
        }
    }

    fun deleteApplication(application: Application) {
        viewModelScope.launch {
            repository.deleteApplication(application)
        }
    }

    fun getHistory(applicationId: Long) = repository.getHistoryByApplication(applicationId)
    
    fun getCountByStatus(status: String) = repository.getCountByStatus(status)
}
