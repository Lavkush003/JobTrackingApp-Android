package com.example.jobtrackingapp.data.repository

import com.example.jobtrackingapp.data.local.dao.ApplicationDao
import com.example.jobtrackingapp.data.local.dao.JobDao
import com.example.jobtrackingapp.data.local.dao.StatusHistoryDao
import com.example.jobtrackingapp.data.local.dao.UserDao
import com.example.jobtrackingapp.data.local.entity.Application
import com.example.jobtrackingapp.data.local.entity.Job
import com.example.jobtrackingapp.data.local.entity.StatusHistory
import com.example.jobtrackingapp.data.local.entity.User
import kotlinx.coroutines.flow.Flow

class AppRepository(
    private val userDao: UserDao,
    private val jobDao: JobDao,
    private val applicationDao: ApplicationDao,
    private val statusHistoryDao: StatusHistoryDao
) {
    // User operations
    suspend fun getUserByEmail(email: String) = userDao.getUserByEmail(email)
    fun getUserById(id: Long) = userDao.getUserById(id)
    suspend fun insertUser(user: User) = userDao.insertUser(user)

    // Job operations
    fun getAllJobs() = jobDao.getAllJobs()
    fun getJobsByAdmin(adminId: Long) = jobDao.getJobsByAdmin(adminId)
    suspend fun getJobById(id: Long) = jobDao.getJobById(id)
    suspend fun insertJob(job: Job) = jobDao.insertJob(job)
    suspend fun updateJob(job: Job) = jobDao.updateJob(job)
    suspend fun deleteJob(job: Job) = jobDao.deleteJob(job)
    fun getTotalJobsCount() = jobDao.getTotalJobsCount()
    fun getTotalInternshipsCount() = jobDao.getTotalInternshipsCount()

    // Application operations
    fun getAllApplications() = applicationDao.getAllApplications()
    fun getApplicationsByUser(userId: Long) = applicationDao.getApplicationsByUser(userId)
    fun getApplicationsByJob(jobId: Long) = applicationDao.getApplicationsByJob(jobId)
    suspend fun getApplicationById(id: Long) = applicationDao.getApplicationById(id)
    suspend fun insertApplication(application: Application): Long {
        val id = applicationDao.insertApplication(application)
        // Also insert initial status history
        insertStatusHistory(StatusHistory(applicationId = id, status = application.status, notes = "Initial application"))
        return id
    }
    suspend fun updateApplicationStatus(applicationId: Long, newStatus: String, notes: String) {
        val app = applicationDao.getApplicationById(applicationId)
        if (app != null) {
            applicationDao.updateApplication(app.copy(status = newStatus))
            insertStatusHistory(StatusHistory(applicationId = applicationId, status = newStatus, notes = notes))
        }
    }
    suspend fun deleteApplication(application: Application) = applicationDao.deleteApplication(application)
    fun getTotalApplicantsCount() = applicationDao.getTotalApplicantsCount()
    fun getCountByStatus(status: String) = applicationDao.getCountByStatus(status)

    // Status History
    fun getHistoryByApplication(applicationId: Long) = statusHistoryDao.getHistoryByApplication(applicationId)
    suspend fun insertStatusHistory(history: StatusHistory) = statusHistoryDao.insertHistory(history)
}
