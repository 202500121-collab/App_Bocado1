package com.example.app_bocado1.navegacion

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.app_bocado1.ui.pantallas.auth.AuthViewModel
import com.example.app_bocado1.ui.pantallas.auth.PantallaLogin
import com.example.app_bocado1.ui.pantallas.auth.PantallaRegistro
import com.example.app_bocado1.ui.pantallas.detalle.PantallaDetalle
import com.example.app_bocado1.ui.pantallas.guardados.PantallaGuardados
import com.example.app_bocado1.ui.pantallas.inicio.PantallaInicio
import com.example.app_bocado1.ui.pantallas.opinar.PantallaOpinar
import com.example.app_bocado1.ui.pantallas.perfil.PantallaEditarPerfil
import com.example.app_bocado1.ui.pantallas.perfil.PantallaPerfil
import com.example.app_bocado1.ui.theme.BocadoCrema

@Composable
fun NavegacionApp(authViewModel: AuthViewModel = viewModel()) {
    val navController = rememberNavController()
    val entradaActual by navController.currentBackStackEntryAsState()
    val rutaActual = entradaActual?.destination?.route
    val rutaBase = rutaActual?.substringBefore("?")
    val sesion by authViewModel.sesion.collectAsState()
    val destinoInicial = remember {
        if (authViewModel.sesion.value != null) Rutas.INICIO else Rutas.LOGIN
    }

    LaunchedEffect(sesion?.uid) {
        val ruta = navController.currentDestination?.route ?: return@LaunchedEffect
        val enPantallaDeAcceso = ruta == Rutas.LOGIN || ruta == Rutas.REGISTRO
        if (sesion != null && enPantallaDeAcceso) {
            navController.navigate(Rutas.INICIO) {
                popUpTo(navController.graph.id) { inclusive = true }
            }
        } else if (sesion == null && !enPantallaDeAcceso) {
            navController.navigate(Rutas.LOGIN) {
                popUpTo(navController.graph.id) { inclusive = true }
            }
        }
    }

    Scaffold(
        containerColor = BocadoCrema,
        bottomBar = {
            if (rutaBase in Rutas.conMenuInferior) {
                MenuInferior(
                    rutaActual = rutaBase,
                    onSeleccion = { ruta -> navController.irAPestana(ruta) }
                )
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = destinoInicial,
            modifier = Modifier
                .padding(padding)
                .consumeWindowInsets(padding)
        ) {
            composable(Rutas.LOGIN) {
                PantallaLogin(
                    estado = authViewModel.estado,
                    onIniciarSesion = { correo, password ->
                        authViewModel.iniciarSesion(correo, password)
                    },
                    irARegistro = { navController.navigate(Rutas.REGISTRO) },
                    onLimpiarError = { authViewModel.limpiarError() }
                )
            }

            composable(Rutas.REGISTRO) {
                PantallaRegistro(
                    estado = authViewModel.estado,
                    onRegistrar = { usuario, correo, password ->
                        authViewModel.registrar(usuario, correo, password)
                    },
                    volverLogin = { navController.popBackStack() },
                    onLimpiarError = { authViewModel.limpiarError() }
                )
            }

            composable(Rutas.INICIO) {
                PantallaInicio(
                    usuario = sesion?.nombreUsuario.orEmpty(),
                    onAbrirDetalle = { id -> navController.navigate(Rutas.detalle(id)) }
                )
            }

            composable(Rutas.GUARDADOS) {
                PantallaGuardados(
                    uid = sesion?.uid.orEmpty(),
                    onAbrirDetalle = { id -> navController.navigate(Rutas.detalle(id)) }
                )
            }

            composable(
                route = Rutas.OPINAR_CON_ARGUMENTO,
                arguments = listOf(
                    navArgument(Rutas.ARGUMENTO_RESTAURANTE) {
                        type = NavType.StringType
                        nullable = true
                        defaultValue = null
                    }
                )
            ) { entrada ->
                PantallaOpinar(
                    sesion = sesion,
                    restauranteIdInicial = entrada.arguments?.getString(Rutas.ARGUMENTO_RESTAURANTE),
                    onTerminar = { navController.popBackStack() }
                )
            }

            composable(Rutas.PERFIL) {
                PantallaPerfil(
                    sesion = sesion,
                    onEditar = { navController.navigate(Rutas.EDITAR_PERFIL) },
                    onAbrirRestaurante = { id -> navController.navigate(Rutas.detalle(id)) },
                    onCerrarSesion = { authViewModel.cerrarSesion() }
                )
            }

            composable(Rutas.EDITAR_PERFIL) {
                PantallaEditarPerfil(
                    sesion = sesion,
                    onVolver = { navController.popBackStack() }
                )
            }

            composable(
                route = Rutas.DETALLE,
                arguments = listOf(
                    navArgument(Rutas.ARGUMENTO_RESTAURANTE) { type = NavType.StringType }
                )
            ) { entrada ->
                PantallaDetalle(
                    restauranteId = entrada.arguments
                        ?.getString(Rutas.ARGUMENTO_RESTAURANTE)
                        .orEmpty(),
                    onVolver = { navController.popBackStack() },
                    uidActual = sesion?.uid.orEmpty(),
                    onOpinar = { id -> navController.navigate(Rutas.opinar(id)) }
                )
            }
        }
    }
}

private fun NavController.irAPestana(ruta: String) {
    navigate(ruta) {
        popUpTo(Rutas.INICIO) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
