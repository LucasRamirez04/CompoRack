package com.duoc.comporack.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.duoc.comporack.data.SessionManager
import com.duoc.comporack.model.Componente
import com.duoc.comporack.model.EstadoRevision
import com.duoc.comporack.model.RegistroAnterior
import com.duoc.comporack.ui.theme.AzulClaro
import com.duoc.comporack.ui.theme.AzulPrimario
import com.duoc.comporack.ui.theme.FondoApp
import com.duoc.comporack.ui.theme.FondoElevado
import com.duoc.comporack.ui.theme.FondoTarjeta
import com.duoc.comporack.ui.theme.FuenteMono
import com.duoc.comporack.ui.theme.RojoError
import com.duoc.comporack.ui.theme.TextoSecundario
import com.duoc.comporack.viewmodel.ResumenViewModel

// Colores de estado (mismos tonos que los chips de la pantalla de Racks)
private val VerdeFondo = Color(0xFF064E3B)
private val VerdeTexto = Color(0xFF34D399)
private val RojoFondo = Color(0xFF450A0A)
private val RojoTexto = Color(0xFFF87171)
private val AmbarFondo = Color(0xFF451A03)
private val AmbarTexto = Color(0xFFFBBF24)

@Composable
fun ResumenScreen(
    navController: NavController,
    rackId: Int = 1,
    viewModel: ResumenViewModel = viewModel()
) {
    val context = LocalContext.current
    val sessionManager = remember { SessionManager(context) }

    // Carga (o recarga) el resumen del rack con el técnico de la sesión
    val cargarResumen = {
        viewModel.cargarResumen(
            rackId = rackId,
            nombreTecnico = sessionManager.obtenerUsuario()
        )
    }

    LaunchedEffect(rackId) { cargarResumen() }

    val registro = viewModel.registro
    val mensajeError = viewModel.mensajeError

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoApp)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp)
    ) {
        CabeceraResumen(onVolver = { navController.popBackStack() })

        Spacer(modifier = Modifier.height(16.dp))

        when {
            viewModel.cargando -> {
                Box(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = AzulClaro)
                }
            }

            mensajeError != null -> {
                Box(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = mensajeError, color = RojoError, fontSize = 14.sp)
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = { cargarResumen() },
                            colors = ButtonDefaults.buttonColors(containerColor = AzulPrimario)
                        ) {
                            Text("Reintentar", color = Color.White)
                        }
                    }
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item { TarjetaRegistro(registro) }
                    item { TarjetaProgreso(registro.componentes) }
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "COMPONENTES IDENTIFICADOS",
                                color = AzulClaro,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                letterSpacing = 1.sp
                            )
                            Text(
                                text = "${registro.totalComponente} registrados",
                                color = TextoSecundario,
                                fontSize = 12.sp
                            )
                        }
                    }
                    items(registro.componentes) { componente ->
                        FilaComponente(componente)
                    }
                }
            }
        }

        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp)
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AzulPrimario)
        ) {
            Text(
                text = "Volver a Racks",
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

// Barra superior con botón volver y título
@Composable
private fun CabeceraResumen(onVolver: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
    ) {
        IconButton(onClick = onVolver) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Volver",
                tint = Color.White
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "Resumen de inspección",
            style = MaterialTheme.typography.titleLarge,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}

// Tarjeta principal: estado del registro, rack, fecha y técnico
@Composable
private fun TarjetaRegistro(registro: RegistroAnterior) {
    val colorEstado = if (registro.verificado) VerdeTexto else AmbarTexto
    val fondoEstado = if (registro.verificado) VerdeFondo else AmbarFondo
    val iconoEstado = if (registro.verificado) Icons.Filled.CheckCircle else Icons.Filled.Warning

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = FondoTarjeta),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, FondoElevado)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(48.dp).clip(CircleShape).background(fondoEstado),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = iconoEstado,
                        contentDescription = null,
                        tint = colorEstado,
                        modifier = Modifier.size(30.dp)
                    )
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text(
                        text = registro.estado,
                        color = colorEstado,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = registro.rack,
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FuenteMono
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = FondoElevado)
            Spacer(modifier = Modifier.height(14.dp))

            DatoConIcono(Icons.Filled.CalendarToday, "${registro.fecha} · ${registro.horario}")
            Spacer(modifier = Modifier.height(8.dp))
            DatoConIcono(Icons.Filled.Person, "Técnico: ${registro.tecnico}")
        }
    }
}

