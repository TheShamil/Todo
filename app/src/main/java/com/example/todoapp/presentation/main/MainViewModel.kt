package com.example.todoapp.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.models.task.AddTaskParam
import com.example.domain.models.task.DeleteTaskParam
import com.example.domain.models.task.SearchTasksParam
import com.example.domain.models.task.UpdateTaskCompletionStatusParam
import com.example.domain.models.task.UpdateTaskNameParam
import com.example.domain.models.theme.NightMode
import com.example.domain.models.theme.ThemeConfiguration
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
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class MainViewModel(
    private val loadTodoTasksUseCase: LoadTodoTasksUseCase,
    private val loadCompletedTasksUseCase: LoadCompletedTasksUseCase,
    private val searchTodoTasksUseCase: SearchTodoTasksUseCase,
    private val searchCompletedTasksUseCase: SearchCompletedTasksUseCase,
    private val addTaskUseCase: AddTaskUseCase,
    private val updateTaskCompletionStatusUseCase: UpdateTaskCompletionStatusUseCase,
    private val updateTaskNameUseCase: UpdateTaskNameUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase,
    private val deleteCompletedTasksUseCase: DeleteCompletedTasksUseCase,
    getThemeConfigurationUseCase: GetThemeConfigurationUseCase,
    private val changeNightModeUseCase: ChangeNightModeUseCase,
    private val toggleDynamicColorsUseCase: ToggleDynamicColorsUseCase
) : ViewModel() {
    private val searchTodoName = MutableStateFlow<String?>(value = null)

    val todoTasks = searchTodoName.flatMapLatest { searchName ->
        if (searchName.isNullOrEmpty()) loadTodoTasksUseCase.invoke()
        else searchTodoTasksUseCase.invoke(param = SearchTasksParam(name = searchName))
    }.stateIn(
        // Чтобы все операции на потоке происходили в viewModelScope.
        scope = viewModelScope,
        // Чтобы сбор потока останавливался, когда на него никто не подписан, но не прерывался в те
        // моменты, когда подписка исчезает на короткий промежуток времени и потом снова
        // возвращается (5 секунд).
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    private val searchCompletedName = MutableStateFlow<String?>(value = null)

    val completedTasks = searchCompletedName.flatMapLatest { searchName ->
        if (searchName.isNullOrEmpty()) loadCompletedTasksUseCase.invoke()
        else searchCompletedTasksUseCase.invoke(param = SearchTasksParam(name = searchName))
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val themeConfiguration = getThemeConfigurationUseCase.invoke().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ThemeConfiguration(nightMode = NightMode.SYSTEM, dynamicColors = true)
    )

    fun searchTodoTasks(name: String) {
        searchTodoName.value = name
    }

    fun cancelSearchForTodoTasks() {
        searchTodoName.value = null
    }

    fun searchCompletedTasks(name: String) {
        searchCompletedName.value = name
    }

    fun cancelSearchForCompletedTasks() {
        searchCompletedName.value = null
    }

    fun addTask(name: String) {
        viewModelScope.launch {
            addTaskUseCase.invoke(param = AddTaskParam(name = name))
        }
    }

    fun updateTaskName(id: Int, name: String) {
        viewModelScope.launch {
            updateTaskNameUseCase.invoke(param = UpdateTaskNameParam(id = id, name = name))
        }
    }

    fun updateTaskCompletionStatus(id: Int, completed: Boolean) {
        viewModelScope.launch {
            updateTaskCompletionStatusUseCase.invoke(
                param = UpdateTaskCompletionStatusParam(
                    id = id,
                    completed = completed
                )
            )
        }
    }

    fun deleteTask(id: Int) {
        viewModelScope.launch {
            deleteTaskUseCase.invoke(param = DeleteTaskParam(id = id))
        }
    }

    fun deleteCompletedTasks() {
        viewModelScope.launch {
            deleteCompletedTasksUseCase.invoke()
        }
    }

    fun changeNightMode(nightMode: NightMode) {
        viewModelScope.launch {
            changeNightModeUseCase.invoke(nightMode = nightMode)
        }
    }

    fun toggleDynamicColors(dynamicColors: Boolean) {
        viewModelScope.launch {
            toggleDynamicColorsUseCase.invoke(dynamicColors = dynamicColors)
        }
    }
}