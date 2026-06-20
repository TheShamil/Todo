package com.example.domain.usecase.theme

import com.example.domain.models.theme.NightMode
import com.example.domain.repository.ThemeRepository

class ChangeNightModeUseCase(private val themeRepository: ThemeRepository) {
    suspend fun invoke(nightMode: NightMode) =
        themeRepository.changeNightMode(nightMode = nightMode)
}