package com.example.myapplication.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val CustomColorScheme = lightColorScheme(
    primary = GreenButton,       // Used for buttons
    onPrimary = WhiteText,       // Text color on buttons
    background = BrownBackground // App background
)

@Composable
fun MyApplicationTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CustomColorScheme,
        typography = Typography,
        content = content
    )
}