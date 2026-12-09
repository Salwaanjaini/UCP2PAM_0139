
package com.example.ternakku.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = PinkPrimary,
    onPrimary = Color.White,

    secondary = PinkDark,
    onSecondary = Color.White,

    background = PinkBackground,
    onBackground = PinkText,

    surface = PinkSurface,
    onSurface = PinkText,

    surfaceVariant = PinkCard,
    onSurfaceVariant = PinkSecondaryText,

    outline = PinkBorder,
    error = PinkDanger
)

@Composable
fun TernakKUTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
