package com.example.jobsearch.data.local

import androidx.room.*
import com.example.jobsearch.data.model.Job
import kotlinx.coroutines.flow.Flow

@Dao
interface JobDao {
    @Query("SELECT * FROM jobs")
    fun getAllJobs(): Flow<List<Job>>
    
    @Query("SELECT * FROM jobs WHERE id = :id")
    suspend fun getJobById(id: Int): Job?
    
    @Query("SELECT * FROM jobs WHERE isFavorite = 1")
    fun getFavoriteJobs(): Flow<List<Job>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJob(job: Job)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJobs(jobs: List<Job>)
    
    @Update
    suspend fun updateJob(job: Job)
    
    @Delete
    suspend fun deleteJob(job: Job)
    
    @Query("DELETE FROM jobs")
    suspend fun deleteAllJobs()
}

