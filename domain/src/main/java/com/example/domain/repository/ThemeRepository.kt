package com.example.domain.repository

import com.example.domain.models.theme.NightMode
import com.example.domain.models.theme.ThemeConfiguration
import kotlinx.coroutines.flow.Flow

interface ThemeRepository {
    fun getThemeConfiguration() : Flow<ThemeConfiguration>

    suspend fun changeNightMode(nightMode: NightMode)

    suspend fun toggleDynamicColors(dynamicColors: Boolean)
}