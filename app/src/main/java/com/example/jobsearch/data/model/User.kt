package com.example.jobsearch.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey
    val id: Int,
    val name: String,
    val email: String,
    val phone: String? = null,
    val resume: String? = null,
    val token: String? = null
)

