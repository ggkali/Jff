package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color

private val DevMartDarkColorScheme = darkColorScheme(
    primary = DarkIndigo,
    onPrimary = Color(0xFF0B0D12),
    secondary = DarkPink,
    onSecondary = Color(0xFF0B0D12),
    tertiary = EmeraldBuy,
    onTertiary = Color.White,
    background = DarkBgBody,
    onBackground = DarkTextMain,
    surface = DarkBgCard,
    onSurface = DarkTextHeading,
    surfaceVariant = DarkBgCardElevated,
    onSurfaceVariant = DarkTextMuted,
    error = DarkPriceRose,
    onError = Color(0xFF0B0D12),
    outline = DarkBorderSubtle
)

private val DevMartLightColorScheme = lightColorScheme(
    primary = LightIndigo,
    onPrimary = Color.White,
    secondary = LightPink,
    onSecondary = Color.White,
    tertiary = EmeraldBuy,
    onTertiary = Color.White,
    background = LightBgBody,
    onBackground = LightTextMain,
    surface = LightBgCard,
    onSurface = LightTextHeading,
    surfaceVariant = LightBgPlaceholder,
    onSurfaceVariant = LightTextMuted,
    error = LightPriceRose,
    onError = Color.White,
    outline = LightBorderSubtle
)

@Composable
fun DevMartTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DevMartDarkColorScheme else DevMartLightColorScheme
    val devMartColors = if (darkTheme) DarkDevMartColors else LightDevMartColors

    CompositionLocalProvider(LocalDevMartColors provides devMartColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}
