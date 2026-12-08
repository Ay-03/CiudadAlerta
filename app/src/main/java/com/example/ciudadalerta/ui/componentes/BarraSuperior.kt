package com.example.ciudadalerta.ui.componentes

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraSuperior(
    titulo: String,
    esNivelSuperior: Boolean,
    esTransparente: Boolean = false,
    onAbrirMenu: () -> Unit,
    onVolver: () -> Unit,
    onInicio: () -> Unit,
    onIncidencias: () -> Unit,
    onCerrarSesion: () -> Unit
) {
    var menuAbierto by remember { mutableStateOf(false) }

    TopAppBar(
        title = { Text(titulo) },
        navigationIcon = {
            IconButton(
                onClick = {
                    if (esNivelSuperior) onAbrirMenu() else onVolver()
                }
            ) {
                if (esNivelSuperior) {
                    Icon(Icons.Default.Menu, contentDescription = "Abrir menú")
                } else {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                }
            }
        },
        actions = {
            IconButton(onClick = onInicio) {
                Icon(Icons.Default.Home, contentDescription = "Ir al inicio")
            }

            IconButton(onClick = { menuAbierto = true }) {
                Icon(Icons.Default.MoreVert, contentDescription = "Más opciones")
            }

            DropdownMenu(
                expanded = menuAbierto,
                onDismissRequest = { menuAbierto = false }
            ) {
                DropdownMenuItem(
                    text = { Text("Inicio") },
                    onClick = {
                        menuAbierto = false
                        onInicio()
                    }
                )
                DropdownMenuItem(
                    text = { Text("Mis incidencias") },
                    onClick = {
                        menuAbierto = false
                        onIncidencias()
                    }
                )
                DropdownMenuItem(
                    text = { Text("Cerrar sesión") },
                    onClick = {
                        menuAbierto = false
                        onCerrarSesion()
                    }
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = if (esTransparente) Color.Transparent else MaterialTheme.colorScheme.primary,
            titleContentColor = if (esTransparente) Color.White else MaterialTheme.colorScheme.onPrimary,
            navigationIconContentColor = if (esTransparente) Color.White else MaterialTheme.colorScheme.onPrimary,
            actionIconContentColor = if (esTransparente) Color.White else MaterialTheme.colorScheme.onPrimary
        )
    )
}
