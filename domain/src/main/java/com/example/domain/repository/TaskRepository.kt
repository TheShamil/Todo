package com.example.domain.repository

import com.example.domain.models.task.AddTaskParam
import com.example.domain.models.task.DeleteTaskParam
import com.example.domain.models.task.SearchTasksParam
import com.example.domain.models.task.Task
import com.example.domain.models.task.UpdateTaskCompletionStatusParam
import com.example.domain.models.task.UpdateTaskNameParam
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    fun getTodoTasks(): Flow<List<Task>>

    fun getCompletedTasks(): Flow<List<Task>>

    fun searchTodoTasks(param: SearchTasksParam): Flow<List<Task>>

    fun searchCompletedTasks(param: SearchTasksParam): Flow<List<Task>>

    suspend fun insertTask(param: AddTaskParam)

    suspend fun updateTaskCompletionStatus(param: UpdateTaskCompletionStatusParam)

    suspend fun updateTaskName(param: UpdateTaskNameParam)

    suspend fun deleteTask(param: DeleteTaskParam)

    suspend fun deleteCompletedTasks()
}