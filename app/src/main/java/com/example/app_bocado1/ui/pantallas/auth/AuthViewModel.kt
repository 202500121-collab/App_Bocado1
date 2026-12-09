package com.example.app_bocado1.ui.pantallas.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app_bocado1.datos.auth.AuthRepositorio
import com.example.app_bocado1.datos.auth.mensajeAuth
import com.example.app_bocado1.datos.usuarios.UsuariosRepositorio
import com.example.app_bocado1.modelo.UsuarioSesion
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChangedBy
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.launch

data class AuthEstado(
    val cargando: Boolean = false,
    val error: String = ""
)

class AuthViewModel : ViewModel() {

    private val repositorio = AuthRepositorio()
    private val usuariosRepositorio = UsuariosRepositorio()

    private val _sesion = MutableStateFlow(repositorio.sesionActual())

    val sesion: StateFlow<UsuarioSesion?> = _sesion.asStateFlow()

    var estado by mutableStateOf(AuthEstado())
        private set

    private var registrando = false

    init {
        viewModelScope.launch {
            repositorio.observarSesion().collect { usuario ->
                if (!registrando) _sesion.value = usuario
            }
        }

        viewModelScope.launch {
            _sesion.filterNotNull().distinctUntilChangedBy { it.uid }.collect { usuario ->
                try {
                    usuariosRepositorio.asegurarPerfil(usuario)
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {

                }
            }
        }
    }

    fun iniciarSesion(correo: String, password: String) {
        if (estado.cargando) return
        viewModelScope.launch {
            estado = AuthEstado(cargando = true)
            try {
                repositorio.iniciarSesion(correo.trim(), password)
                estado = AuthEstado()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                estado = AuthEstado(error = e.mensajeAuth(enRegistro = false))
            }
        }
    }

    fun registrar(nombreUsuario: String, correo: String, password: String) {
        if (estado.cargando) return
        viewModelScope.launch {
            estado = AuthEstado(cargando = true)
            registrando = true
            try {
                repositorio.registrar(nombreUsuario.trim(), correo.trim(), password)
                estado = AuthEstado()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                estado = AuthEstado(error = e.mensajeAuth(enRegistro = true))
            } finally {
                registrando = false
                _sesion.value = repositorio.sesionActual()
            }
        }
    }

    fun cerrarSesion() {
        repositorio.cerrarSesion()
    }

    fun limpiarError() {
        if (estado.error.isNotEmpty()) estado = estado.copy(error = "")
    }
}
