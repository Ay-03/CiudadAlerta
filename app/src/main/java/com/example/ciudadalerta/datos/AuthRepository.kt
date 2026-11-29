package com.example.ciudadalerta.datos

import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.UserProfileChangeRequest

object AuthRepository {
    // instancia de Firebase Authentication
    private val auth = FirebaseAuth.getInstance()

    // true si hay una sesion guardada en el movil
    fun haySesion(): Boolean = auth.currentUser != null

    fun iniciarSesion(
        email: String,
        clave: String,
        onExito: () -> Unit,
        onError: (String) -> Unit
    ) {
        auth.signInWithEmailAndPassword(email, clave)
            .addOnCompleteListener { tarea ->
                if (tarea.isSuccessful) onExito() else onError(mensajeError(tarea.exception))
            }
    }

    fun registrar(
        nombre: String,
        email: String,
        clave: String,
        onExito: () -> Unit,
        onError: (String) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, clave)
            .addOnCompleteListener { tarea ->
                if (tarea.isSuccessful) {
                    // guardamos el nombre en el perfil de la cuenta se usara en el menu lateral
                    val usuario = auth.currentUser
                    if (usuario == null) {
                        onExito()
                    } else {
                        val cambios = UserProfileChangeRequest.Builder()
                            .setDisplayName(nombre)
                            .build()
                        usuario.updateProfile(cambios)
                            .addOnCompleteListener { onExito() }
                    }
                } else {
                    onError(mensajeError(tarea.exception))
                }
            }
    }

    fun recuperarClave(
        email: String,
        onExito: () -> Unit,
        onError: (String) -> Unit
    ) {
        auth.sendPasswordResetEmail(email)
            .addOnCompleteListener { tarea ->
                if (tarea.isSuccessful) onExito() else onError(mensajeError(tarea.exception))
            }
    }

    fun cerrarSesion() {
        auth.signOut()
    }

    // convierte los errores de Firebase en mensajes claros
    // WeakPassword es un tipo de InvalidCredentials, va primero
    private fun mensajeError(e: Exception?): String = when (e) {
        // solo saltaria si se ponen reglas mas estrictas en Authentication
        is FirebaseAuthWeakPasswordException -> "La contraseña es demasiado debil"
        // sale en el login con correo o  contraseña incorrecta
        is FirebaseAuthInvalidCredentialsException -> "Correo o contraseña incorrectos"
        is FirebaseAuthInvalidUserException -> "No existe ninguna cuenta con ese correo"
        // sale en el registro con un correo ya usado
        is FirebaseAuthUserCollisionException -> "Ya existe una cuenta con ese correo"
        // sale sin internet
        is FirebaseNetworkException -> "Sin conexion. Revisa tu internet"
        else -> "No se ha podido completar la operacion"
    }
}