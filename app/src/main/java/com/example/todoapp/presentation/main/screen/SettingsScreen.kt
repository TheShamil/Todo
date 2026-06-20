package com.example.todoapp.presentation.main.screen

import android.os.Build
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.surfaceColorAtElevation
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.example.domain.models.theme.NightMode
import com.example.todoapp.R
import com.example.todoapp.presentation.main.NavigationItem
import com.example.todoapp.presentation.main.dialog.SelectNightModeDialog
import com.example.todoapp.util.nightmode.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    currentNightMode: NightMode,
    changeNightMode: (nightMode: NightMode) -> Unit,
    dynamicColors: Boolean,
    toggleDynamicColors: (dynamicColors: Boolean) -> Unit
) {
    // Как я делал проверки рекомпозиций экранов навигации. Вот, кстати, последний
    // случай, когда я проверял влияет ли на появление лишних рекомпозиций то, что
    // класс ThemeConfiguration и enum NightMode не помечены аннотацией Immutable:
    // Rebugger(
    //     trackMap = mapOf(
    //         "currentNightMode" to currentNightMode,
    //         "dynamicColors" to dynamicColors
    //     ),
    //     composableName = "SettingsScreen"
    // )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(id = NavigationItem.Settings.label)) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surfaceColorAtElevation(3.dp)
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = innerPadding)
        ) {
            item {
                var showSelectNightModeDialog by rememberSaveable { mutableStateOf(false) }
                if (showSelectNightModeDialog) SelectNightModeDialog(
                    currentNightMode = currentNightMode,
                    selectNightMode = { nightMode -> changeNightMode(nightMode) },
                    onDismissRequest = { showSelectNightModeDialog = false }
                )

                ListItem(
                    modifier = Modifier.clickable { showSelectNightModeDialog = true },
                    headlineContent = {
                        Text(text = stringResource(id = R.string.theme))
                    },
                    supportingContent = {
                        Text(text = currentNightMode.stringResource())
                    },
                    leadingContent = {
                        Icon(
                            imageVector = ImageVector.vectorResource(id = R.drawable.night_mode),
                            contentDescription = "Theme"
                        )
                    }
                )
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) item {
                ListItem(
                    modifier = Modifier.clickable { toggleDynamicColors(!dynamicColors) },
                    headlineContent = {
                        Text(text = stringResource(id = R.string.use_dynamic_colors))
                    },
                    supportingContent = {
                        Text(text = stringResource(id = R.string.dynamic_colors_description))
                    },
                    leadingContent = {
                        Icon(
                            imageVector = ImageVector.vectorResource(id = R.drawable.palette),
                            contentDescription = "Dynamic colors"
                        )
                    },
                    trailingContent = {
                        Switch(
                            checked = dynamicColors,
                            onCheckedChange = { toggleDynamicColors(!dynamicColors) }
                        )
                    }
                )
            }
        }

        Box(modifier = Modifier.padding(innerPadding))
    }
}