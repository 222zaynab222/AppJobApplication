package com.example.jobsearch.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jobsearch.data.local.AppDatabase
import com.example.jobsearch.data.model.JobApplication
import com.example.jobsearch.data.repository.ApplicationRepository
import com.example.jobsearch.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ApplicationViewModel(private val database: AppDatabase) : ViewModel() {
    private val repository = ApplicationRepository(database)
    private val authRepository = AuthRepository(database)
    
    private val _applications = MutableStateFlow<List<JobApplication>>(emptyList())
    val applications: StateFlow<List<JobApplication>> = _applications.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()
    
    fun loadApplications() {
        viewModelScope.launch {
            _isLoading.value = true
            val token = authRepository.getCurrentUserToken()
            if (token != null) {
                val applicationList = repository.getApplications("Bearer $token")
                _applications.value = applicationList
            }
            _isLoading.value = false
        }
    }
    
    fun createApplication(jobId: Int, coverLetter: String? = null) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            val token = authRepository.getCurrentUserToken()
            if (token != null) {
                repository.createApplication("Bearer $token", jobId, coverLetter)
                    .onSuccess {
                        _isLoading.value = false
                        loadApplications()
                    }
                    .onFailure { exception ->
                        _isLoading.value = false
                        _errorMessage.value = exception.message
                    }
            } else {
                _isLoading.value = false
                _errorMessage.value = "Non authentifié"
            }
        }
    }
    
    fun clearError() {
        _errorMessage.value = null
    }
}

