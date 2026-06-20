package com.example.domain.usecase.theme

import com.example.domain.repository.ThemeRepository

class GetThemeConfigurationUseCase(private val themeRepository: ThemeRepository) {
    fun invoke() = themeRepository.getThemeConfiguration()
}