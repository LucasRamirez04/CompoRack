package com.duoc.comporack.ui

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.duoc.comporack.ui.theme.AzulClaro

// Línea luminosa que sube y baja sobre la cámara para indicar que se está escaneando
@Composable
fun LineaEscaneo(modifier: Modifier = Modifier) {
    val transicionEscaneo = rememberInfiniteTransition(label = "escaneo")
    // 0f es el borde superior del marco y 1f el inferior
    val avanceLinea by transicionEscaneo.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "avanceLinea"
    )

    Canvas(modifier = modifier) {
        val margenLateral = 16.dp.toPx()
        val altoResplandor = 48.dp.toPx()
        val posicionVertical = size.height * (0.08f + avanceLinea * 0.84f)

        // Resplandor suave alrededor de la línea
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(Color.Transparent, AzulClaro.copy(alpha = 0.35f), Color.Transparent),
                startY = posicionVertical - altoResplandor / 2,
                endY = posicionVertical + altoResplandor / 2
            ),
            topLeft = Offset(margenLateral, posicionVertical - altoResplandor / 2),
            size = Size(size.width - margenLateral * 2, altoResplandor)
        )
        drawLine(
            color = AzulClaro,
            start = Offset(margenLateral, posicionVertical),
            end = Offset(size.width - margenLateral, posicionVertical),
            strokeWidth = 3.dp.toPx()
        )
    }
}