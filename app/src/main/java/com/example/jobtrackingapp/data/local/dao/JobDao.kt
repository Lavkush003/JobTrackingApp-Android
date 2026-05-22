package com.example.jobtrackingapp.data.local.dao

import androidx.room.*
import com.example.jobtrackingapp.data.local.entity.Job
import kotlinx.coroutines.flow.Flow

@Dao
interface JobDao {
    @Query("SELECT * FROM jobs ORDER BY postedDate DESC")
    fun getAllJobs(): Flow<List<Job>>

    @Query("SELECT * FROM jobs WHERE userId = :adminId ORDER BY postedDate DESC")
    fun getJobsByAdmin(adminId: Long): Flow<List<Job>>

    @Query("SELECT * FROM jobs WHERE id = :id")
    suspend fun getJobById(id: Long): Job?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJob(job: Job): Long

    @Update
    suspend fun updateJob(job: Job)

    @Delete
    suspend fun deleteJob(job: Job)
    
    @Query("SELECT COUNT(*) FROM jobs")
    fun getJobsCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM jobs WHERE type = 'Job'")
    fun getTotalJobsCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM jobs WHERE type = 'Internship'")
    fun getTotalInternshipsCount(): Flow<Int>
}
