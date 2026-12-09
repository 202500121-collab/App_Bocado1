package com.example.app_bocado1.ui.pantallas.perfil

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app_bocado1.datos.mensajeFirestore
import com.example.app_bocado1.datos.usuarios.UsuariosRepositorio
import com.example.app_bocado1.modelo.UsuarioSesion
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

class EditarPerfilViewModel : ViewModel() {

    private val usuariosRepositorio = UsuariosRepositorio()

    var cargando by mutableStateOf(true)
        private set
    var guardando by mutableStateOf(false)
        private set
    var nombreUsuario by mutableStateOf("")
        private set
    var nombre by mutableStateOf("")
        private set
    var biografia by mutableStateOf("")
        private set
    var mensaje by mutableStateOf("")
        private set

    private var cargado = false

    fun cargar(sesion: UsuarioSesion) {
        if (cargado) return
        cargado = true
        viewModelScope.launch {
            cargando = true
            try {
                val perfil = usuariosRepositorio.obtenerPerfil(sesion.uid)
                    ?: run {
                        usuariosRepositorio.asegurarPerfil(sesion)
                        usuariosRepositorio.obtenerPerfil(sesion.uid)
                    }
                nombreUsuario = perfil?.nombreUsuario ?: sesion.nombreUsuario
                nombre = perfil?.nombre.orEmpty()
                biografia = perfil?.biografia.orEmpty()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                cargado = false
                mensaje = e.mensajeFirestore()
            } finally {
                cargando = false
            }
        }
    }

    fun cambiarNombre(texto: String) {
        nombre = texto.take(UsuariosRepositorio.LIMITE_NOMBRE)
        mensaje = ""
    }

    fun cambiarBiografia(texto: String) {
        biografia = texto.take(UsuariosRepositorio.LIMITE_BIOGRAFIA)
        mensaje = ""
    }

    fun guardar(sesion: UsuarioSesion, alTerminar: () -> Unit) {
        if (guardando || cargando) return
        viewModelScope.launch {
            guardando = true
            mensaje = ""
            try {
                withTimeout(TIEMPO_ESPERA_MS) {
                    usuariosRepositorio.actualizarPerfil(sesion.uid, nombre, biografia)
                }
                alTerminar()
            } catch (e: TimeoutCancellationException) {
                mensaje = "La conexión está muy lenta. Revisa tu internet e inténtalo de nuevo."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                mensaje = e.mensajeFirestore()
            } finally {
                guardando = false
            }
        }
    }

    private companion object {
        const val TIEMPO_ESPERA_MS = 15_000L
    }
}
