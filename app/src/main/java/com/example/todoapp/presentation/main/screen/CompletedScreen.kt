package com.example.todoapp.presentation.main.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.surfaceColorAtElevation
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.domain.models.task.Task
import com.example.todoapp.presentation.main.NavigationItem
import com.example.todoapp.presentation.main.composable.ListOfTasks
import com.example.todoapp.presentation.main.composable.SearchField
import com.example.todoapp.presentation.main.dialog.DeleteCompletedTasksDialog
import com.example.todoapp.util.ImmutableList

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompletedScreen(
    completedTasks: ImmutableList<Task>,
    searchTasks: (name: String) -> Unit,
    cancelSearchForTasks: () -> Unit,
    deleteCompletedTasks: () -> Unit,
    updateTaskCompletionStatus: (id: Int, completed: Boolean) -> Unit,
    updateTaskName: (id: Int, name: String) -> Unit,
    deleteTask: (id: Int) -> Unit
) {
    var showDeleteCompletedTasksDialog by rememberSaveable { mutableStateOf(false) }
    if (showDeleteCompletedTasksDialog) DeleteCompletedTasksDialog(
        deleteCompletedTasks = {
            deleteCompletedTasks()
            showDeleteCompletedTasksDialog = false
        },
        onDismissRequest = { showDeleteCompletedTasksDialog = false }
    )

    var showSearch by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    if (showSearch) SearchField(searchTasks)
                    else Text(text = stringResource(id = NavigationItem.Completed.label))
                },
                actions = {
                    IconButton(onClick = {
                        if (showSearch) {
                            showSearch = false
                            cancelSearchForTasks()
                        } else showSearch = true
                    }) {
                        if (showSearch)
                            Icon(imageVector = Icons.Filled.Close, contentDescription = "Close")
                        else Icon(imageVector = Icons.Filled.Search, contentDescription = "Search")
                    }

                    if (!showSearch) IconButton(onClick = {
                        if (completedTasks.isNotEmpty()) showDeleteCompletedTasksDialog = true
                    }) {
                        Icon(imageVector = Icons.Filled.Delete, contentDescription = "Delete")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surfaceColorAtElevation(3.dp)
                )
            )
        }
    ) { innerPadding ->
        ListOfTasks(
            modifier = Modifier.padding(innerPadding),
            tasks = completedTasks,
            updateTaskCompletionStatus = updateTaskCompletionStatus,
            updateTaskName = updateTaskName,
            deleteTask = deleteTask
        )
    }
}