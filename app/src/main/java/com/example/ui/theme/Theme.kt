package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme =
  darkColorScheme(
    primary = ArdbGreenLight,
    onPrimary = Color.Black,
    primaryContainer = ArdbGreenDark,
    onPrimaryContainer = Color.White,
    secondary = CardAmberIcon,
    onSecondary = Color.Black,
    surface = Color(0xFF1E2420),
    onSurface = Color(0xFFE8ECE9),
    background = Color(0xFF131815),
    onBackground = Color(0xFFE8ECE9),
  )

private val LightColorScheme =
  lightColorScheme(
    primary = ArdbGreenPrimary,
    onPrimary = Color.White,
    primaryContainer = ArdbGreenContainer,
    onPrimaryContainer = ArdbOnGreenContainer,
    secondary = CardBlueIcon,
    onSecondary = Color.White,
    tertiary = CardAmberIcon,
    onTertiary = Color.White,
    surface = Color.White,
    onSurface = NeutralDark,
    surfaceVariant = NeutralLight,
    onSurfaceVariant = NeutralMedium,
    background = Color(0xFFF8FAF8),
    onBackground = NeutralDark,
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}

