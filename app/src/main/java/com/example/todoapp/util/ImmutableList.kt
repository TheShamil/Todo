package com.example.todoapp.util

import androidx.compose.runtime.Immutable

// Нужен, чтобы компоненты, принимающие список, если этот список никак не изменился, не
// рекомпозились каждый раз при рекомпозиции других компонентов.
@Immutable
data class ImmutableList<T>(val items: List<T>) : List<T> by items