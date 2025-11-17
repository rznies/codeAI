package com.runanywhere.startup_hackathon20.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

// Apple-inspired dark theme with cohesive color scheme
private val DarkColorScheme = darkColorScheme(
    // Primary - Electric Blue
    primary = PrimaryDark,
    onPrimary = OnPrimaryDark,
    primaryContainer = PrimaryContainerDark,
    onPrimaryContainer = OnPrimaryContainerDark,

    // Secondary - Purple
    secondary = SecondaryDark,
    onSecondary = OnSecondaryDark,
    secondaryContainer = SecondaryContainerDark,
    onSecondaryContainer = OnSecondaryContainerDark,

    // Tertiary - Orange (for accents)
    tertiary = QuickHelpModeColorDark,
    onTertiary = OnPrimaryDark,

    // Background & Surface
    background = DarkBackground,
    onBackground = TextPrimaryDark,
    surface = DarkSurface,
    onSurface = TextPrimaryDark,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = TextSecondaryDark,

    // Outline
    outline = DarkOutline,
    outlineVariant = DarkSurfaceVariant,

    // Error
    error = ErrorColor,
    onError = OnPrimaryDark
)

// Keeping light theme minimal (app focuses on dark mode)
private val LightColorScheme = lightColorScheme(
    primary = PracticeModeColor,
    secondary = SecondaryDark,
    tertiary = QuickHelpModeColor
)

@Composable
fun Startup_hackathon20Theme(
    darkTheme: Boolean = true,  // Force dark theme for cohesive design
    // Disable dynamic color to use our custom Apple-inspired palette
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    // Always use our custom dark color scheme for consistency
    val colorScheme = DarkColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}