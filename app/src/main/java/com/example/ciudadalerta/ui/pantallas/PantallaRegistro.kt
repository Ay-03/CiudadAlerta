package com.example.ciudadalerta.ui.pantallas

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ciudadalerta.R
import com.example.ciudadalerta.ui.componentes.CampoClave
import com.example.ciudadalerta.ui.componentes.FormField
import com.example.ciudadalerta.ui.theme.CiudadAlertaTheme

@Composable
fun PantallaRegistro(
    cargando: Boolean,
    errorAuth: String?,
    onRegistrar: (nombre: String, email: String, clave: String) -> Unit,
    onVolver: () -> Unit
) {
    var nombre by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var clave by rememberSaveable { mutableStateOf("") }
    var repetir by rememberSaveable { mutableStateOf("") }
    var mostrarErrores by rememberSaveable { mutableStateOf(false) }

    val errorNombre = if (nombre.isBlank()) "El nombre es obligatorio" else null
    val errorEmail = if (!email.contains("@")) "Introduce un correo valido" else null
    val errorClave = if (clave.length < 6) "La contraseña debe tener al menos 6 caracteres" else null
    val errorRepetir = if (repetir != clave) "Las contraseñas no coinciden" else null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // flecha para volver atras
        IconButton(onClick = onVolver) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver al inicio de sesion")
        }
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo",
                modifier = Modifier
                    .width(240.dp)
                    .height(90.dp)
            )
        }

        Text("Crear cuenta", style = MaterialTheme.typography.headlineMedium)

        FormField(
            value = nombre, onValueChange = { nombre = it }, label = "Nombre completo",
            error = if (mostrarErrores) errorNombre else null
        )
        FormField(
            value = email, onValueChange = { email = it }, label = "Correo electronico",
            error = if (mostrarErrores) errorEmail else null,
            keyboardType = KeyboardType.Email
        )
        CampoClave(
            value = clave, onValueChange = { clave = it }, label = "Contraseña",
            error = if (mostrarErrores) errorClave else null
        )
        CampoClave(
            value = repetir, onValueChange = { repetir = it }, label = "Repetir contraseña",
            error = if (mostrarErrores) errorRepetir else null
        )

        if (errorAuth != null) {
            Text(errorAuth, color = MaterialTheme.colorScheme.error)
        }

        Button(
            onClick = {
                mostrarErrores = true
                if (errorNombre == null && errorEmail == null &&
                    errorClave == null && errorRepetir == null
                ) {
                    onRegistrar(nombre.trim(), email.trim(), clave)
                }
            },
            enabled = !cargando,
            shape = RoundedCornerShape(15.dp),
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            if (cargando) {
                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
            } else {
                Text("Registrarme")
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(text = "¿Ya tienes cuenta?")
            TextButton(onClick = onVolver ) {
                Text(
                    text = "Inicia sesion",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaRegistroPreview() {
    CiudadAlertaTheme {
        PantallaRegistro(
            cargando = false,
            errorAuth = null,
            onRegistrar = { _, _, _ -> },
            onVolver = {}
        )
    }
}