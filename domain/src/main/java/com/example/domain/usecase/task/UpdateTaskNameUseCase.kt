package com.example.domain.usecase.task

import com.example.domain.models.task.UpdateTaskNameParam
import com.example.domain.repository.TaskRepository

class UpdateTaskNameUseCase(private val taskRepository: TaskRepository) {
    suspend fun invoke(param: UpdateTaskNameParam) = taskRepository.updateTaskName(param = param)
}