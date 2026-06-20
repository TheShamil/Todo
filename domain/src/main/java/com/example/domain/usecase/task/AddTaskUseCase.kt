package com.example.domain.usecase.task

import com.example.domain.models.task.AddTaskParam
import com.example.domain.repository.TaskRepository

class AddTaskUseCase(private val taskRepository: TaskRepository) {
    suspend fun invoke(param: AddTaskParam) = taskRepository.insertTask(param = param)
}