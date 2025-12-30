package com.example.cbc_point_deduction.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Light color scheme
private val LightColors = lightColorScheme(
    primary = Color(0xFF6200EE),         // purple_500
    onPrimary = Color.White,
    primaryContainer = Color(0xFF3700B3), // purple_700
    secondary = Color(0xFF03DAC5),       // teal_200
    onSecondary = Color.Black,
    secondaryContainer = Color(0xFF018786) // teal_700
)

// Dark color scheme
private val DarkColors = darkColorScheme(
    primary = Color(0xFFBB86FC),
    onPrimary = Color.Black,
    primaryContainer = Color(0xFF3700B3),
    secondary = Color(0xFF03DAC5),
    onSecondary = Color.Black,
    secondaryContainer = Color(0xFF03DAC5)
)

@Composable
fun CbcPointDeductionTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colors,
        typography = Typography(),
        content = content
    )
}
