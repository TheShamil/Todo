package com.example.todoapp.presentation.main.composable

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp

@Composable
fun SearchField(searchTasks: (name: String) -> Unit) {
    var searchName by rememberSaveable { mutableStateOf("") }

    AutoFocusedTextField(
        value = searchName,
        onValueChange = {
            searchName = it
            searchTasks(searchName)
        },
        modifier = Modifier.fillMaxWidth(),
        textStyle = TextStyle(fontSize = 19.sp),
        singleLine = true
    )
}