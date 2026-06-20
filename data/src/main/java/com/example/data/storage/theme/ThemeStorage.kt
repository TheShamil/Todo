package com.example.data.storage.theme

import com.example.data.storage.theme.model.ThemeConfigurationRaw
import kotlinx.coroutines.flow.Flow

interface ThemeStorage {
    fun getThemeConfiguration() : Flow<ThemeConfigurationRaw>

    suspend fun changeNightMode(nightModeName: String)

    suspend fun toggleDynamicColors(dynamicColors: Boolean)
}