package com.example.data.repository.theme

import com.example.data.repository.theme.mapper.toNightModeName
import com.example.data.repository.theme.mapper.toThemeConfiguration
import com.example.data.storage.theme.ThemeStorage
import com.example.domain.models.theme.NightMode
import com.example.domain.models.theme.ThemeConfiguration
import com.example.domain.repository.ThemeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ThemeRepositoryImpl(private val themeStorage: ThemeStorage) : ThemeRepository {
    override fun getThemeConfiguration(): Flow<ThemeConfiguration> =
        themeStorage.getThemeConfiguration().map { themeConfigurationRaw ->
            themeConfigurationRaw.toThemeConfiguration()
        }

    override suspend fun changeNightMode(nightMode: NightMode) =
        themeStorage.changeNightMode(nightModeName = nightMode.toNightModeName())

    override suspend fun toggleDynamicColors(dynamicColors: Boolean) =
        themeStorage.toggleDynamicColors(dynamicColors = dynamicColors)
}