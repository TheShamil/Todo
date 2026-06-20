package com.example.todoapp.util.nightmode

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import com.example.domain.models.theme.NightMode

@Composable
fun NightMode.shouldUseDarkTheme() = when (this) {
    NightMode.SYSTEM -> isSystemInDarkTheme()
    NightMode.NO -> false
    NightMode.YES -> true
}