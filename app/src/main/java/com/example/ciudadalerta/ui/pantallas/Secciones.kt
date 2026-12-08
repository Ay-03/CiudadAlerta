package com.example.ciudadalerta.ui.pantallas

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy

data class Seccion(
    val ruta: String,
    val titulo: String,
    val icono: ImageVector
)

val seccionesMenu = listOf(
    Seccion(Rutas.INICIO, "Inicio", Icons.Default.Home),
    Seccion(Rutas.INCIDENCIAS, "Mis incidencias", Icons.Default.List)
)

val seccionesBarra = seccionesMenu.take(2)

fun NavDestination?.esSeccion(seccion: Seccion): Boolean {
    return this?.hierarchy?.any { it.route == seccion.ruta } == true
}

fun NavDestination?.esNivelSuperior(): Boolean {
    return this?.hierarchy?.any {
        it.route == Rutas.PRINCIPAL &&
                this.route != Rutas.DETALLE
    } == true
}

fun NavController.irASeccion(ruta: String) {
    navigate(ruta) {
        popUpTo(Rutas.INICIO) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
