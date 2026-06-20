package com.example.domain.usecase.task

import com.example.domain.models.task.DeleteTaskParam
import com.example.domain.repository.TaskRepository

class DeleteTaskUseCase(private val taskRepository: TaskRepository) {
    suspend fun invoke(param: DeleteTaskParam) = taskRepository.deleteTask(param = param)
}