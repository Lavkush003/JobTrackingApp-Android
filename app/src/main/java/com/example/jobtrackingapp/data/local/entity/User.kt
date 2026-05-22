package com.example.jobtrackingapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val email: String,
    val passwordHash: String,
    val name: String,
    val role: String, // "ADMIN" or "APPLICANT"
    val createdAt: Long = System.currentTimeMillis()
)
