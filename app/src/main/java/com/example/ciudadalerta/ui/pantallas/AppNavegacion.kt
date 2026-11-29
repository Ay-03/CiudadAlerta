package com.example.ciudadalerta.ui.pantallas

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.example.ciudadalerta.datos.AuthRepository
import com.example.ciudadalerta.ui.viewmodel.AuthViewModel

@Composable
fun AppNavegacion(authViewModel: AuthViewModel = viewModel()) {
    val navController = rememberNavController()
    val authState = authViewModel.uiState

    // se decide una sola vez al arrancar con sesion -> principal, sin sesion -> login
    val destinoInicial = remember {
        if (AuthRepository.haySesion()) Rutas.PRINCIPAL else Rutas.AUTH
    }

    // entrar va a la principal y quita todo el acceso de la pila
    val irAPrincipal: () -> Unit = {
        navController.navigate(Rutas.PRINCIPAL) {
            popUpTo(Rutas.AUTH) { inclusive = true }
        }
    }

    NavHost(navController = navController, startDestination = destinoInicial) {

        //  grupo de acceso
        navigation(route = Rutas.AUTH, startDestination = Rutas.LOGIN) {
            composable(Rutas.LOGIN) {
                PantallaLogin(
                    cargando = authState.cargando,
                    errorAuth = authState.error,
                    onEntrar = { email, clave -> authViewModel.onLogin(email, clave, irAPrincipal) },
                    onIrARegistro = {
                        authViewModel.onLimpiar()
                        navController.navigate(Rutas.REGISTRO)
                    },
                    onIrARecuperar = {
                        authViewModel.onLimpiar()
                        navController.navigate(Rutas.RECUPERAR_CLAVE)
                    }
                )
            }
            composable(Rutas.REGISTRO) {
                PantallaRegistro(
                    cargando = authState.cargando,
                    errorAuth = authState.error,
                    onRegistrar = { nombre, email, clave ->
                        authViewModel.onRegistrar(nombre, email, clave, irAPrincipal)
                    },
                    onVolver = {
                        authViewModel.onLimpiar()
                        navController.popBackStack()
                    }
                )
            }
            composable(Rutas.RECUPERAR_CLAVE) {
                PantallaRecuperarClave(
                    cargando = authState.cargando,
                    errorAuth = authState.error,
                    mensaje = authState.mensaje,
                    onEnviar = { email -> authViewModel.onRecuperar(email) },
                    onVolver = {
                        authViewModel.onLimpiar()
                        navController.popBackStack()
                    }
                )
            }
        }

        // grupo principal
        navigation(route = Rutas.PRINCIPAL, startDestination = Rutas.INCIDENCIAS) {
            composable(Rutas.INCIDENCIAS) {
                AppPantallas(
                    onCerrarSesion = {
                        // cerrar sesion vuelve al acceso y quita todo lo principal de la pila
                        authViewModel.onCerrarSesion()
                        navController.navigate(Rutas.AUTH) {
                            popUpTo(Rutas.PRINCIPAL) { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}