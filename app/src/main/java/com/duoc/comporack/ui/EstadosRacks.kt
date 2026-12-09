package com.duoc.comporack.ui

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.duoc.comporack.ui.theme.AzulClaro
import com.duoc.comporack.ui.theme.AzulPrimario
import com.duoc.comporack.ui.theme.BordeSutil
import com.duoc.comporack.ui.theme.FondoElevado
import com.duoc.comporack.ui.theme.FondoTarjeta
import com.duoc.comporack.ui.theme.RojoError
import com.duoc.comporack.ui.theme.TextoSecundario

// Tarjetas de muestra con un brillo en movimiento mientras cargan los racks
@Composable
fun EsqueletoRacks() {
    val transicionBrillo = rememberInfiniteTransition(label = "brillo")
    val posicionBrillo by transicionBrillo.animateFloat(
        initialValue = -300f,
        targetValue = 900f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1100, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "posicionBrillo"
    )
    val pincelBrillo = Brush.linearGradient(
        colors = listOf(FondoElevado, BordeSutil, FondoElevado),
        start = Offset(posicionBrillo, 0f),
        end = Offset(posicionBrillo + 300f, 0f)
    )

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        repeat(4) {
            TarjetaEsqueleto(pincelBrillo)
        }
    }
}

// Imita la forma de TarjetaRack: ícono a la izquierda y tres líneas de texto
@Composable
private fun TarjetaEsqueleto(pincel: Brush) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = FondoTarjeta),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, FondoElevado)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BloqueEsqueleto(pincel, ancho = 48.dp, alto = 48.dp)
            Spacer(modifier = Modifier.width(16.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                BloqueEsqueleto(pincel, ancho = 140.dp, alto = 18.dp)
                BloqueEsqueleto(pincel, ancho = 100.dp, alto = 12.dp)
                BloqueEsqueleto(pincel, ancho = 180.dp, alto = 10.dp)
            }
        }
    }
}

@Composable
private fun BloqueEsqueleto(pincel: Brush, ancho: Dp, alto: Dp) {
    Box(
        modifier = Modifier
            .size(width = ancho, height = alto)
            .clip(RoundedCornerShape(6.dp))
            .background(pincel)
    )
}

// Pantalla de error con ícono grande, explicación y botón para reintentar
@Composable
fun ErrorRacks(detalleError: String, onReintentar: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(96.dp)
                .clip(CircleShape)
                .background(RojoError.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.CloudOff,
                contentDescription = "Sin conexión",
                tint = RojoError,
                modifier = Modifier.size(52.dp)
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "No pudimos cargar los racks",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Revisa tu conexión a internet y vuelve a intentarlo.",
            color = TextoSecundario,
            fontSize = 14.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = detalleError,
            color = AzulClaro,
            fontSize = 11.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = onReintentar,
            colors = ButtonDefaults.buttonColors(containerColor = AzulPrimario)
        ) {
            Icon(Icons.Default.Refresh, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Reintentar")
        }
    }
}