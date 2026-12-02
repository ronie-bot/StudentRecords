package com.example.studentrecords.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// Member 5: customise light and dark schemes
private val DarkColors = darkColorScheme(primary = Purple80, secondary = PurpleGrey80)
private val LightColors = lightColorScheme(primary = Purple40, secondary = PurpleGrey40)

@Composable
fun StudentRecordsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}
