package com.tasklist.ui.theme

import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color

// Light Theme Colors
val PrimaryLight = Color(0xFF0066CC)
val OnPrimaryLight = Color.White
val BackgroundLight = Color(0xFFF2F2F2)
val OnBackgroundLight = Color(0xFF121212)

// Dark Theme Colors
val PrimaryDark = Color(0xFF3399FF)
val OnPrimaryDark = Color.Black
val BackgroundDark = Color(0xFF121212)
val OnBackgroundDark = Color(0xFFFFFFFF)

// Light Color Scheme
val LightColorScheme = lightColorScheme(
    primary = PrimaryLight,
    onPrimary = OnPrimaryLight,
    background = BackgroundLight,
    onBackground = OnBackgroundLight,
)

// Dark Color Scheme
val DarkColorScheme = darkColorScheme(
    primary = PrimaryDark,
    onPrimary = OnPrimaryDark,
    background = BackgroundDark,
    onBackground = OnBackgroundDark,
)
