package com.example.ciudadalerta.ui.componentes

import com.example.ciudadalerta.ui.pantallas.Seccion
import com.example.ciudadalerta.ui.pantallas.esSeccion
import com.example.ciudadalerta.ui.pantallas.seccionesMenu
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import com.google.firebase.auth.FirebaseAuth

@Composable
fun ContenidoMenuLateral(
    destino: NavDestination?,
    onSeccionClick: (Seccion) -> Unit,
    onCerrarSesion: () -> Unit
) {
    val usuario = FirebaseAuth.getInstance().currentUser

    ModalDrawerSheet {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Icon(
                Icons.Default.AccountCircle,
                contentDescription = "Usuario",
                modifier = Modifier.padding(bottom = 8.dp),
                tint = MaterialTheme.colorScheme.primary
            )

            Text(
                text = usuario?.displayName ?: "Usuario",
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = usuario?.email ?: "",
                style = MaterialTheme.typography.bodySmall
            )
        }

        HorizontalDivider()

        seccionesMenu.forEach { seccion ->
            NavigationDrawerItem(
                label = { Text(seccion.titulo) },
                icon = {
                    Icon(seccion.icono, contentDescription = null)
                },
                selected = destino.esSeccion(seccion),
                onClick = { onSeccionClick(seccion) },
                modifier = Modifier.padding(horizontal = 12.dp)
            )
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

        NavigationDrawerItem(
            label = { Text("Cerrar sesión") },
            icon = {
                Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null)
            },
            selected = false,
            onClick = onCerrarSesion,
            modifier = Modifier.padding(horizontal = 12.dp)
        )
    }
}
