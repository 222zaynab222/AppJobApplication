package com.example.jobsearch.data.repository

import com.example.jobsearch.data.api.ApiClient
import com.example.jobsearch.data.api.ApplicationRequest
import com.example.jobsearch.data.local.AppDatabase
import com.example.jobsearch.data.model.JobApplication
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class ApplicationRepository(private val database: AppDatabase) {
    private val apiService = ApiClient.apiService
    private val applicationDao = database.applicationDao()
    
    suspend fun getApplications(token: String): List<JobApplication> {
        return try {
            val response = apiService.getApplications(token)
            if (response.isSuccessful && response.body() != null) {
                val applications = response.body()!!
                applications.forEach { applicationDao.insertApplication(it) }
            }
            applicationDao.getAllApplications().first()
        } catch (e: Exception) {
            applicationDao.getAllApplications().first()
        }
    }
    
    fun getAllApplicationsFlow(): Flow<List<JobApplication>> {
        return applicationDao.getAllApplications()
    }
    
    suspend fun createApplication(token: String, jobId: Int, coverLetter: String? = null): Result<JobApplication> {
        return try {
            val response = apiService.createApplication(token, ApplicationRequest(jobId, coverLetter))
            if (response.isSuccessful && response.body() != null) {
                val application = response.body()!!
                applicationDao.insertApplication(application)
                Result.success(application)
            } else {
                Result.failure(Exception("Erreur lors de la candidature"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

