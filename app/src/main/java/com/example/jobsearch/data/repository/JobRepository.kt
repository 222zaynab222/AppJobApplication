package com.example.jobsearch.data.repository

import com.example.jobsearch.data.api.ApiClient
import com.example.jobsearch.data.local.AppDatabase
import com.example.jobsearch.data.model.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class JobRepository(private val database: AppDatabase) {
    private val apiService = ApiClient.apiService
    private val jobDao = database.jobDao()
    
    suspend fun getJobs(token: String, search: String? = null, location: String? = null, type: String? = null): List<Job> {
        return try {
            val response = apiService.getJobs(token, search, location, type)
            if (response.isSuccessful && response.body() != null) {
                val jobs = response.body()!!
                jobDao.insertJobs(jobs)
                jobs
            } else {
                // En cas d'erreur, retourner les données locales
                jobDao.getAllJobs().first()
            }
        } catch (e: Exception) {
            // En cas d'erreur réseau, retourner les données locales
            jobDao.getAllJobs().first()
        }
    }
    
    suspend fun getJobById(token: String, id: Int): Job? {
        return try {
            val response = apiService.getJob(token, id)
            if (response.isSuccessful && response.body() != null) {
                val job = response.body()!!
                jobDao.insertJob(job)
                job
            } else {
                jobDao.getJobById(id)
            }
        } catch (e: Exception) {
            jobDao.getJobById(id)
        }
    }
    
    fun getFavoriteJobs(): Flow<List<Job>> {
        return jobDao.getFavoriteJobs()
    }
    
    suspend fun toggleFavorite(job: Job) {
        val updatedJob = job.copy(isFavorite = !job.isFavorite)
        jobDao.updateJob(updatedJob)
    }
}

