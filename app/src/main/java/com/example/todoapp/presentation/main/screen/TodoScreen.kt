package com.example.todoapp.presentation.main.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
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
import com.example.todoapp.presentation.main.dialog.AddTaskDialog
import com.example.todoapp.util.ImmutableList

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoScreen(
    todoTasks: ImmutableList<Task>,
    searchTasks: (name: String) -> Unit,
    cancelSearchForTasks: () -> Unit,
    addTask: (name: String) -> Unit,
    updateTaskCompletionStatus: (id: Int, completed: Boolean) -> Unit,
    updateTaskName: (id: Int, name: String) -> Unit,
    deleteTask: (id: Int) -> Unit
) {
    var showAddTaskDialog by rememberSaveable { mutableStateOf(false) }
    if (showAddTaskDialog) AddTaskDialog(
        addTask = { taskName ->
            addTask(taskName)
            showAddTaskDialog = false
        },
        onDismissRequest = { showAddTaskDialog = false }
    )

    var showSearch by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    if (showSearch) SearchField(searchTasks = searchTasks)
                    else Text(text = stringResource(id = NavigationItem.Todo.label))
                },
                actions = {
                    // Делаю один composable, а не разные две штуки в зависимости от значения
                    // showSearch, чтобы когда я нажимал на кнопку поиска, то при смене её на
                    // кнопку отмены эффект нажатия на кнопку (ripple effect) сохранялся, а не
                    // исчезал вместе с нажатой кнопкой.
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
                },
                // Изначально проблема была в том, что моя верхняя панель приложения имела тот же
                // цвет, что и основное содержимое экрана, из-за чего она с ним сливалась.
                //
                // Когда я посмотрел на цвет нижней навигационной и верхней панелей (предварительно
                // прокрутив список на экране немного вниз) в приложении ToDо, на которое я
                // опирался все время разработки, то заметил, что этот цвет одинаковый.
                //
                // Это значило, что для этих двух панелей должен устанавливаться одинаковый цвет, и
                // на сайте Material3 я выяснил, что этот цвет = surface. Но даже вручную установив
                // этот цвет в TopAppBar (MaterialTheme.colorScheme.surface), цвет у панели не
                // поменялся.
                //
                // И потом на сайте стэковерфлоу я выяснил, что да, на самом деле эти панели
                // одинакового цвета, но NavBar имеет цвет surface на глубине elevation в 3.dp, что
                // изменяет его цвет на тот, который мы видим в приложении. И чтобы добиться
                // такого же цвета у TopAppBar, мне нужно было вызвать эту функцию:
                // MaterialTheme.colorScheme.surfaceColorAtElevation(3.dp).
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surfaceColorAtElevation(3.dp)
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddTaskDialog = true }) {
                Icon(imageVector = Icons.Rounded.Add, contentDescription = "Add")
            }
        }
    ) { innerPadding ->
        ListOfTasks(
            modifier = Modifier.padding(innerPadding),
            tasks = todoTasks,
            updateTaskCompletionStatus = updateTaskCompletionStatus,
            updateTaskName = updateTaskName,
            deleteTask = deleteTask
        )
    }
}