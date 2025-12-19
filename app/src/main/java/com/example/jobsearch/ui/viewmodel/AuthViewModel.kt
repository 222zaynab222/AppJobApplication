package com.example.jobsearch.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jobsearch.data.local.AppDatabase
import com.example.jobsearch.data.model.User
import com.example.jobsearch.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel(private val database: AppDatabase) : ViewModel() {
    private val repository = AuthRepository(database)
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()
    
    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()
    
    init {
        viewModelScope.launch {
            repository.getCurrentUser().collect { user ->
                _currentUser.value = user
            }
        }
    }
    
    fun register(name: String, email: String, password: String, phone: String? = null) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            repository.register(name, email, password, phone)
                .onSuccess { token ->
                    _isLoading.value = false
                }
                .onFailure { exception ->
                    _isLoading.value = false
                    _errorMessage.value = exception.message
                }
        }
    }
    
    fun login(email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            repository.login(email, password)
                .onSuccess { token ->
                    _isLoading.value = false
                }
                .onFailure { exception ->
                    _isLoading.value = false
                    _errorMessage.value = exception.message
                }
        }
    }
    
    fun logout() {
        viewModelScope.launch {
            val token = repository.getCurrentUserToken()
            if (token != null) {
                repository.logout("Bearer $token")
            }
            _currentUser.value = null
        }
    }
    
    fun clearError() {
        _errorMessage.value = null
    }
}

