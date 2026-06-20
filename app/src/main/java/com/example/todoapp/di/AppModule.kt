package com.example.todoapp.di

import com.example.todoapp.presentation.main.MainViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    viewModel<MainViewModel> {
        MainViewModel(
            loadTodoTasksUseCase = get(),
            loadCompletedTasksUseCase = get(),
            searchTodoTasksUseCase = get(),
            searchCompletedTasksUseCase = get(),
            addTaskUseCase = get(),
            updateTaskCompletionStatusUseCase = get(),
            updateTaskNameUseCase = get(),
            deleteTaskUseCase = get(),
            deleteCompletedTasksUseCase = get(),
            getThemeConfigurationUseCase = get(),
            changeNightModeUseCase = get(),
            toggleDynamicColorsUseCase = get()
        )
    }
}