package com.example.app_bocado1.ui.pantallas.opinar

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app_bocado1.datos.Colecciones
import com.example.app_bocado1.datos.mensajeFirestore
import com.example.app_bocado1.datos.opiniones.OpinionesRepositorio
import com.example.app_bocado1.datos.restaurantes.RestaurantesRepositorio
import com.example.app_bocado1.datos.usuarios.UsuariosRepositorio
import com.example.app_bocado1.modelo.Opinion
import com.example.app_bocado1.modelo.Restaurante
import com.example.app_bocado1.modelo.UsuarioSesion
import com.example.app_bocado1.util.sinAcentos
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

class OpinarViewModel : ViewModel() {

    private val restaurantesRepositorio = RestaurantesRepositorio()
    private val opinionesRepositorio = OpinionesRepositorio()
    private val usuariosRepositorio = UsuariosRepositorio()

    // Catálogo para elegir restaurante
    var restaurantes by mutableStateOf<List<Restaurante>>(emptyList())
        private set
    var cargandoCatalogo by mutableStateOf(false)
        private set
    var errorCatalogo by mutableStateOf("")
        private set
    var listaAbierta by mutableStateOf(false)
        private set
    var busqueda by mutableStateOf("")
        private set

    // Formulario
    var seleccionado by mutableStateOf<Restaurante?>(null)
        private set
    var estrellas by mutableIntStateOf(0)
        private set
    var comentario by mutableStateOf("")
        private set
    var opinionExistente by mutableStateOf<Opinion?>(null)
        private set
    var cargandoOpinion by mutableStateOf(false)
        private set
    var guardando by mutableStateOf(false)
        private set
    var eliminando by mutableStateOf(false)
        private set
    var mensaje by mutableStateOf("")
        private set
    var mensajeEsError by mutableStateOf(false)
        private set

    val restaurantesFiltrados: List<Restaurante>
        get() {
            val texto = busqueda.trim().sinAcentos()
            return restaurantes.filter { texto.isEmpty() || it.nombre.sinAcentos().contains(texto) }
        }

    fun cargarCatalogo(forzar: Boolean = false) {
        if (cargandoCatalogo || (!forzar && restaurantes.isNotEmpty())) return
        viewModelScope.launch {
            cargandoCatalogo = true
            errorCatalogo = ""
            try {
                restaurantes = restaurantesRepositorio.obtenerTodos()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errorCatalogo = "No se pudo cargar la lista de restaurantes."
            } finally {
                cargandoCatalogo = false
            }
        }
    }

    fun alternarLista() {
        listaAbierta = !listaAbierta
        if (listaAbierta) busqueda = ""
    }

    fun cambiarBusqueda(texto: String) {
        busqueda = texto
    }

    fun cambiarEstrellas(cantidad: Int) {
        estrellas = cantidad
        mensaje = ""
    }

    fun cambiarComentario(texto: String) {
        comentario = texto.take(OpinionesRepositorio.LIMITE_COMENTARIO)
        mensaje = ""
    }

    /** Elige un restaurante y, si el usuario ya lo había calificado, carga su opinión para editarla. */
    fun seleccionar(restaurante: Restaurante, uid: String) {
        seleccionado = restaurante
        listaAbierta = false
        busqueda = ""
        estrellas = 0
        comentario = ""
        opinionExistente = null
        mensaje = ""

        viewModelScope.launch {
            cargandoOpinion = true
            try {
                val existente = opinionesRepositorio.obtener(restaurante.id, uid)
                if (seleccionado?.id == restaurante.id) {
                    opinionExistente = existente
                    if (existente != null) {
                        estrellas = existente.estrellas
                        comentario = existente.comentario
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                if (seleccionado?.id == restaurante.id) {
                    mensaje = e.mensajeFirestore()
                    mensajeEsError = true
                }
            } finally {
                if (seleccionado?.id == restaurante.id) cargandoOpinion = false
            }
        }
    }

    /** Publica la opinión nueva o actualiza la que ya existía. Una sola por usuario y restaurante. */
    fun guardar(sesion: UsuarioSesion, alTerminar: () -> Unit) {
        val restaurante = seleccionado ?: return
        if (guardando || eliminando) return
        if (estrellas !in 1..5) {
            mensaje = "Elige de 1 a 5 estrellas."
            mensajeEsError = true
            return
        }

        viewModelScope.launch {
            guardando = true
            mensaje = ""
            try {
                val autor = nombreUsuarioDe(sesion)
                val texto = comentario.trim()
                withTimeout(TIEMPO_ESPERA_MS) {
                    opinionesRepositorio.guardar(restaurante.id, sesion.uid, autor, estrellas, texto)
                }
                val yaExistia = opinionExistente != null
                opinionExistente = Opinion(
                    id = Colecciones.idOpinion(restaurante.id, sesion.uid),
                    restauranteId = restaurante.id,
                    uid = sesion.uid,
                    autorNombreUsuario = autor,
                    estrellas = estrellas,
                    comentario = texto,
                    creadaEn = 0L,
                    actualizadaEn = 0L
                )
                mensaje = if (yaExistia) "Tu opinión se actualizó." else "¡Gracias! Tu opinión se publicó."
                mensajeEsError = false
                alTerminar()
            } catch (e: TimeoutCancellationException) {
                mensaje = MENSAJE_LENTO
                mensajeEsError = true
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                mensaje = e.mensajeFirestore()
                mensajeEsError = true
            } finally {
                guardando = false
            }
        }
    }

    fun eliminar(sesion: UsuarioSesion, alTerminar: () -> Unit) {
        val restaurante = seleccionado ?: return
        if (guardando || eliminando) return

        viewModelScope.launch {
            eliminando = true
            mensaje = ""
            try {
                withTimeout(TIEMPO_ESPERA_MS) {
                    opinionesRepositorio.eliminar(restaurante.id, sesion.uid)
                }
                opinionExistente = null
                estrellas = 0
                comentario = ""
                mensaje = "Tu opinión se eliminó."
                mensajeEsError = false
                alTerminar()
            } catch (e: TimeoutCancellationException) {
                mensaje = MENSAJE_LENTO
                mensajeEsError = true
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                mensaje = e.mensajeFirestore()
                mensajeEsError = true
            } finally {
                eliminando = false
            }
        }
    }

    /**
     * El nombre que se guarda en la opinión debe ser exactamente el del perfil del usuario:
     * las reglas de seguridad lo comprueban.
     */
    private suspend fun nombreUsuarioDe(sesion: UsuarioSesion): String {
        val perfil = usuariosRepositorio.obtenerPerfil(sesion.uid)
            ?: run {
                usuariosRepositorio.asegurarPerfil(sesion)
                usuariosRepositorio.obtenerPerfil(sesion.uid)
            }
        return perfil?.nombreUsuario
            ?: throw IllegalStateException("El perfil del usuario no está disponible")
    }

    private companion object {
        const val TIEMPO_ESPERA_MS = 15_000L
        const val MENSAJE_LENTO = "La conexión está muy lenta. Revisa tu internet e inténtalo de nuevo."
    }
}
