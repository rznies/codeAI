package com.runanywhere.startup_hackathon20.ui.theme

import androidx.compose.ui.graphics.Color

// Dark Theme - Apple-inspired cohesive palette
// Background & Surface colors
val DarkBackground = Color(0xFF000000)  // Pure black for OLED
val DarkSurface = Color(0xFF121212)  // Elevated surface
val DarkSurfaceVariant = Color(0xFF1E1E1E)  // Cards & containers
val DarkOutline = Color(0xFF2C2C2C)  // Subtle borders

// Primary accent - Electric Blue
val PrimaryDark = Color(0xFF0A84FF)  // iOS-style blue
val PrimaryContainerDark = Color(0xFF1A1A2E)  // Subtle blue container
val OnPrimaryDark = Color(0xFF000000)
val OnPrimaryContainerDark = Color(0xFF64B5F6)

// Secondary accent - Purple
val SecondaryDark = Color(0xFFBB86FC)
val SecondaryContainerDark = Color(0xFF1A1625)  // Subtle purple container
val OnSecondaryDark = Color(0xFF000000)
val OnSecondaryContainerDark = Color(0xFFD1BCFF)

// Text colors with proper contrast
val TextPrimaryDark = Color(0xFFFFFFFF)
val TextSecondaryDark = Color(0xFFB0B0B0)
val TextTertiaryDark = Color(0xFF707070)

// CodeAIde specific colors
val CodeBlockBackground = Color(0xFFF5F5F5)  // Light gray for code blocks
val CodeBlockBackgroundDark = Color(0xFF1A1A1A)  // Deep dark for code blocks
val CodeTextColor = Color(0xFF1976D2)  // Blue for code text
val CodeTextColorDark = Color(0xFF64B5F6)  // Bright blue for dark mode

// Mode chip colors - Vibrant & high contrast
val ExplainModeColor = Color(0xFF34C759)  // iOS Green
val ExplainModeColorDark = Color(0xFF30D158)  // Brighter for dark mode
val DebugModeColor = Color(0xFFFF453A)  // iOS Red
val DebugModeColorDark = Color(0xFFFF6961)  // Brighter for dark mode
val PracticeModeColor = Color(0xFF0A84FF)  // iOS Blue
val PracticeModeColorDark = Color(0xFF409CFF)  // Brighter for dark mode
val QuickHelpModeColor = Color(0xFFFF9F0A)  // iOS Orange
val QuickHelpModeColorDark = Color(0xFFFFB340)  // Brighter for dark mode

// Language selector colors - Enhanced contrast
val PythonColor = Color(0xFF3776AB)  // Python blue
val PythonColorDark = Color(0xFF4B8BBE)
val JavaColor = Color(0xFFE76F00)  // Java orange
val JavaColorDark = Color(0xFFFF8C1A)
val KotlinColor = Color(0xFF7F52FF)  // Kotlin purple
val KotlinColorDark = Color(0xFF9D6FFF)

// Success, Warning, Error states
val SuccessColor = Color(0xFF34C759)
val WarningColor = Color(0xFFFF9F0A)
val ErrorColor = Color(0xFFFF453A)

// Shimmer effect colors
val ShimmerBaseColor = Color(0xFF1E1E1E)
val ShimmerHighlightColor = Color(0xFF2C2C2C)