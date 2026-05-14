package com.shishusneh.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ShishuSnehColorScheme = lightColorScheme(
    primary = Pink80,
    onPrimary = Color.White,
    primaryContainer = PinkLight,
    onPrimaryContainer = DeepPink,
    secondary = DeepPink,
    onSecondary = Color.White,
    background = BlushWhite,
    onBackground = Color(0xFF1A1A1A),
    surface = GlassWhite,
    onSurface = Color(0xFF1A1A1A),
    surfaceVariant = Color(0xFFFCE4EC),
    error = Color(0xFFB00020)
)

@Composable
fun ShishuSnehTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ShishuSnehColorScheme,
        typography = Typography,
        content = content
    )
}
