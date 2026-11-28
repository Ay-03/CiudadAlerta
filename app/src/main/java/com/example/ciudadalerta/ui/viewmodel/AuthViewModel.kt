package com.example.ciudadalerta.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.ciudadalerta.datos.AuthRepository

class AuthViewModel : ViewModel() {
    var uiState by mutableStateOf(AuthUiState())
        private set

    // se pide al repositorio y se actualiza el estado
    fun onLogin(email: String, clave: String, onExito: () -> Unit) {
        uiState = uiState.copy(cargando = true, error = null, mensaje = null)
        AuthRepository.iniciarSesion(
            email, clave,
            onExito = {
                uiState = uiState.copy(cargando = false)
                onExito()
            },
            onError = { texto ->
                uiState = uiState.copy(cargando = false, error = texto)
            }
        )
    }

    fun onRegistrar(nombre: String, email: String, clave: String, onExito: () -> Unit) {
        uiState = uiState.copy(cargando = true, error = null, mensaje = null)
        AuthRepository.registrar(
            nombre, email, clave,
            onExito = {
                uiState = uiState.copy(cargando = false)
                onExito()
            },
            onError = { texto ->
                uiState = uiState.copy(cargando = false, error = texto)
            }
        )
    }

    fun onRecuperar(email: String) {
        uiState = uiState.copy(cargando = true, error = null, mensaje = null)
        AuthRepository.recuperarClave(
            email,
            onExito = {
                uiState = uiState.copy(
                    cargando = false,
                    mensaje = "Si el correo existe, recibiras un enlace para cambiar la contraseña"
                )
            },
            onError = { texto ->
                uiState = uiState.copy(cargando = false, error = texto)
            }
        )
    }

    fun onCerrarSesion() {
        AuthRepository.cerrarSesion()
    }

    // al cambiar de pantalla de acceso se borran errores y mensajes viejos
    fun onLimpiar() {
        uiState = uiState.copy(error = null, mensaje = null)
    }
}