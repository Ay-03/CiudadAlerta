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
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ciudadalerta.R
import com.example.ciudadalerta.ui.componentes.CampoClave
import com.example.ciudadalerta.ui.componentes.FormField
import com.example.ciudadalerta.ui.theme.CiudadAlertaTheme
import com.google.android.play.integrity.internal.n

@Composable
fun PantallaLogin(
    cargando: Boolean,
    errorAuth: String?,
    onEntrar: (email: String, clave: String) -> Unit,
    onIrARegistro: () -> Unit,
    onIrARecuperar: () -> Unit
) {
    // lo escrito se conserva al girar el movil
    var email by rememberSaveable { mutableStateOf("") }
    var clave by rememberSaveable { mutableStateOf("") }
    var mostrarErrores by rememberSaveable { mutableStateOf(false) }

    // validacion null si el campo esta bien
    val errorEmail = if (!email.contains("@")) "Introduce un correo valido" else null
    val errorClave = if (clave.length < 6) "La contraseña debe tener al menos 6 caracteres" else null



    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Logo",
            modifier = Modifier
                .width(220.dp)
                .height(80.dp)
        )

        Text(
            "Inicia sesion para avisar de los problemas de tu ciudad",
            style = MaterialTheme.typography.bodyMedium
        )

        FormField(
            value = email,
            onValueChange = { email = it },
            label = "Correo electronico",
            error = if (mostrarErrores) errorEmail else null,
            keyboardType = KeyboardType.Email
        )
        CampoClave(
            value = clave,
            onValueChange = { clave = it },
            label = "Contraseña",
            error = if (mostrarErrores) errorClave else null
        )

        // error devuelto por Firebase
        if (errorAuth != null) {
            Text(errorAuth, color = MaterialTheme.colorScheme.error)
        }

        TextButton(
            onClick = onIrARecuperar,
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("¿Olvidaste tu contraseña?")
        }
        Button(
            onClick = {
                mostrarErrores = true
                if (errorEmail == null && errorClave == null) {
                    onEntrar(email.trim(), clave)
                }
            },
            enabled = !cargando,
            shape = RoundedCornerShape(15.dp),
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            if (cargando) {
                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
            } else {
                Text("Iniciar sesion")
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "¿Aún no tienes cuenta?")
            TextButton(onClick = onIrARegistro ) {
                Text(
                    text = "Crear cuenta",
                    fontWeight = FontWeight.Bold
                )
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun PantallaLoginPreview() {
    CiudadAlertaTheme {
        PantallaLogin(
            cargando = false,
            errorAuth = null,
            onEntrar = { _, _ -> },
            onIrARegistro = {},
            onIrARecuperar = {}
        )
    }
}