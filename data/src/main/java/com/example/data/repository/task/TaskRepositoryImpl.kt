package com.example.data.repository.task

import com.example.data.repository.task.mapper.toTask
import com.example.data.repository.task.mapper.toTaskCompletionStatus
import com.example.data.repository.task.mapper.toTaskEntity
import com.example.data.repository.task.mapper.toTaskName
import com.example.data.storage.task.TaskStorage
import com.example.domain.models.task.AddTaskParam
import com.example.domain.models.task.DeleteTaskParam
import com.example.domain.models.task.SearchTasksParam
import com.example.domain.models.task.Task
import com.example.domain.models.task.UpdateTaskCompletionStatusParam
import com.example.domain.models.task.UpdateTaskNameParam
import com.example.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TaskRepositoryImpl(private val taskStorage: TaskStorage) : TaskRepository {
    override fun getTodoTasks(): Flow<List<Task>> =
        taskStorage.getTasks(completed = false).map { list ->
            list.map { taskEntity ->
                taskEntity.toTask()
            }
        }

    override fun getCompletedTasks(): Flow<List<Task>> =
        taskStorage.getTasks(completed = true).map { list ->
            list.map { taskEntity ->
                taskEntity.toTask()
            }
        }

    override fun searchTodoTasks(param: SearchTasksParam): Flow<List<Task>> =
        taskStorage.searchTasks(completed = false, name = param.name).map { list ->
            list.map { taskEntity ->
                taskEntity.toTask()
            }
        }

    override fun searchCompletedTasks(param: SearchTasksParam): Flow<List<Task>> =
        taskStorage.searchTasks(completed = true, name = param.name).map { list ->
            list.map { taskEntity ->
                taskEntity.toTask()
            }
        }

    override suspend fun insertTask(param: AddTaskParam) =
        taskStorage.insertTask(taskEntity = param.toTaskEntity())

    override suspend fun updateTaskCompletionStatus(param: UpdateTaskCompletionStatusParam) =
        taskStorage.updateTaskCompletionStatus(taskCompletionStatus = param.toTaskCompletionStatus())

    override suspend fun updateTaskName(param: UpdateTaskNameParam) =
        taskStorage.updateTaskName(taskName = param.toTaskName())

    override suspend fun deleteTask(param: DeleteTaskParam) =
        taskStorage.deleteTaskById(id = param.id)

    override suspend fun deleteCompletedTasks() = taskStorage.deleteTasks(completed = true)
}