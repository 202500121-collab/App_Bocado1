package com.example.app_bocado1.ui.theme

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

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = BocadoVerde,
    secondary = BocadoCoral,
    tertiary = BocadoVerde,
    background = BocadoCrema,
    surface = BocadoBlanco,
    onPrimary = BocadoBlanco,
    onSecondary = BocadoBlanco,
    onTertiary = BocadoBlanco,
    onBackground = BocadoVerde,
    onSurface = BocadoVerde
)

@Composable
fun App_Bocado1Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography.copy(
            bodyLarge = Typography.bodyLarge.copy(
                fontFamily = BocadoFuente
            ),
            bodyMedium = Typography.bodyMedium.copy(
                fontFamily = BocadoFuente
            ),
            bodySmall = Typography.bodySmall.copy(
                fontFamily = BocadoFuente
            ),
            titleLarge = Typography.titleLarge.copy(
                fontFamily = BocadoFuente
            ),
            titleMedium = Typography.titleMedium.copy(
                fontFamily = BocadoFuente
            ),
            titleSmall = Typography.titleSmall.copy(
                fontFamily = BocadoFuente
            ),
            labelLarge = Typography.labelLarge.copy(
                fontFamily = BocadoFuente
            ),
            labelMedium = Typography.labelMedium.copy(
                fontFamily = BocadoFuente
            ),
            labelSmall = Typography.labelSmall.copy(
                fontFamily = BocadoFuente
            )
        ),
        content = content
    )
}