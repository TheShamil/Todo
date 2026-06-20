package com.example.todoapp.presentation.main.composable

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.todoapp.presentation.main.NavigationItem

private val navigationItems =
    listOf(NavigationItem.Todo, NavigationItem.Completed, NavigationItem.Settings)

@Composable
fun NavBar(navController: NavController) {
    NavigationBar {
        navigationItems.forEach { navItem ->
            val backStackEntry by navController.currentBackStackEntryAsState()
            val selected =
                backStackEntry?.destination?.hierarchy?.any { it.route == navItem.route } == true

            NavigationBarItem(
                selected = selected,
                onClick = {
                    navController.navigate(navItem.route) {
                        // Блоки "{ saveState = true }" и "restoreState = true" нужны, т. к.
                        // без них при нажатии на кнопку поиска в CompletedScreen и при переходе от
                        // CompletedScreen к SettingsScreen и обратно переменная showSearch
                        // сбрасывалась к значению false, видимо, из-за того, что создавался
                        // абсолютно новый компонент CompletedScreen, а старая переменная
                        // showSearch просто забывалась, а сейчас состояние экранов мы сохраняем
                        // и такой ситуации не допускаем.
                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Icon(
                        imageVector = ImageVector.vectorResource(
                            if (selected) navItem.selectedIcon
                            else navItem.unselectedIcon
                        ),
                        contentDescription = stringResource(id = navItem.label)
                    )
                },
                label = { Text(text = stringResource(navItem.label)) }
            )
        }
    }
}