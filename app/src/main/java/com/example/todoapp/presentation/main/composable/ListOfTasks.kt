package com.example.todoapp.presentation.main.composable

import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.domain.models.task.Task
import com.example.todoapp.R
import com.example.todoapp.presentation.main.dialog.UpdateTaskNameDialog
import com.example.todoapp.util.ImmutableList

@Composable
fun ListOfTasks(
    modifier: Modifier = Modifier,
    tasks: ImmutableList<Task>,
    updateTaskCompletionStatus: (id: Int, completed: Boolean) -> Unit,
    updateTaskName: (id: Int, name: String) -> Unit,
    deleteTask: (id: Int) -> Unit
) {
    LazyColumn(modifier = modifier) {
        // Параметр key для оптимизации (чтобы при удалении или добавлении элемента композился
        // только он, а не все остальные элементы списка, т. к., например, при добавлении айтема
        // у всех айтемов ниже его уникальный ключ key прибавляется на 1, т. к. он привязан к
        // индексу элемента в списке, и они все потребуют перерисовки. В нашем же случае у всех
        // key разный и никак не меняется в течение времени, поэтому лишних рекомпозиций не
        // происходит).
        items(items = tasks, key = { it.id }) { task ->
            var isTaskMenuExpanded by remember { mutableStateOf(false) }

            var showUpdateTaskNameDialog by rememberSaveable { mutableStateOf(false) }
            if (showUpdateTaskNameDialog) UpdateTaskNameDialog(
                updateTaskName = { taskName ->
                    updateTaskName(task.id, taskName)
                    showUpdateTaskNameDialog = false
                },
                onDismissRequest = { showUpdateTaskNameDialog = false }
            )

            ListItem(
                headlineContent = {
                    Text(text = task.name)
                },
                modifier = Modifier.clickable {
                    updateTaskCompletionStatus(task.id, !task.completed)
                },
                leadingContent = {
                    Checkbox(checked = task.completed, onCheckedChange = {
                        updateTaskCompletionStatus(task.id, !task.completed)
                    })
                },
                trailingContent = {
                    IconButton(onClick = { isTaskMenuExpanded = true }) {
                        Icon(imageVector = Icons.Rounded.MoreVert, contentDescription = "More")
                    }
                    DropdownMenu(
                        expanded = isTaskMenuExpanded,
                        onDismissRequest = { isTaskMenuExpanded = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text(text = stringResource(id = R.string.edit)) },
                            onClick = {
                                isTaskMenuExpanded = false
                                showUpdateTaskNameDialog = true
                            },
                            leadingIcon = { Icon(Icons.Rounded.Edit, contentDescription = "Edit") }
                        )
                        DropdownMenuItem(
                            text = { Text(text = stringResource(id = R.string.delete)) },
                            onClick = {
                                deleteTask(task.id)
                                isTaskMenuExpanded = false
                            },
                            leadingIcon = {
                                Icon(Icons.Rounded.Delete, contentDescription = "Delete")
                            }
                        )
                    }
                }
            )
        }
    }
}