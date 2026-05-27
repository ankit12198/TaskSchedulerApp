package com.example.taskschedulerapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onNavigateToReminder: () -> Unit,
    onNavigateToSync: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Task Scheduler App", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = onNavigateToReminder,
            modifier = Modifier.fillMaxWidth(0.7f)
        ) {
            Text("AlarmManager (Reminders)")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onNavigateToSync,
            modifier = Modifier.fillMaxWidth(0.7f)
        ) {
            Text("WorkManager (Data Sync)")
        }
    }
}
