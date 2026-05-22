package com.example.jobtrackingapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "status_history")
data class StatusHistory(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val applicationId: Long,
    val status: String,
    val changedDate: Long = System.currentTimeMillis(),
    val notes: String = ""
)
