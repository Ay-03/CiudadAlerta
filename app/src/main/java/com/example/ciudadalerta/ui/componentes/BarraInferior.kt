package com.example.ciudadalerta.ui.componentes

import com.example.ciudadalerta.ui.pantallas.Seccion
import com.example.ciudadalerta.ui.pantallas.esSeccion
import com.example.ciudadalerta.ui.pantallas.seccionesBarra
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavDestination

@Composable
fun BarraInferior(
    destino: NavDestination?,
    onSeccionClick: (Seccion) -> Unit
) {
    NavigationBar {
        seccionesBarra.forEach { seccion ->
            NavigationBarItem(
                selected = destino.esSeccion(seccion),
                onClick = { onSeccionClick(seccion) },
                icon = {
                    Icon(seccion.icono, contentDescription = null)
                },
                label = {
                    Text(seccion.titulo)
                }
            )
        }
    }
}
