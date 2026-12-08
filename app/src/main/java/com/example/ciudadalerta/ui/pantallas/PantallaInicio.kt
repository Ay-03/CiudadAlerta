package com.example.ciudadalerta.ui.pantallas

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ciudadalerta.R
import com.example.ciudadalerta.ui.theme.CiudadAlertaTheme
import com.example.ciudadalerta.ui.theme.EstadoPendiente
import com.example.ciudadalerta.ui.theme.EstadoResuelta

@Composable
fun PantallaInicio(
    activas: Int,
    resueltas: Int,
    onIrAIncidencias: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Logo de CiudadAlerta",
            modifier = Modifier
                .width(240.dp)
                .height(90.dp)
        )

        Text("Bienvenido", style = MaterialTheme.typography.headlineMedium)

        Text(
            text = "Consulta las incidencias de tu ciudad o informa de un nuevo problema.",
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = "Se intentara desarrollar mejor esta pantalla en la proxima entreaga",
            style = MaterialTheme.typography.bodyLarge
        )

        Button(
            onClick = onIrAIncidencias,
            shape = RoundedCornerShape(15.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Ver mis incidencias")
        }
    }
}



@Preview(showBackground = true)
@Composable
fun PantallaInicioPreview() {
    CiudadAlertaTheme {
        PantallaInicio(activas = 4, resueltas = 2, onIrAIncidencias = {})
    }
}