package com.example.todoapp.presentation.main.dialog

import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ListItem
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.domain.models.theme.NightMode
import com.example.todoapp.R
import com.example.todoapp.util.nightmode.stringResource

@Composable
fun SelectNightModeDialog(
    currentNightMode: NightMode,
    selectNightMode: (nightMode: NightMode) -> Unit,
    onDismissRequest: () -> Unit
) {
    AlertDialog(
        title = { Text(text = stringResource(id = R.string.theme)) },
        onDismissRequest = { onDismissRequest() },
        confirmButton = {
            TextButton(onClick = { onDismissRequest() }) {
                Text(text = stringResource(id = R.string.ok))
            }
        },
        text = {
            var selectedOption by rememberSaveable { mutableStateOf(currentNightMode) }

            LazyColumn {
                items(items = NightMode.entries) { nightMode ->
                    ListItem(
                        headlineContent = { Text(text = nightMode.stringResource()) },
                        modifier = Modifier.clickable {
                            selectedOption = nightMode
                            selectNightMode(selectedOption)
                        },
                        leadingContent = {
                            RadioButton(
                                selected = nightMode == selectedOption,
                                onClick = {
                                    selectedOption = nightMode
                                    selectNightMode(selectedOption)
                                }
                            )
                        }
                    )
                }
            }
        }
    )
}