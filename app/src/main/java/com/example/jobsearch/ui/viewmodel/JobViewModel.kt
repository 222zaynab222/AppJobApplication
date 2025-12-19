package com.example.jobsearch.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jobsearch.data.local.AppDatabase
import com.example.jobsearch.data.model.Job
import com.example.jobsearch.data.repository.AuthRepository
import com.example.jobsearch.data.repository.JobRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class JobViewModel(private val database: AppDatabase) : ViewModel() {
    private val repository = JobRepository(database)
    private val authRepository = AuthRepository(database)
    
    private val _jobs = MutableStateFlow<List<Job>>(emptyList())
    val jobs: StateFlow<List<Job>> = _jobs.asStateFlow()
    
    private val _selectedJob = MutableStateFlow<Job?>(null)
    val selectedJob: StateFlow<Job?> = _selectedJob.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    
    fun loadJobs(search: String? = null, location: String? = null, type: String? = null) {
        viewModelScope.launch {
            _isLoading.value = true
            val token = authRepository.getCurrentUserToken()
            if (token != null) {
                val jobList = repository.getJobs("Bearer $token", search, location, type)
                _jobs.value = jobList
            }
            _isLoading.value = false
        }
    }
    
    fun getJobById(id: Int) {
        viewModelScope.launch {
            val token = authRepository.getCurrentUserToken()
            if (token != null) {
                _selectedJob.value = repository.getJobById("Bearer $token", id)
            }
        }
    }
    
    fun toggleFavorite(job: Job) {
        viewModelScope.launch {
            repository.toggleFavorite(job)
            loadJobs()
        }
    }
    
    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }
}

