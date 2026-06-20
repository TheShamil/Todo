package com.example.data.storage.theme.preferences

import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.data.storage.theme.ThemeStorage
import com.example.data.storage.theme.model.ThemeConfigurationRaw
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

class PreferencesThemeStorage(
    private val preferencesDataStore: DataStore<Preferences>
) : ThemeStorage {
    private object PreferencesKeys {
        val nightModeName = stringPreferencesKey(name = "night_mode_name")
        val dynamicColors = booleanPreferencesKey(name = "dynamic_colors")
    }

    // Тег для логирования ошибок.
    private val tag = this::class.java.simpleName

    override fun getThemeConfiguration(): Flow<ThemeConfigurationRaw> =
        preferencesDataStore.data.catch { exception ->
            // Логируем ошибку.
            exception.localizedMessage?.let { Log.e(tag, it) }
            // В случае ошибки получения preferences выдаем пустые preferences.
            emit(value = emptyPreferences())
        }.map { preferences ->
            ThemeConfigurationRaw(
                nightModeName = preferences[PreferencesKeys.nightModeName],
                dynamicColors = preferences[PreferencesKeys.dynamicColors]
            )
        }

    override suspend fun changeNightMode(nightModeName: String) {
        tryIt {
            preferencesDataStore.edit { preferences ->
                preferences[PreferencesKeys.nightModeName] = nightModeName
            }
        }
    }

    override suspend fun toggleDynamicColors(dynamicColors: Boolean) {
        tryIt {
            preferencesDataStore.edit { preferences ->
                preferences[PreferencesKeys.dynamicColors] = dynamicColors
            }
        }
    }

    private suspend fun tryIt(action: suspend () -> Unit) {
        try {
            action()
        } catch (exception: Exception) {
            // Логируем ошибку.
            exception.localizedMessage?.let { Log.e(tag, it) }
        }
    }
}