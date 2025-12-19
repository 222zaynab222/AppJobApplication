package com.example.jobsearch.data.api

import com.example.jobsearch.data.model.Job
import com.example.jobsearch.data.model.JobApplication
import com.example.jobsearch.data.model.User
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    
    // Authentication
    @POST("api/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>
    
    @POST("api/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>
    
    @POST("api/logout")
    suspend fun logout(@Header("Authorization") token: String): Response<ApiResponse>
    
    // User
    @GET("api/user")
    suspend fun getUser(@Header("Authorization") token: String): Response<User>
    
    @PUT("api/user")
    suspend fun updateUser(
        @Header("Authorization") token: String,
        @Body user: User
    ): Response<User>
    
    // Jobs
    @GET("api/jobs")
    suspend fun getJobs(
        @Header("Authorization") token: String,
        @Query("search") search: String? = null,
        @Query("location") location: String? = null,
        @Query("type") type: String? = null
    ): Response<List<Job>>
    
    @GET("api/jobs/{id}")
    suspend fun getJob(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<Job>
    
    // Applications
    @GET("api/applications")
    suspend fun getApplications(@Header("Authorization") token: String): Response<List<JobApplication>>
    
    @POST("api/applications")
    suspend fun createApplication(
        @Header("Authorization") token: String,
        @Body request: ApplicationRequest
    ): Response<JobApplication>
    
    @GET("api/applications/{id}")
    suspend fun getApplication(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<JobApplication>
}

data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String,
    val phone: String? = null
)

data class LoginRequest(
    val email: String,
    val password: String
)

data class AuthResponse(
    val user: User,
    val token: String,
    val message: String
)

data class ApplicationRequest(
    val jobId: Int,
    val coverLetter: String? = null
)

data class ApiResponse(
    val message: String,
    val success: Boolean
)

