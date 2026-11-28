package com.example.ciudadalerta.ui.pantallas

import androidx.compose.foundation.Image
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ciudadalerta.R
import com.example.ciudadalerta.ui.componentes.FormField
import com.example.ciudadalerta.ui.theme.CiudadAlertaTheme

@Composable
fun PantallaRecuperarClave(
    cargando: Boolean,
    errorAuth: String?,
    mensaje: String?,
    onEnviar: (email: String) -> Unit,
    onVolver: () -> Unit
) {
    var email by rememberSaveable { mutableStateOf("") }
    var mostrarErrores by rememberSaveable { mutableStateOf(false) }

    val errorEmail = if (!email.contains("@")) "Introduce un correo valido" else null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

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

        Text("Recuperar contraseña", style = MaterialTheme.typography.headlineMedium)
        Text(
            "Escribe tu correo y te enviaremos un enlace para cambiarla",
            style = MaterialTheme.typography.bodyMedium
        )

        FormField(
            value = email, onValueChange = { email = it }, label = "Correo electronico",
            error = if (mostrarErrores) errorEmail else null,
            keyboardType = KeyboardType.Email
        )

        if (errorAuth != null) {
            Text(errorAuth, color = MaterialTheme.colorScheme.error)
        }
        // confirmacion
        if (mensaje != null) {
            Text(mensaje, color = MaterialTheme.colorScheme.primary)
        }

        Button(
            onClick = {
                mostrarErrores = true
                if (errorEmail == null) onEnviar(email.trim())
            },
            enabled = !cargando,
            shape = RoundedCornerShape(15.dp),
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            if (cargando) {
                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
            } else {
                Text("Enviar enlace")
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            TextButton(onClick = onVolver) { Text("Volver") }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun PantallaRecuperarClavePreview() {
    CiudadAlertaTheme {
        PantallaRecuperarClave(
            cargando = false,
            errorAuth = null,
            mensaje = null,
            onEnviar = {},
            onVolver = {}
        )
    }
}