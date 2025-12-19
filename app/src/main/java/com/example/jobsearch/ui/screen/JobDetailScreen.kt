package com.example.jobsearch.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.jobsearch.data.local.AppDatabase
import com.example.jobsearch.data.model.Job
import com.example.jobsearch.ui.viewmodel.ApplicationViewModel
import com.example.jobsearch.ui.viewmodel.JobViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JobDetailScreen(navController: NavController, jobId: Int) {
    val context = LocalContext.current
    val database = AppDatabase.getDatabase(context)
    val jobViewModel = remember { JobViewModel(database) }
    val applicationViewModel = remember { ApplicationViewModel(database) }
    
    val job by jobViewModel.selectedJob.collectAsState()
    val isLoading by applicationViewModel.isLoading.collectAsState()
    val errorMessage by applicationViewModel.errorMessage.collectAsState()
    
    LaunchedEffect(jobId) {
        jobViewModel.getJobById(jobId)
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Détails de l'offre") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Retour")
                    }
                }
            )
        },
        floatingActionButton = {
            if (!isLoading && job != null) {
                FloatingActionButton(
                    onClick = {
                        job?.let {
                            applicationViewModel.createApplication(it.id)
                        }
                    }
                ) {
                    Icon(Icons.Default.Send, contentDescription = "Postuler")
                }
            } else if (isLoading) {
                FloatingActionButton(
                    onClick = { }
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        strokeWidth = 2.dp
                    )
                }
            }
        }
    ) { padding ->
        if (job == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            JobDetailContent(
                job = job!!,
                modifier = Modifier.padding(padding),
                errorMessage = errorMessage
            )
        }
    }
}

@Composable
fun JobDetailContent(job: Job, modifier: Modifier = Modifier, errorMessage: String?) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = job.title,
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = job.company,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "Localisation",
                    style = MaterialTheme.typography.labelMedium
                )
                Text(text = job.location)
            }
            Column {
                Text(
                    text = "Type",
                    style = MaterialTheme.typography.labelMedium
                )
                Text(text = job.type)
            }
        }
        
        if (job.salary != null) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Salaire: ${job.salary}",
                style = MaterialTheme.typography.titleMedium
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        Divider()
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "Description",
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = job.description,
            style = MaterialTheme.typography.bodyLarge
        )
        
        if (job.requirements != null) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Exigences",
                style = MaterialTheme.typography.titleLarge
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = job.requirements,
                style = MaterialTheme.typography.bodyLarge
            )
        }
        
        if (errorMessage != null) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

