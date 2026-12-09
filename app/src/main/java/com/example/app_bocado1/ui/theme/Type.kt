package com.example.app_bocado1.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.app_bocado1.R

// Tipografía de Bocado (DM Sans)
val BocadoFuente = FontFamily(
    Font(R.font.dm_sans_regular, FontWeight.Normal),
    Font(R.font.dm_sans_medium, FontWeight.Medium),
    Font(R.font.dm_sans_semibold, FontWeight.SemiBold),
    Font(R.font.dm_sans_bold, FontWeight.Bold)
)

private val Base = Typography()

// Todos los estilos de Material usan DM Sans.
val Typography = Typography(
    displayLarge = Base.displayLarge.copy(fontFamily = BocadoFuente),
    displayMedium = Base.displayMedium.copy(fontFamily = BocadoFuente),
    displaySmall = Base.displaySmall.copy(fontFamily = BocadoFuente),
    headlineLarge = Base.headlineLarge.copy(fontFamily = BocadoFuente),
    headlineMedium = Base.headlineMedium.copy(fontFamily = BocadoFuente),
    headlineSmall = Base.headlineSmall.copy(fontFamily = BocadoFuente),
    titleLarge = Base.titleLarge.copy(fontFamily = BocadoFuente),
    titleMedium = Base.titleMedium.copy(fontFamily = BocadoFuente),
    titleSmall = Base.titleSmall.copy(fontFamily = BocadoFuente),
    bodyLarge = Base.bodyLarge.copy(fontFamily = BocadoFuente),
    bodyMedium = Base.bodyMedium.copy(fontFamily = BocadoFuente),
    bodySmall = Base.bodySmall.copy(fontFamily = BocadoFuente),
    labelLarge = Base.labelLarge.copy(fontFamily = BocadoFuente),
    labelMedium = Base.labelMedium.copy(fontFamily = BocadoFuente),
    labelSmall = Base.labelSmall.copy(fontFamily = BocadoFuente)
)
