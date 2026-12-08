package com.example.ciudadalerta.ui.pantallas

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.example.ciudadalerta.ui.viewmodel.IncidenciasViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ciudadalerta.ui.componentes.AddEditIncidenciaDialog
import com.example.ciudadalerta.ui.componentes.ConfirmDeleteDialog

@Composable
fun AppPantallas(
    viewModel: IncidenciasViewModel = viewModel(),
    snackbarHostState: SnackbarHostState,
    onBorradoConfirmado: () -> Unit
) {
    val uiState = viewModel.uiState

    // mensajes del Snackbar
    LaunchedEffect(uiState.mensaje) {
        uiState.mensaje?.let { mensaje ->
            snackbarHostState.showSnackbar(mensaje)
            viewModel.onUserMessageShown()
        }
    }

    // dialogos: se dibujan encima de la pantalla visible
    uiState.incidenciaABorrar?.let { incidencia ->
        ConfirmDeleteDialog(
            incidencia = incidencia,
            onCancelar = { viewModel.onDismissDeleteDialog() },
            onConfirmar = {
                viewModel.onConfirmDelete()
                onBorradoConfirmado()
            }
        )
    }

    if (uiState.isAddDialogOpen) {
        AddEditIncidenciaDialog(
            onCancelar = { viewModel.onDismissAddDialog() },
            onConfirmar = { titulo, categoria, descripcion, direccion ->
                viewModel.onInsertIncidencia(titulo, categoria, descripcion, direccion)
            }
        )
    }

    uiState.incidenciaAEditar?.let { incidencia ->
        AddEditIncidenciaDialog(
            incidenciaToEdit = incidencia,
            onCancelar = { viewModel.onDismissEditDialog() },
            onConfirmar = { titulo, categoria, descripcion, direccion ->
                viewModel.onUpdateIncidencia(incidencia.id, titulo, categoria, descripcion, direccion)
            }
        )
    }
}