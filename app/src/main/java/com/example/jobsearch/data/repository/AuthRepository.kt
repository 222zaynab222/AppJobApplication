package com.example.jobsearch.data.repository

import com.example.jobsearch.data.api.ApiClient
import com.example.jobsearch.data.api.LoginRequest
import com.example.jobsearch.data.api.RegisterRequest
import com.example.jobsearch.data.local.AppDatabase
import com.example.jobsearch.data.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class AuthRepository(private val database: AppDatabase) {
    private val apiService = ApiClient.apiService
    private val userDao = database.userDao()
    
    suspend fun register(name: String, email: String, password: String, phone: String? = null): Result<String> {
        return try {
            val response = apiService.register(RegisterRequest(name, email, password, phone))
            if (response.isSuccessful && response.body() != null) {
                val authResponse = response.body()!!
                val userWithToken = authResponse.user.copy(token = authResponse.token)
                userDao.insertUser(userWithToken)
                Result.success(authResponse.token)
            } else {
                Result.failure(Exception("Erreur d'inscription: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun login(email: String, password: String): Result<String> {
        return try {
            val response = apiService.login(LoginRequest(email, password))
            if (response.isSuccessful && response.body() != null) {
                val authResponse = response.body()!!
                val userWithToken = authResponse.user.copy(token = authResponse.token)
                userDao.insertUser(userWithToken)
                Result.success(authResponse.token)
            } else {
                Result.failure(Exception("Email ou mot de passe incorrect"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun logout(token: String) {
        try {
            apiService.logout(token)
        } catch (e: Exception) {
            // Ignorer les erreurs de déconnexion
        } finally {
            userDao.deleteUser()
        }
    }
    
    fun getCurrentUser(): Flow<User?> {
        return userDao.getCurrentUser()
    }
    
    suspend fun getCurrentUserToken(): String? {
        return userDao.getCurrentUser().first()?.token
    }
}

