package com.example.data.repository.theme.mapper

import com.example.data.storage.theme.model.ThemeConfigurationRaw
import com.example.domain.models.theme.NightMode
import com.example.domain.models.theme.ThemeConfiguration

fun NightMode.toNightModeName() = name

fun ThemeConfigurationRaw.toThemeConfiguration() = ThemeConfiguration(
    nightMode = nightModeName.let { name: String? ->
        for (nightMode in NightMode.entries) if (nightMode.name == name) return@let nightMode
        NightMode.SYSTEM
    },
    dynamicColors = dynamicColors ?: true
)