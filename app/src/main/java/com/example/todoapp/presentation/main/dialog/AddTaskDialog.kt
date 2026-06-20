package com.example.todoapp.presentation.main.dialog

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import com.example.todoapp.R
import com.example.todoapp.presentation.main.composable.AutoFocusedTextField

@Composable
fun AddTaskDialog(
    addTask: (name: String) -> Unit,
    onDismissRequest: () -> Unit
) {
    var taskName by rememberSaveable { mutableStateOf("") }

    AlertDialog(
        title = { Text(text = stringResource(id = R.string.enter_task_name)) },
        text = {
            AutoFocusedTextField(
                value = taskName,
                onValueChange = { taskName = it },
                textStyle = TextStyle(fontSize = 18.sp)
            )
        },
        onDismissRequest = { onDismissRequest() },
        confirmButton = {
            TextButton(onClick = { addTask(taskName) }) {
                Text(text = stringResource(id = R.string.add))
            }
        },
        dismissButton = {
            TextButton(onClick = { onDismissRequest() }) {
                Text(text = stringResource(id = R.string.cancel))
            }
        }
    )
}