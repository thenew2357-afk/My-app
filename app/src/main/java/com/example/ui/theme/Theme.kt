package com.example.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = PulseLavender,
    onPrimary = PulseLavenderDark,
    primaryContainer = PulseActiveContainer,
    onPrimaryContainer = PulseLavender,
    secondary = PulsePinkAccent,
    onSecondary = Color(0xFF4A2532),
    secondaryContainer = PulseDarkElevated,
    onSecondaryContainer = PulsePinkAccent,
    tertiary = PulseRedAccent,
    onTertiary = PulseRedDark,
    background = PulseDarkBg,
    onBackground = TextPrimary,
    surface = PulseDarkSurface,
    onSurface = TextPrimary,
    surfaceVariant = PulseDarkCard,
    onSurfaceVariant = TextSecondary,
    surfaceContainer = PulseDarkSurface,
    surfaceContainerHigh = PulseDarkElevated,
    surfaceContainerHighest = PulseDarkContainer,
    outline = PulseBorder,
    outlineVariant = PulseBorderSubtle
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = DarkColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = PulseDarkBg.toArgb()
            window.navigationBarColor = PulseDarkBg.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
            WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

