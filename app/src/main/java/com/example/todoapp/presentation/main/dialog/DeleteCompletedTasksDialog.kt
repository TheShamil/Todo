package com.example.todoapp.presentation.main.dialog

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.todoapp.R

@Composable
fun DeleteCompletedTasksDialog(
    deleteCompletedTasks: () -> Unit,
    onDismissRequest: () -> Unit
) {
    AlertDialog(
        title = { Text(text = stringResource(id = R.string.delete_all_completed_tasks)) },
        onDismissRequest = { onDismissRequest() },
        confirmButton = {
            TextButton(onClick = { deleteCompletedTasks() }) {
                Text(text = stringResource(id = R.string.delete))
            }
        },
        dismissButton = {
            TextButton(onClick = { onDismissRequest() }) {
                Text(text = stringResource(id = R.string.cancel))
            }
        }
    )
}