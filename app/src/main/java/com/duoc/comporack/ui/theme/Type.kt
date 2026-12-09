package com.duoc.comporack.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.duoc.comporack.R

// Fuente principal para toda la app
val FuenteInter = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_medium, FontWeight.Medium),
    Font(R.font.inter_bold, FontWeight.Bold)
)

// Fuente técnica para IDs y códigos (ej: RACK-1)
val FuenteMono = FontFamily(
    Font(R.font.jetbrains_mono_bold, FontWeight.Bold)
)

private val EstilosBase = Typography()

// Mantiene los tamaños de Material 3 y solo cambia la familia de fuente
val Typography = Typography(
    displayLarge = EstilosBase.displayLarge.copy(fontFamily = FuenteInter),
    displayMedium = EstilosBase.displayMedium.copy(fontFamily = FuenteInter),
    displaySmall = EstilosBase.displaySmall.copy(fontFamily = FuenteInter),
    headlineLarge = EstilosBase.headlineLarge.copy(fontFamily = FuenteInter),
    headlineMedium = EstilosBase.headlineMedium.copy(fontFamily = FuenteInter),
    headlineSmall = EstilosBase.headlineSmall.copy(fontFamily = FuenteInter),
    titleLarge = EstilosBase.titleLarge.copy(fontFamily = FuenteInter),
    titleMedium = EstilosBase.titleMedium.copy(fontFamily = FuenteInter),
    titleSmall = EstilosBase.titleSmall.copy(fontFamily = FuenteInter),
    bodyLarge = EstilosBase.bodyLarge.copy(fontFamily = FuenteInter),
    bodyMedium = EstilosBase.bodyMedium.copy(fontFamily = FuenteInter),
    bodySmall = EstilosBase.bodySmall.copy(fontFamily = FuenteInter),
    labelLarge = EstilosBase.labelLarge.copy(fontFamily = FuenteInter),
    labelMedium = EstilosBase.labelMedium.copy(fontFamily = FuenteInter),
    labelSmall = EstilosBase.labelSmall.copy(fontFamily = FuenteInter)
)