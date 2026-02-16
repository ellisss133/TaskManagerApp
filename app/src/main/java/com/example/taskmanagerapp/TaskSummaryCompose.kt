package com.example.taskmanagerapp

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TaskSummaryCompose(tasks: List<TaskAdapter.Task>, onClearDone: () -> Unit) {
    val doneTasks by remember { derivedStateOf { tasks.count { it.isDone.value } } }
    val totalTasks = tasks.size

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text("Всего задач: $totalTasks", style = MaterialTheme.typography.h6)
        Text("Выполнено: $doneTasks",
            style = MaterialTheme.typography.body1,
            modifier = Modifier.padding(top = 4.dp))
        Button(onClick = onClearDone, modifier = Modifier.padding(top = 8.dp)) {
            Text("Очистить выполненные")
        }
    }
}


