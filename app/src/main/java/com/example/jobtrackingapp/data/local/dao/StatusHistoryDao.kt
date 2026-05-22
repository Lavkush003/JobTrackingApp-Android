package com.example.jobtrackingapp.data.local.dao

import androidx.room.*
import com.example.jobtrackingapp.data.local.entity.StatusHistory
import kotlinx.coroutines.flow.Flow

@Dao
interface StatusHistoryDao {
    @Query("SELECT * FROM status_history WHERE applicationId = :applicationId ORDER BY changedDate DESC")
    fun getHistoryByApplication(applicationId: Long): Flow<List<StatusHistory>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(history: StatusHistory): Long
}
