package com.gttms.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = BrandBlue,
    onPrimary = Color.White,
    secondary = SlateLabel,
    background = WhiteSurface,
    onBackground = Color.Black,
    surface = WhiteSurface,
    onSurface = Color.Black,
    surfaceVariant = Color(0xFFF6F7FB),
    onSurfaceVariant = SlateLabel,
    outline = BorderGrey,
)

private val DarkColors = darkColorScheme(
    primary = BrandBlue,
    onPrimary = Color.White,
    secondary = DarkTextSecondary,
    background = DarkBackground,
    onBackground = DarkTextPrimary,
    surface = DarkCardSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = Color(0xFF23283D),
    onSurfaceVariant = DarkTextSecondary,
    outline = BorderGrey,
)

@Composable
fun GTTMSTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content,
    )
}
