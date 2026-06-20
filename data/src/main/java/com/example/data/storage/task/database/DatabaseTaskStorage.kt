package com.example.data.storage.task.database

import com.example.data.dao.TaskDao
import com.example.data.storage.task.models.TaskCompletionStatus
import com.example.data.storage.task.models.TaskEntity
import com.example.data.storage.task.models.TaskName
import com.example.data.storage.task.TaskStorage
import kotlinx.coroutines.flow.Flow

class DatabaseTaskStorage(private val taskDao: TaskDao) : TaskStorage {
    override fun getTasks(completed: Boolean): Flow<List<TaskEntity>> =
        taskDao.getTasks(completed = completed)

    override fun searchTasks(completed: Boolean, name: String): Flow<List<TaskEntity>> =
        taskDao.searchTasks(completed = completed, name = name)

    override suspend fun insertTask(taskEntity: TaskEntity) =
        taskDao.insertTask(taskEntity = taskEntity)

    override suspend fun updateTaskCompletionStatus(taskCompletionStatus: TaskCompletionStatus) =
        taskDao.updateTaskCompletionStatus(taskCompletionStatus = taskCompletionStatus)

    override suspend fun updateTaskName(taskName: TaskName) =
        taskDao.updateTaskName(taskName = taskName)

    override suspend fun deleteTaskById(id: Int) = taskDao.deleteTaskById(id = id)

    override suspend fun deleteTasks(completed: Boolean) =
        taskDao.deleteTasks(completed = completed)
}