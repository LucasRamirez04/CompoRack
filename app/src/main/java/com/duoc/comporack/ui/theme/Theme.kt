package com.duoc.comporack.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// La app siempre usa tema oscuro con su propia paleta (sin colores dinámicos del sistema)
private val EsquemaColoresOscuro = darkColorScheme(
    primary = AzulPrimario,
    onPrimary = Color.White,
    secondary = AzulClaro,
    background = FondoApp,
    onBackground = Color.White,
    surface = FondoTarjeta,
    onSurface = Color.White,
    onSurfaceVariant = TextoSecundario,
    surfaceContainerHigh = FondoElevado,
    outline = BordeSutil,
    error = RojoError
)

@Composable
fun CompoRackTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EsquemaColoresOscuro,
        typography = Typography,
        content = content
    )
}