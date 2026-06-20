package com.example.domain.usecase.task

import com.example.domain.repository.TaskRepository

class LoadCompletedTasksUseCase(private val taskRepository: TaskRepository) {
    fun invoke() = taskRepository.getCompletedTasks()
}