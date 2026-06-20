package com.example.domain.usecase.theme

import com.example.domain.repository.ThemeRepository

class ToggleDynamicColorsUseCase(private val themeRepository: ThemeRepository) {
    suspend fun invoke(dynamicColors: Boolean) =
        themeRepository.toggleDynamicColors(dynamicColors = dynamicColors)
}