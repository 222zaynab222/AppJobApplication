package com.example.jobsearch.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "jobs")
data class Job(
    @PrimaryKey
    val id: Int,
    val title: String,
    val company: String,
    val location: String,
    val description: String,
    val salary: String? = null,
    val type: String, // full-time, part-time, contract
    val requirements: String? = null,
    val postedDate: String,
    val deadline: String? = null,
    val isFavorite: Boolean = false
)

