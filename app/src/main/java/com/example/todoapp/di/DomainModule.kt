package com.example.todoapp.di

import com.example.domain.usecase.task.AddTaskUseCase
import com.example.domain.usecase.task.DeleteCompletedTasksUseCase
import com.example.domain.usecase.task.DeleteTaskUseCase
import com.example.domain.usecase.task.LoadCompletedTasksUseCase
import com.example.domain.usecase.task.LoadTodoTasksUseCase
import com.example.domain.usecase.task.SearchCompletedTasksUseCase
import com.example.domain.usecase.task.SearchTodoTasksUseCase
import com.example.domain.usecase.task.UpdateTaskCompletionStatusUseCase
import com.example.domain.usecase.task.UpdateTaskNameUseCase
import com.example.domain.usecase.theme.ChangeNightModeUseCase
import com.example.domain.usecase.theme.GetThemeConfigurationUseCase
import com.example.domain.usecase.theme.ToggleDynamicColorsUseCase
import org.koin.dsl.module

val domainModule = module {
    factory<LoadTodoTasksUseCase> { LoadTodoTasksUseCase(taskRepository = get()) }

    factory<LoadCompletedTasksUseCase> { LoadCompletedTasksUseCase(taskRepository = get()) }

    factory<SearchTodoTasksUseCase> { SearchTodoTasksUseCase(taskRepository = get()) }

    factory<SearchCompletedTasksUseCase> { SearchCompletedTasksUseCase(taskRepository = get()) }

    factory<AddTaskUseCase> { AddTaskUseCase(taskRepository = get()) }

    factory<UpdateTaskCompletionStatusUseCase> {
        UpdateTaskCompletionStatusUseCase(taskRepository = get())
    }

    factory<UpdateTaskNameUseCase> { UpdateTaskNameUseCase(taskRepository = get()) }

    factory<DeleteTaskUseCase> { DeleteTaskUseCase(taskRepository = get()) }

    factory<DeleteCompletedTasksUseCase> { DeleteCompletedTasksUseCase(taskRepository = get()) }

    factory<GetThemeConfigurationUseCase> { GetThemeConfigurationUseCase(themeRepository = get()) }

    factory<ChangeNightModeUseCase> { ChangeNightModeUseCase(themeRepository = get()) }

    factory<ToggleDynamicColorsUseCase> { ToggleDynamicColorsUseCase(themeRepository = get()) }
}