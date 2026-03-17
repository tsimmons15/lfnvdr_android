package com.example.nutritiontracker.ui.screens

import com.example.nutritiontracker.domain.model.log.LogEntry
import com.example.nutritiontracker.ui.log.LogItem

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LogScreen(navController: NavHostController) {

    val logs = sampleLogs()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Activity Log") },
                /*navigationIcon = {
                    IconButton(onClick = { /* go back */ }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },*/
                actions = {
                    IconButton(onClick = { /* search ingredients */ }) {
                        Icon(Icons.Filled.Search, contentDescription = "Search")
                    }
                    IconButton(onClick = { /* filter */ }) {
                        Icon(Icons.Filled.FilterList, contentDescription = "Filter")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* add new log */ }
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Add Log"
                )
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(logs) { log ->
                LogItem(log)
            }
        }
    }
}

fun sampleLogs(): List<LogEntry> {

    return listOf(

        LogEntry(
            title = "Workout Completed",
            description = "Finished upper body session",
            time = "10:42 AM",
            icon = Icons.Filled.FitnessCenter
        ),

        LogEntry(
            title = "Message Sent",
            description = "Sent update to project team",
            time = "9:15 AM",
            icon = Icons.Filled.Email
        ),

        LogEntry(
            title = "Task Completed",
            description = "Finished Compose UI module",
            time = "Yesterday",
            icon = Icons.Filled.CheckCircle
        )

    )

}