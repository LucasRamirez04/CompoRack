package com.duoc.comporack.ui

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.duoc.comporack.data.SessionManager

// Duración común de las transiciones entre pantallas
private const val DURACION_TRANSICION_MS = 350

// Entre estas pantallas solo se desvanece, así la barra inferior no se desliza
private val RUTAS_SIN_DESLIZAMIENTO = setOf("login", "racks", "perfil")

private fun AnimatedContentTransitionScope<NavBackStackEntry>.soloDesvanecer(): Boolean =
    initialState.destination.route in RUTAS_SIN_DESLIZAMIENTO &&
            targetState.destination.route in RUTAS_SIN_DESLIZAMIENTO

// La pantalla nueva entra desvaneciéndose y, si corresponde, deslizando
private fun AnimatedContentTransitionScope<NavBackStackEntry>.entradaPantalla(
    direccion: SlideDirection
): EnterTransition {
    val desvanecer = fadeIn(tween(DURACION_TRANSICION_MS))
    return if (soloDesvanecer()) desvanecer
    else desvanecer + slideIntoContainer(direccion, tween(DURACION_TRANSICION_MS))
}

// La pantalla anterior sale con el mismo criterio
private fun AnimatedContentTransitionScope<NavBackStackEntry>.salidaPantalla(
    direccion: SlideDirection
): ExitTransition {
    val desvanecer = fadeOut(tween(DURACION_TRANSICION_MS))
    return if (soloDesvanecer()) desvanecer
    else desvanecer + slideOutOfContainer(direccion, tween(DURACION_TRANSICION_MS))
}

@Composable
fun Navegacion(){
    val navController = rememberNavController()

    //Configuramos la ruta inicial segun este iniciada la sesion o no
    val sessionManager : SessionManager = SessionManager(LocalContext.current)
    val rutaInicial: String = if (sessionManager.estaIniciada()) "racks" else "login"

    //Declaramos el NavHost con la ruta inicial
    NavHost(
        navController = navController,
        startDestination = rutaInicial,
        // Al avanzar se desliza hacia el inicio; al volver, en sentido contrario
        enterTransition = { entradaPantalla(SlideDirection.Start) },
        exitTransition = { salidaPantalla(SlideDirection.Start) },
        popEnterTransition = { entradaPantalla(SlideDirection.End) },
        popExitTransition = { salidaPantalla(SlideDirection.End) }
    ) {
        //Ruta 1: Login
        composable(route = "login") {
            LoginScreen(navController = navController)
        }
        //Ruta 2: Racks
        composable(route = "racks"){
            RackScreen(navController = navController)
        }
        //Ruta 3: Resumen
        composable(
            route = "resumen/{rackId}",
            arguments = listOf(navArgument("rackId") { type = NavType.IntType })
        ) { backStackEntry ->
            val idRecibido = backStackEntry.arguments?.getInt("rackId") ?: 1
            ResumenScreen(
                navController = navController,
                rackId = idRecibido
            )
        }
        //Ruta 4: Detalle Rack
        composable(
            route = "detalle_rack/{rackId}",
            arguments = listOf(navArgument("rackId") { type = NavType.IntType })
        ) { backStackEntry ->
            val rackId = backStackEntry.arguments?.getInt("rackId") ?: 0
            DetalleRackScreen(navController = navController, rackId = rackId)
        }
        //Ruta 5: Perfil
        composable(route = "perfil") {
            PerfilScreen(navController = navController)
        }
        //Ruta 6: Nuevo registro
        composable(route = "nuevo_registro") {
            NuevoRegistroScreen(navController = navController)
        }
    }
}