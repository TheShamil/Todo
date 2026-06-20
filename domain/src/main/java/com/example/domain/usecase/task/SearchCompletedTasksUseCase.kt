package com.example.domain.usecase.task

import com.example.domain.models.task.SearchTasksParam
import com.example.domain.repository.TaskRepository

class SearchCompletedTasksUseCase(private val taskRepository: TaskRepository) {
    fun invoke(param: SearchTasksParam) = taskRepository.searchCompletedTasks(param = param)
}