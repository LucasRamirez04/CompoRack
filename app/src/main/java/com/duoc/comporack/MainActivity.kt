package com.duoc.comporack

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.duoc.comporack.ui.Navegacion
import com.duoc.comporack.ui.theme.CompoRackTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Debe ir antes de super.onCreate para mostrar el splash
        installSplashScreen()
        super.onCreate(savedInstanceState)

        // Barras del sistema transparentes con iconos claros sobre el fondo oscuro
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )

        setContent {
            CompoRackTheme {
                Navegacion()
            }
        }
    }
}