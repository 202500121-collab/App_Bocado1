package com.example.app_bocado1.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// Bocado usa únicamente el tema claro.
private val EsquemaClaro = lightColorScheme(
    primary = BocadoVerde,
    onPrimary = BocadoBlanco,
    secondary = BocadoCoral,
    onSecondary = BocadoBlanco,
    tertiary = BocadoVerde,
    onTertiary = BocadoBlanco,
    background = BocadoCrema,
    onBackground = BocadoVerde,
    surface = BocadoBlanco,
    onSurface = BocadoVerde,
    surfaceVariant = BocadoCrema,
    onSurfaceVariant = BocadoGris,
    outline = BocadoBorde,
    error = BocadoError,
    onError = BocadoBlanco
)

@Composable
fun App_Bocado1Theme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EsquemaClaro,
        typography = Typography,
        content = content
    )
}
