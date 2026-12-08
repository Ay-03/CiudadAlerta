package com.example.ciudadalerta.ui.componentes

import android.R.attr.contentDescription
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.ciudadalerta.modelos.Estado
import com.example.ciudadalerta.modelos.Incidencia
import com.example.ciudadalerta.ui.theme.EstadoEnCurso
import com.example.ciudadalerta.ui.theme.EstadoPendiente
import com.example.ciudadalerta.ui.theme.EstadoResuelta

// foto de internet; mientras carga se ve un fondo gris. Sin foto, cuadro con texto
@Composable
fun FotoIncidencia(incidencia: Incidencia, modifier: Modifier = Modifier) {
    if (incidencia.fotoRes != null) {
        AsyncImage(
            model = incidencia.fotoRes,
            contentDescription = incidencia.titulo,
            contentScale = ContentScale.Crop,
            modifier = modifier.background(MaterialTheme.colorScheme.surfaceVariant)
        )
    } else {
        Box(
            modifier = modifier.background(MaterialTheme.colorScheme.outline),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Sin foto",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.surface
            )
        }
    }
}

// color de cada estado (los valores estan en Color.kt)
fun Estado.colorEstado(): Color = when (this) {
    Estado.PENDIENTE -> EstadoPendiente
    Estado.EN_CURSO -> EstadoEnCurso
    Estado.RESUELTA -> EstadoResuelta
}

// sirve para el estado y para "X activas"; fondo suave del mismo color que el texto
@Composable
fun Etiqueta(texto: String, color: Color = MaterialTheme.colorScheme.primary) {
    Card(
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.15f))
    ) {
        Text(
            text = texto,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            style = MaterialTheme.typography.labelMedium,
            color = color,
            maxLines = 1
        )
    }
}

// campo de contraseña muestra puntos en vez del texto
@Composable
fun CampoClave(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    error: String? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        isError = error != null,
        supportingText = if (error != null) {
            { Text(error) }
        } else {
            null
        },
        visualTransformation = PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        shape = RoundedCornerShape(15.dp),
        modifier = Modifier.fillMaxWidth()
    )
}