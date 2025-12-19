package com.example.jobsearch.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "job_applications")
data class JobApplication(
    @PrimaryKey
    val id: Int,
    val jobId: Int,
    val userId: Int,
    val status: String, // pending, accepted, rejected
    val appliedDate: String,
    val coverLetter: String? = null
)

