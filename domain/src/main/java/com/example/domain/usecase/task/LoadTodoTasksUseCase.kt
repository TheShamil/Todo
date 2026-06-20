package com.example.domain.usecase.task

import com.example.domain.repository.TaskRepository

class LoadTodoTasksUseCase(private val taskRepository: TaskRepository) {
    fun invoke() = taskRepository.getTodoTasks()
}