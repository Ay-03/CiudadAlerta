package com.example.ciudadalerta.ui.pantallas

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ciudadalerta.datos.AuthRepository
import com.example.ciudadalerta.modelos.Estado
import com.example.ciudadalerta.ui.componentes.BarraInferior
import com.example.ciudadalerta.ui.componentes.BarraSuperior
import com.example.ciudadalerta.ui.componentes.ContenidoMenuLateral
import com.example.ciudadalerta.ui.viewmodel.AuthViewModel
import com.example.ciudadalerta.ui.viewmodel.IncidenciasViewModel
import kotlinx.coroutines.launch

@Composable
fun AppNavegacion(
    authViewModel: AuthViewModel = viewModel(),
    incidenciasViewModel: IncidenciasViewModel = viewModel()
) {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val authState = authViewModel.uiState

    // se decide una sola vez al arrancar con sesion -> principal, sin sesion -> login
    val destinoInicial = remember {
        if (AuthRepository.haySesion()) Rutas.PRINCIPAL else Rutas.AUTH
    }

    val entrada by navController.currentBackStackEntryAsState()
    val destino = entrada?.destination

    val enAreaPrincipal = destino?.hierarchy?.any { it.route == Rutas.PRINCIPAL } == true

    val esNivelSuperior = destino.esNivelSuperior()
    val esDetalle = destino?.route == Rutas.DETALLE

    val titulo = when (destino?.route) {
        Rutas.INICIO -> "Inicio"
        Rutas.INCIDENCIAS -> "Mis incidencias"
        Rutas.DETALLE -> "Detalle de incidencia"
        else -> "CiudadAlerta"
    }

    // entrar va a la principal y quita todo el acceso de la pila
    val irAPrincipal: () -> Unit = {
        navController.navigate(Rutas.PRINCIPAL) {
            popUpTo(Rutas.AUTH) { inclusive = true }
        }
    }

    val cerrarSesion: () -> Unit = {
        scope.launch {
            drawerState.close()
            authViewModel.onCerrarSesion()

            navController.navigate(Rutas.AUTH) {
                popUpTo(Rutas.PRINCIPAL) {
                    inclusive = true
                }
            }
        }
    }


    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = enAreaPrincipal && esNivelSuperior,
        drawerContent = {
            ContenidoMenuLateral(
                destino = destino,
                onSeccionClick = { seccion ->
                    scope.launch {
                        drawerState.close()
                        navController.irASeccion(seccion.ruta)
                    }
                },
                onCerrarSesion = cerrarSesion
            )
        }
    ) {
        Scaffold(
            topBar = {
                if (enAreaPrincipal) {
                    BarraSuperior(
                        titulo = titulo,
                        esNivelSuperior = esNivelSuperior,
                        esTransparente = esDetalle,
                        onAbrirMenu = {
                            scope.launch { drawerState.open() }
                        },
                        onVolver = {
                            navController.popBackStack()
                        },
                        onInicio = {
                            navController.irASeccion(Rutas.INICIO)
                        },
                        onIncidencias = {
                            navController.irASeccion(Rutas.INCIDENCIAS)
                        },
                        onCerrarSesion = cerrarSesion
                    )
                }
            },
            bottomBar = {
                if (esNivelSuperior) {
                    BarraInferior(
                        destino = destino,
                        onSeccionClick = { seccion ->
                            navController.irASeccion(seccion.ruta)
                        }
                    )
                }
            },
            floatingActionButton = {
                if (destino?.route == Rutas.INCIDENCIAS) {
                    FloatingActionButton(
                        onClick = { incidenciasViewModel.onAddClicked() },
                        containerColor = MaterialTheme.colorScheme.secondary,
                        contentColor = MaterialTheme.colorScheme.onSecondary
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Añadir incidencia")
                    }
                }
            },
            snackbarHost = {
                SnackbarHost(snackbarHostState)
            }
        ) { innerPadding ->

            val topPadding = if (esDetalle) 0.dp else innerPadding.calculateTopPadding()

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        start = innerPadding.calculateStartPadding(LayoutDirection.Ltr),
                        top = topPadding,
                        end = innerPadding.calculateEndPadding(LayoutDirection.Ltr),
                        bottom = innerPadding.calculateBottomPadding()
                    )
            ) {
                NavHost(
                    navController = navController,
                    startDestination = destinoInicial
                ) {

                    //  grupo de acceso
                    navigation(route = Rutas.AUTH, startDestination = Rutas.LOGIN) {
                        composable(Rutas.LOGIN) {
                            PantallaLogin(
                                cargando = authState.cargando,
                                errorAuth = authState.error,
                                onEntrar = { email, clave ->
                                    authViewModel.onLogin(
                                        email,
                                        clave,
                                        irAPrincipal
                                    )
                                },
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
                    navigation(
                        route = Rutas.PRINCIPAL,
                        startDestination = Rutas.INICIO
                    ) {
                        composable(Rutas.INICIO) {
                            PantallaInicio(
                                activas = incidenciasViewModel.uiState.listaIncidencias
                                    .count { it.estado != Estado.RESUELTA },
                                resueltas = incidenciasViewModel.uiState.listaIncidencias
                                    .count { it.estado == Estado.RESUELTA },
                                onIrAIncidencias = { navController.irASeccion(Rutas.INCIDENCIAS) }
                            )
                        }

                        composable(Rutas.INCIDENCIAS) {
                            PantallaLista(
                                incidencias = incidenciasViewModel.uiState.listaIncidencias,
                                onIncidenciaClick = { incidencia ->
                                    navController.navigate(
                                        Rutas.detalle(incidencia.id)
                                    )
                                },
                                onEditClick = {
                                    incidenciasViewModel.onEditClicked(it)
                                },
                                onDeleteClick = {
                                    incidenciasViewModel.onDeleteClicked(it)
                                },
                                onAddClick = {
                                    incidenciasViewModel.onAddClicked()
                                }
                            )
                        }

                        composable(
                            route = Rutas.DETALLE,
                            arguments = listOf(
                                navArgument("incidenciaId") {
                                    type = NavType.IntType
                                }
                            )
                        ) { entradaDetalle ->
                            val id = entradaDetalle.arguments?.getInt("incidenciaId")
                            val incidencia = incidenciasViewModel.uiState.listaIncidencias
                                .find { it.id == id }

                            if (incidencia != null) {
                                PantallaDetalle(
                                    incidencia = incidencia,
                                    snackbarHostState = snackbarHostState,
                                    onVolver = {
                                        navController.popBackStack()
                                    },
                                    onEditar = {
                                        incidenciasViewModel.onEditClicked(incidencia)
                                    },
                                    onBorrar = {
                                        incidenciasViewModel.onDeleteClicked(incidencia)
                                    }
                                )
                            }
                        }
                    }
                }
                AppPantallas(
                    viewModel = incidenciasViewModel,
                    snackbarHostState = snackbarHostState,
                    onBorradoConfirmado = {
                        if (destino?.route == Rutas.DETALLE) {
                            navController.popBackStack()
                        }
                    }
                )
            }
        }
        BackHandler(enabled = drawerState.isOpen) {
            scope.launch {
                drawerState.close()
            }
        }
    }
}