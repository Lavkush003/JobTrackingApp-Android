package com.example.jobtrackingapp.data.local.dao

import androidx.room.*
import com.example.jobtrackingapp.data.local.entity.Application
import kotlinx.coroutines.flow.Flow

@Dao
interface ApplicationDao {
    @Query("SELECT * FROM applications ORDER BY appliedDate DESC")
    fun getAllApplications(): Flow<List<Application>>

    @Query("SELECT * FROM applications WHERE userId = :userId ORDER BY appliedDate DESC")
    fun getApplicationsByUser(userId: Long): Flow<List<Application>>

    @Query("SELECT * FROM applications WHERE jobId = :jobId ORDER BY appliedDate DESC")
    fun getApplicationsByJob(jobId: Long): Flow<List<Application>>

    @Query("SELECT * FROM applications WHERE id = :id")
    suspend fun getApplicationById(id: Long): Application?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertApplication(application: Application): Long

    @Update
    suspend fun updateApplication(application: Application)

    @Delete
    suspend fun deleteApplication(application: Application)

    @Query("SELECT COUNT(*) FROM applications")
    fun getTotalApplicantsCount(): Flow<Int>

    @Query("SELECT status, COUNT(*) as count FROM applications GROUP BY status")
    fun getApplicationStatusStats(): Flow<List<StatusCount>>

    @Query("SELECT COUNT(*) FROM applications WHERE status = :status")
    fun getCountByStatus(status: String): Flow<Int>
}

data class StatusCount(
    val status: String,
    val count: Int
)
