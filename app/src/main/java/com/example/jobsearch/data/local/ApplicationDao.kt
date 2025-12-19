package com.example.jobsearch.data.local

import androidx.room.*
import com.example.jobsearch.data.model.JobApplication
import kotlinx.coroutines.flow.Flow

@Dao
interface ApplicationDao {
    @Query("SELECT * FROM job_applications")
    fun getAllApplications(): Flow<List<JobApplication>>
    
    @Query("SELECT * FROM job_applications WHERE userId = :userId")
    fun getUserApplications(userId: Int): Flow<List<JobApplication>>
    
    @Query("SELECT * FROM job_applications WHERE id = :id")
    suspend fun getApplicationById(id: Int): JobApplication?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertApplication(application: JobApplication)
    
    @Update
    suspend fun updateApplication(application: JobApplication)
    
    @Delete
    suspend fun deleteApplication(application: JobApplication)
}

