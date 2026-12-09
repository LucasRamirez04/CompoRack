package com.duoc.comporack.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.duoc.comporack.ui.theme.AzulClaro
import com.duoc.comporack.ui.theme.AzulPrimario
import com.duoc.comporack.ui.theme.BordeSutil
import com.duoc.comporack.ui.theme.FondoApp
import com.duoc.comporack.ui.theme.FondoElevado
import com.duoc.comporack.ui.theme.FondoTarjeta
import com.duoc.comporack.ui.theme.FuenteMono
import com.duoc.comporack.ui.theme.RojoError
import com.duoc.comporack.ui.theme.TextoSecundario
import com.duoc.comporack.R
import com.duoc.comporack.data.SessionManager
import com.duoc.comporack.viewmodel.PerfilViewModel

@Composable
fun PerfilScreen(
    navController: NavController
) {
    // Instanciamos el PerfilViewModel y el SessionManager (igual que en el Login)
    val viewModel: PerfilViewModel = viewModel()
    val context = LocalContext.current
    val sessionManager: SessionManager = remember { SessionManager(context) }
    val perfil = viewModel.perfil

    // Al abrir la vista, pide el perfil a la API con el id guardado al iniciar sesión
    LaunchedEffect(Unit) {
        viewModel.cargarPerfil(
            usuarioSesion = sessionManager.obtenerUsuario(),
            idUsuario = sessionManager.obtenerIdUsuario()
        )
    }

    Scaffold(
        containerColor = FondoApp,
        bottomBar = { BarraNavegacion(navController = navController, rutaActual = "perfil") }
    ) { paddingInterno ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterno)
                .padding(24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Encabezado: logo + titulo
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = R.drawable.compo_rack_logo),
                    contentDescription = "Logo CompoRack",
                    modifier = Modifier.size(56.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Mi Perfil",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "CUENTA DE INSPECTOR",
                        style = MaterialTheme.typography.titleSmall,
                        color = Color(0xFF64748B),
                        letterSpacing = 1.2.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Tarjeta con avatar, usuario y rol
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = FondoTarjeta),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, FondoElevado)
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Person,
                        contentDescription = "Avatar",
                        tint = AzulClaro,
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(FondoElevado)
                            .padding(12.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = "INSPECTOR CERTIFICADO",
                            color = AzulClaro,
                            fontSize = 12.sp,
                            letterSpacing = 1.2.sp
                        )
                        Text(
                            text = perfil.usuario,
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = perfil.rol,
                            color = TextoSecundario,
                            fontSize = 13.sp
                        )
                        if (perfil.cuentaActiva) {
                            Text(
                                text = "● CUENTA ACTIVA",
                                color = Color(0xFF22C55E),
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Círculo de carga mientras llega la respuesta de Xano
            if (viewModel.cargando) {
                CircularProgressIndicator(color = AzulClaro)
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Mensaje de error si fallo la API
            if (viewModel.mensajeError.tieneError) {
                Text(
                    text = viewModel.mensajeError.mensaje,
                    color = RojoError,
                    fontSize = 13.sp
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            Text(
                text = "INFORMACIÓN PROFESIONAL",
                color = AzulClaro,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.2.sp
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Campos de solo lectura
            CampoSoloLectura(etiqueta = "Usuario", valor = perfil.usuario)
            Spacer(modifier = Modifier.height(12.dp))
            CampoSoloLectura(etiqueta = "Rol", valor = perfil.rol)
            Spacer(modifier = Modifier.height(12.dp))
            CampoSoloLectura(etiqueta = "ID Empleado", valor = perfil.idEmpleado, fuenteValor = FuenteMono)

            Spacer(modifier = Modifier.height(24.dp))

            // Boton que abre el modal
            Button(
                onClick = { viewModel.abrirModal() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = FondoElevado)
            ) {
                Text(
                    text = "Hacer petición para cambiar datos",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }

            // Animacion al enviar la peticion
            AnimatedVisibility(visible = viewModel.peticionEnviada) {
                Text(
                    text = "Petición enviada. Será revisada por un administrador.",
                    color = Color(0xFF22C55E),
                    modifier = Modifier.padding(top = 12.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Cierra la sesion guardada y vuelve al login
            OutlinedButton(
                onClick = {
                    sessionManager.cerrarSesion()
                    navController.navigate("login") {
                        popUpTo("racks") { inclusive = true }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text(
                    text = "Cerrar sesión",
                    color = RojoError,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }

    // Modal con el formulario de peticion
    if (viewModel.mostrarModal) {
        AlertDialog(
            onDismissRequest = { viewModel.cerrarModal() },
            containerColor = FondoTarjeta,
            title = {
                Text(text = "Solicitar cambio de datos", color = Color.White)
            },
            text = {
                OutlinedTextField(
                    value = viewModel.peticion,
                    onValueChange = { viewModel.actualizarPeticion(it) },
                    label = { Text("¿Qué dato quieres cambiar?") },
                    isError = viewModel.errorPeticion.tieneError,
                    supportingText = {
                        if (viewModel.errorPeticion.tieneError) {
                            Text(
                                text = viewModel.errorPeticion.mensaje,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = coloresCampo()
                )
            },
            confirmButton = {
                Button(
                    onClick = { viewModel.enviarPeticion() },
                    colors = ButtonDefaults.buttonColors(containerColor = AzulPrimario)
                ) {
                    Text("Enviar")
                }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.cerrarModal() }) {
                    Text("Cancelar", color = TextoSecundario)
                }
            }
        )
    }
}

// Campo de texto que solo muestra el dato (con candado)
@Composable
private fun CampoSoloLectura(
    etiqueta: String,
    valor: String,
    // Los identificadores usan la fuente monoespaciada
    fuenteValor: FontFamily? = null
) {
    OutlinedTextField(
        value = valor,
        onValueChange = {},
        readOnly = true,
        textStyle = LocalTextStyle.current.copy(
            fontFamily = fuenteValor ?: LocalTextStyle.current.fontFamily
        ),
        shape = RoundedCornerShape(12.dp),
        label = { Text(etiqueta) },
        singleLine = true,
        trailingIcon = {
            Icon(
                imageVector = Icons.Filled.Lock,
                contentDescription = "Solo lectura",
                tint = TextoSecundario
            )
        },
        modifier = Modifier.fillMaxWidth(),
        colors = coloresCampo()
    )
}

// Paleta colores
@Composable
fun coloresCampo() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = Color.White,
    unfocusedTextColor = Color.White,
    focusedBorderColor = AzulClaro,
    unfocusedBorderColor = BordeSutil,
    focusedLabelColor = AzulClaro,
    unfocusedLabelColor = TextoSecundario,
    cursorColor = Color.White,
    errorTextColor = Color.White
)

// --- PREVIEW PARA ANDROID STUDIO ---
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun VistaPerfil() {
    PerfilScreen(navController = rememberNavController())
}