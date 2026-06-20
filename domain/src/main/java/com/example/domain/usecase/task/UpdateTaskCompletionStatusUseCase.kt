package com.example.domain.usecase.task

import com.example.domain.models.task.UpdateTaskCompletionStatusParam
import com.example.domain.repository.TaskRepository

class UpdateTaskCompletionStatusUseCase(private val taskRepository: TaskRepository) {
    suspend fun invoke(param: UpdateTaskCompletionStatusParam) =
        taskRepository.updateTaskCompletionStatus(param = param)
}