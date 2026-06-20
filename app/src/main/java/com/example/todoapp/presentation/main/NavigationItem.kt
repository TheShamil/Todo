package com.example.todoapp.presentation.main

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.todoapp.R

sealed class NavigationItem(
    val route: String,
    @StringRes val label: Int,
    @DrawableRes val selectedIcon: Int,
    @DrawableRes val unselectedIcon: Int
) {
    data object Todo : NavigationItem(
        route = "todo",
        label = R.string.todo,
        selectedIcon = R.drawable.box,
        unselectedIcon = R.drawable.box
    )

    data object Completed : NavigationItem(
        route = "completed",
        label = R.string.completed,
        selectedIcon = R.drawable.filled_check_box,
        unselectedIcon = R.drawable.outline_check_box
    )

    data object Settings : NavigationItem(
        route = "settings",
        label = R.string.settings,
        selectedIcon = R.drawable.filled_settings,
        unselectedIcon = R.drawable.outline_settings
    )
}