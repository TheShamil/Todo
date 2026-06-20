package com.example.todoapp.util.nightmode

import androidx.compose.runtime.Composable
import com.example.domain.models.theme.NightMode
import com.example.todoapp.R

@Composable
fun NightMode.stringResource() = when (this) {
    NightMode.SYSTEM -> androidx.compose.ui.res.stringResource(id = R.string.system)
    NightMode.NO -> androidx.compose.ui.res.stringResource(id = R.string.light)
    NightMode.YES -> androidx.compose.ui.res.stringResource(id = R.string.dark)
}