// Fila pequeña: ícono + texto
@Composable
private fun DatoConIcono(icono: ImageVector, texto: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icono,
            contentDescription = null,
            tint = AzulClaro,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(text = texto, color = TextoSecundario, fontSize = 13.sp)
    }
}

// Progreso de revisión: barra animada y contadores por estado
@Composable
private fun TarjetaProgreso(componentes: List<Componente>) {
    val total = componentes.size
    val validados = componentes.count { it.estadoRevision is EstadoRevision.Validado }
    val conFalla = componentes.count { it.estadoRevision is EstadoRevision.ConFalla }
    val pendientes = componentes.count { it.estadoRevision is EstadoRevision.Pendiente }

    val progreso = if (total == 0) 0f else validados / total.toFloat()
    // La barra se llena con animación cuando llegan los datos
    val progresoAnimado by animateFloatAsState(
        targetValue = progreso,
        animationSpec = tween(durationMillis = 900),
        label = "progresoValidados"
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = FondoTarjeta),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, FondoElevado)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "PROGRESO DE REVISIÓN",
                    color = AzulClaro,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    letterSpacing = 1.sp
                )
                Text(
                    text = "$validados de $total validados",
                    color = TextoSecundario,
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            LinearProgressIndicator(
                progress = { progresoAnimado },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = VerdeTexto,
                trackColor = FondoElevado
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ContadorEstado(Modifier.weight(1f), validados, "Validados", VerdeFondo, VerdeTexto)
                ContadorEstado(Modifier.weight(1f), conFalla, "Con falla", RojoFondo, RojoTexto)
                ContadorEstado(Modifier.weight(1f), pendientes, "Pendientes", AmbarFondo, AmbarTexto)
            }
        }
    }
}

// Cajita con un número grande y su etiqueta
@Composable
private fun ContadorEstado(
    modifier: Modifier,
    cantidad: Int,
    etiqueta: String,
    colorFondo: Color,
    colorTexto: Color
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(colorFondo)
            .padding(vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = cantidad.toString(),
            color = colorTexto,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Text(text = etiqueta, color = colorTexto, fontSize = 10.sp)
    }
}

// Tarjeta de un componente con su chip de estado
@Composable
private fun FilaComponente(componente: Componente) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = FondoTarjeta),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, FondoElevado)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(FondoElevado),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Memory,
                    contentDescription = null,
                    tint = AzulClaro,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = componente.nombre,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "${componente.categoria} • ID: ${componente.id}",
                    color = TextoSecundario,
                    fontSize = 11.sp,
                    fontFamily = FuenteMono
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            ChipEstado(componente.estadoRevision)
        }
    }
}

// Chip de color según el estado de revisión
@Composable
private fun ChipEstado(estado: EstadoRevision) {
    val (colorFondo, colorTexto) = when (estado) {
        is EstadoRevision.Validado -> VerdeFondo to VerdeTexto
        is EstadoRevision.ConFalla -> RojoFondo to RojoTexto
        is EstadoRevision.Pendiente -> AmbarFondo to AmbarTexto
    }
    Surface(color = colorFondo, shape = RoundedCornerShape(12.dp)) {
        Text(
            text = estado.estado,
            color = colorTexto,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

// --- PREVIEW ---
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun VistaResumen() {
    ResumenScreen(navController = rememberNavController())
}