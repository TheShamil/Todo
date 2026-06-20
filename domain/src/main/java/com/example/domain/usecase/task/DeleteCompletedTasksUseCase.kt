package com.example.domain.usecase.task

import com.example.domain.repository.TaskRepository

class DeleteCompletedTasksUseCase(private val taskRepository: TaskRepository) {
    suspend fun invoke() = taskRepository.deleteCompletedTasks()
}