package com.example.ciudadalerta.ui.viewmodel

data class AuthUiState(
    val cargando: Boolean = false,
    val error: String? = null,   // error de autenticacion para mostrar
    val mensaje: String? = null  // confirmacion recuperar contraseña
)