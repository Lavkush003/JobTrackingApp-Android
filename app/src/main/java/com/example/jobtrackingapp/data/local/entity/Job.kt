package com.example.jobtrackingapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "jobs")
data class Job(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val userId: Long, // Admin who posted it
    val title: String,
    val type: String, // "Job" or "Internship"
    val department: String,
    val location: String,
    val salary: String,
    val description: String,
    val requirements: String,
    val skills: String,
    val postedDate: Long = System.currentTimeMillis(),
    val deadline: Long,
    val isActive: Boolean = true
)
