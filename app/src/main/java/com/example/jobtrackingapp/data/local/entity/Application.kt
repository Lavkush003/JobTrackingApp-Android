package com.example.jobtrackingapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "applications")
data class Application(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val jobId: Long,
    val userId: Long, // Applicant
    val name: String,
    val email: String,
    val phone: String,
    val education: String,
    val experience: String,
    val skills: String,
    val coverLetter: String,
    val appliedDate: Long = System.currentTimeMillis(),
    val status: String = "Applied", // Applied, Round1, Round2, HR, Offered, Rejected
    val notes: String = ""
)
