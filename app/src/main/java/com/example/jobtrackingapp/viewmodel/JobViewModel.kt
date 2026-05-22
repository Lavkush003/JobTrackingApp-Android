package com.example.jobtrackingapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jobtrackingapp.data.local.entity.Job
import com.example.jobtrackingapp.data.repository.AppRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class JobViewModel(private val repository: AppRepository) : ViewModel() {

    val allJobs = repository.getAllJobs()
    val totalJobs = repository.getTotalJobsCount()
    val totalInternships = repository.getTotalInternshipsCount()

    private val _selectedJob = MutableStateFlow<Job?>(null)
    val selectedJob: StateFlow<Job?> = _selectedJob.asStateFlow()

    fun getJobById(id: Long) {
        viewModelScope.launch {
            _selectedJob.value = repository.getJobById(id)
        }
    }

    fun addJob(job: Job) {
        viewModelScope.launch {
            repository.insertJob(job)
        }
    }

    fun updateJob(job: Job) {
        viewModelScope.launch {
            repository.updateJob(job)
        }
    }

    fun deleteJob(job: Job) {
        viewModelScope.launch {
            repository.deleteJob(job)
        }
    }
}
