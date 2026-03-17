package com.example.nutritiontracker.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.nutritiontracker.domain.model.dashboard.DashboardItem

@Composable
fun DashboardContent(modifier: Modifier = Modifier) {

    val dashboardItems = listOf(
        DashboardItem("Profile", Icons.Filled.Person),
        DashboardItem("Messages", Icons.Filled.Email),
        DashboardItem("Settings", Icons.Filled.Settings),
        DashboardItem("Analytics", Icons.Filled.BarChart),
        DashboardItem("Tasks", Icons.Filled.CheckCircle),
        DashboardItem("Help", Icons.Filled.Info)
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)

    ) {

        items(dashboardItems) { item ->
            DashboardCard(item)
        }

    }

}