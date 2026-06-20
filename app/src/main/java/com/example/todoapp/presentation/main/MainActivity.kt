package com.example.todoapp.presentation.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.todoapp.presentation.main.composable.NavBar
import com.example.todoapp.presentation.main.screen.CompletedScreen
import com.example.todoapp.presentation.main.screen.SettingsScreen
import com.example.todoapp.presentation.main.screen.TodoScreen
import com.example.todoapp.presentation.theme.TodoAppTheme
import com.example.todoapp.util.ImmutableList
import com.example.todoapp.util.nightmode.shouldUseDarkTheme
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent { Main() }
    }
}

@Composable
private fun Main() {
    val viewModel: MainViewModel = koinViewModel()
    val navController = rememberNavController()

    // В идеале, конечно, нужно было создать класс-двойник класса ThemeConfiguration, помеченный
    // аннотацией Immutable, как я это сделал с Immutable списками todoTasks и completedTasks ниже,
    // потому что ThemeConfiguration хоть и является data классом с неизменяемыми val полями, но не
    // является стабильным и вызывает лишние рекомпозиции. Не стабилен он, т. к. лежит в модуле, в
    // котором не действует Jetpack Compose, т. е. если бы он лежал в модуле app, то Jetpack Compose
    // автоматом для себя пометил бы класс аннотацией Stable во время компиляции (со слов сайта:
    // https://multithreaded.stitchfix.com/blog/2022/08/05/jetpack-compose-recomposition/, начиная
    // с заголовка: Gotcha - Implicitly @Stable Data Classes & Multi-Module Apps). Не знаю насчет
    // enum-а NightMode, но вроде тоже нужно было создать его двойник, т. к. он не примитивный тип
    // и не String, поэтому он не стабилен. Но я знаю точно, что после того как я создал как для
    // ThemeConfiguration, так и для NightMode Immutable двойники и начал использовать эти двойники
    // во всех Composable-ах вместо прежних Non-Immutable классов, то кол-во рекомпозиций
    // уменьшилось, что означает, что это так и работает.
    //
    // Но я решил не делать двойники, потому что я не конца уверен, где нужно использовать именно
    // их, а не прежние классы, чтобы не вызывать лишних рекомпозиций, потому что это добавило бы
    // запутанности в код и потому что кол-во лишних рекомпозиций не так значительно (макс. 1-2
    // штуки), поэтому я решил, что двойники делать просто не имеет смысла.
    val themeConfiguration by viewModel.themeConfiguration.collectAsStateWithLifecycle()

    val todoTasks = ImmutableList(viewModel.todoTasks.collectAsStateWithLifecycle().value)
    val completedTasks = ImmutableList(viewModel.completedTasks.collectAsStateWithLifecycle().value)

    // Почему то в самом начале запуска приложения как Room, так и DataStore возвращают дефолтные
    // данные (N, nightMode = SYSTEM, хотя он установлен на Light, из-за чего если в системе сейчас
    // установлена темная тема, то при запуске приложения возникают визуальные артефакты, так как
    // приложению сначала устанавливается темная тема (SYSTEM), а только потом уже светлая (Light)).
    //
    // После этих дефолтных значений видимо происходит еще одна рекомпозиция и в переменные
    // поступают уже правильные данные.
    //
    // Проверить это все можно с помощью такой конструкции:
    //
    // Log.d(
    //     "--------------------------------------",
    //     "${themeConfiguration.nightMode} + ${themeConfiguration.dynamicColors}" +
    //             " + $todoTasks + $completedTasks"
    // )

    TodoAppTheme(
        darkTheme = themeConfiguration.nightMode.shouldUseDarkTheme(),
        dynamicColor = themeConfiguration.dynamicColors
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            bottomBar = { NavBar(navController = navController) }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = NavigationItem.Todo.route,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues = innerPadding),
                enterTransition = { EnterTransition.None },
                exitTransition = { ExitTransition.None }
            ) {
                composable(route = NavigationItem.Todo.route) {
                    TodoScreen(
                        todoTasks = todoTasks,
                        searchTasks = viewModel::searchTodoTasks,
                        cancelSearchForTasks = viewModel::cancelSearchForTodoTasks,
                        addTask = viewModel::addTask,
                        updateTaskCompletionStatus = viewModel::updateTaskCompletionStatus,
                        updateTaskName = viewModel::updateTaskName,
                        deleteTask = viewModel::deleteTask
                    )
                }
                composable(route = NavigationItem.Completed.route) {
                    CompletedScreen(
                        completedTasks = completedTasks,
                        searchTasks = viewModel::searchCompletedTasks,
                        cancelSearchForTasks = viewModel::cancelSearchForCompletedTasks,
                        deleteCompletedTasks = viewModel::deleteCompletedTasks,
                        updateTaskCompletionStatus = viewModel::updateTaskCompletionStatus,
                        updateTaskName = viewModel::updateTaskName,
                        deleteTask = viewModel::deleteTask
                    )
                }
                composable(route = NavigationItem.Settings.route) {
                    // Как я делал проверки рекомпозиций экранов навигации. Вот, кстати, последний
                    // случай, когда я проверял влияет ли на появление лишних рекомпозиций то, что
                    // класс ThemeConfiguration и enum NightMode не помечены аннотацией Immutable:
                    // Rebugger(
                    //     trackMap = mapOf(
                    //         "themeConfiguration" to themeConfiguration,
                    //         "themeConfiguration.nightMode" to themeConfiguration.nightMode,
                    //         "themeConfiguration.dynamicColors" to
                    //                 themeConfiguration.dynamicColors
                    //     ),
                    //     composableName = "SettingsScreen in MainActivity"
                    // )

                    SettingsScreen(
                        currentNightMode = themeConfiguration.nightMode,
                        changeNightMode = viewModel::changeNightMode,
                        dynamicColors = themeConfiguration.dynamicColors,
                        toggleDynamicColors = viewModel::toggleDynamicColors
                    )
                }
            }
        }
    }
}