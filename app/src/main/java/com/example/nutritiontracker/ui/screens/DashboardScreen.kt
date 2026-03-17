package com.example.nutritiontracker.ui.screens

import com.example.nutritiontracker.ui.dashboard.DashboardContent

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(navController: NavHostController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Dashboard") },
            )
        }
    ) { padding ->
        DashboardContent(
            modifier = Modifier.padding(padding)
        )
    }
}