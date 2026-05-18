package com.example.matrusneh.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColors = lightColorScheme(
    primary = Pink40,
    onPrimary = Cream,
    primaryContainer = Pink80,
    secondary = Purple40,
    onSecondary = Cream,
    secondaryContainer = Purple80,
    tertiary = Purple40,
    background = Cream,
    surface = SurfaceLight,
    surfaceVariant = Pink80,
)

private val DarkColors = darkColorScheme(
    primary = Pink80,
    onPrimary = SurfaceDark,
    primaryContainer = Purple40,
    secondary = Purple80,
    onSecondary = SurfaceDark,
    secondaryContainer = Purple40,
    tertiary = Pink80,
    background = SurfaceDark,
    surface = SurfaceDark,
)

@Composable
fun MatruSnehTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColors
        else -> LightColors
    }
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}
