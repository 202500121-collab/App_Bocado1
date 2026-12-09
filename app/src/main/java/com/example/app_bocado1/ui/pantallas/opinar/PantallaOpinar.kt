package com.example.app_bocado1.ui.pantallas.opinar

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.app_bocado1.datos.opiniones.OpinionesRepositorio
import com.example.app_bocado1.modelo.Restaurante
import com.example.app_bocado1.modelo.UsuarioSesion
import com.example.app_bocado1.ui.componentes.AreaTextoBocado
import com.example.app_bocado1.ui.componentes.BotonPrincipalBocado
import com.example.app_bocado1.ui.componentes.CampoBocado
import com.example.app_bocado1.ui.componentes.SelectorEstrellas
import com.example.app_bocado1.ui.componentes.TarjetaBocado
import com.example.app_bocado1.ui.componentes.TextoSecundarioBocado
import com.example.app_bocado1.ui.theme.BocadoBlanco
import com.example.app_bocado1.ui.theme.BocadoBorde
import com.example.app_bocado1.ui.theme.BocadoCoral
import com.example.app_bocado1.ui.theme.BocadoCrema
import com.example.app_bocado1.ui.theme.BocadoError
import com.example.app_bocado1.ui.theme.BocadoFuente
import com.example.app_bocado1.ui.theme.BocadoGris
import com.example.app_bocado1.ui.theme.BocadoVerde

@Composable
fun PantallaOpinar(
    sesion: UsuarioSesion?,
    restauranteIdInicial: String?,
    onTerminar: () -> Unit,
    viewModel: OpinarViewModel = viewModel()
) {
    val uid = sesion?.uid.orEmpty()
    var confirmarEliminar by remember { mutableStateOf(false) }
    val vieneDelDetalle = restauranteIdInicial != null
    val seleccionado = viewModel.seleccionado

    LaunchedEffect(Unit) { viewModel.cargarCatalogo() }

    // Si se llegó desde el detalle de un restaurante, ese restaurante queda elegido.
    LaunchedEffect(restauranteIdInicial, viewModel.restaurantes, uid) {
        if (restauranteIdInicial != null &&
            uid.isNotEmpty() &&
            viewModel.seleccionado?.id != restauranteIdInicial
        ) {
            viewModel.restaurantes
                .firstOrNull { it.id == restauranteIdInicial }
                ?.let { viewModel.seleccionar(it, uid) }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BocadoCrema)
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(horizontal = 24.dp, vertical = 24.dp)
    ) {
        Text(
            text = "Comparte tu opinión",
            fontFamily = BocadoFuente,
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            lineHeight = 34.sp,
            color = BocadoVerde
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Elige un restaurante, califícalo y, si quieres, escribe un comentario.",
            fontFamily = BocadoFuente,
            fontSize = 14.sp,
            color = BocadoGris
        )
        Spacer(modifier = Modifier.height(20.dp))

        // ---------- Selector de restaurante ----------
        val forma = RoundedCornerShape(16.dp)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(forma)
                .background(BocadoBlanco)
                .border(BorderStroke(1.dp, BocadoBorde), forma)
                .clickable { viewModel.alternarLista() }
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = seleccionado?.nombre ?: "Elige un restaurante",
                    fontFamily = BocadoFuente,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = if (seleccionado != null) BocadoVerde else BocadoGris
                )
                if (seleccionado != null && seleccionado.categoria.isNotBlank()) {
                    Text(
                        text = seleccionado.categoria,
                        fontFamily = BocadoFuente,
                        fontSize = 13.sp,
                        color = BocadoGris
                    )
                }
            }
            Icon(
                imageVector = if (viewModel.listaAbierta) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                contentDescription = null,
                tint = BocadoGris
            )
        }

        if (viewModel.cargandoCatalogo) {
            Spacer(modifier = Modifier.height(16.dp))
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = BocadoVerde)
            }
        }

        if (viewModel.errorCatalogo.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            TarjetaBocado {
                TextoSecundarioBocado(viewModel.errorCatalogo)
                Spacer(modifier = Modifier.height(12.dp))
                BotonPrincipalBocado(
                    texto = "Reintentar",
                    onClick = { viewModel.cargarCatalogo(forzar = true) }
                )
            }
        }

        if (viewModel.listaAbierta) {
            Spacer(modifier = Modifier.height(8.dp))
            CampoBocado(
                valor = viewModel.busqueda,
                onValorChange = viewModel::cambiarBusqueda,
                placeholder = "Buscar por nombre",
                iconoInicial = Icons.Outlined.Search
            )
            Spacer(modifier = Modifier.height(8.dp))
            val lista = viewModel.restaurantesFiltrados
            if (lista.isEmpty()) {
                TextoSecundarioBocado("No encontramos restaurantes con ese nombre.")
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    lista.forEach { restaurante ->
                        FilaRestaurante(
                            restaurante = restaurante,
                            onClick = { viewModel.seleccionar(restaurante, uid) }
                        )
                    }
                }
            }
        }

        // ---------- Formulario ----------
        if (seleccionado != null) {
            Spacer(modifier = Modifier.height(24.dp))

            if (viewModel.cargandoOpinion) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = BocadoVerde)
                }
            } else {
                if (viewModel.opinionExistente != null) {
                    TarjetaBocado {
                        TextoSecundarioBocado(
                            "Ya opinaste sobre este restaurante. Puedes cambiar tu calificación o tu comentario."
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }

                Etiqueta("¿Qué tal estuvo?")
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    SelectorEstrellas(
                        valor = viewModel.estrellas,
                        onCambio = viewModel::cambiarEstrellas
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = textoEstrellas(viewModel.estrellas),
                        fontFamily = BocadoFuente,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = BocadoCoral
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))
                Etiqueta("¿Qué lo hace especial? (opcional)")
                Spacer(modifier = Modifier.height(8.dp))
                AreaTextoBocado(
                    valor = viewModel.comentario,
                    onValorChange = viewModel::cambiarComentario,
                    placeholder = "Cuéntanos qué te gustó...",
                    maximo = OpinionesRepositorio.LIMITE_COMENTARIO
                )

                Spacer(modifier = Modifier.height(16.dp))
                BotonPrincipalBocado(
                    texto = when {
                        viewModel.guardando -> "Guardando..."
                        viewModel.opinionExistente != null -> "Guardar cambios"
                        else -> "Publicar opinión"
                    },
                    enabled = viewModel.estrellas > 0 && !viewModel.guardando && !viewModel.eliminando,
                    onClick = {
                        if (sesion != null) {
                            viewModel.guardar(sesion) { if (vieneDelDetalle) onTerminar() }
                        }
                    }
                )

                if (viewModel.opinionExistente != null) {
                    TextButton(
                        onClick = { confirmarEliminar = true },
                        enabled = !viewModel.guardando && !viewModel.eliminando,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    ) {
                        Text(
                            text = if (viewModel.eliminando) "Eliminando..." else "Eliminar mi opinión",
                            fontFamily = BocadoFuente,
                            fontWeight = FontWeight.SemiBold,
                            color = BocadoError
                        )
                    }
                }

                if (viewModel.mensaje.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = viewModel.mensaje,
                        fontFamily = BocadoFuente,
                        fontSize = 14.sp,
                        color = if (viewModel.mensajeEsError) BocadoError else BocadoVerde
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Tu opinión será pública para los usuarios de Bocado.",
                    fontFamily = BocadoFuente,
                    fontSize = 12.sp,
                    color = BocadoGris
                )
            }
        }
    }

    if (confirmarEliminar) {
        AlertDialog(
            onDismissRequest = { confirmarEliminar = false },
            containerColor = BocadoBlanco,
            title = {
                Text(
                    text = "¿Eliminar tu opinión?",
                    fontFamily = BocadoFuente,
                    fontWeight = FontWeight.Bold,
                    color = BocadoVerde
                )
            },
            text = {
                Text(
                    text = "Se borrarán tu calificación y tu comentario de este restaurante.",
                    fontFamily = BocadoFuente,
                    color = BocadoGris
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        confirmarEliminar = false
                        if (sesion != null) {
                            viewModel.eliminar(sesion) { if (vieneDelDetalle) onTerminar() }
                        }
                    }
                ) {
                    Text("Eliminar", fontFamily = BocadoFuente, color = BocadoError)
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmarEliminar = false }) {
                    Text("Cancelar", fontFamily = BocadoFuente, color = BocadoVerde)
                }
            }
        )
    }
}

@Composable
private fun Etiqueta(texto: String) {
    Text(
        text = texto,
        fontFamily = BocadoFuente,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        color = BocadoVerde
    )
}

@Composable
private fun FilaRestaurante(restaurante: Restaurante, onClick: () -> Unit) {
    val forma = RoundedCornerShape(14.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(forma)
            .background(BocadoBlanco)
            .border(BorderStroke(1.dp, BocadoBorde), forma)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = restaurante.nombre,
            fontFamily = BocadoFuente,
            fontWeight = FontWeight.SemiBold,
            fontSize = 15.sp,
            color = BocadoVerde
        )
        if (restaurante.categoria.isNotBlank()) {
            Text(
                text = restaurante.categoria,
                fontFamily = BocadoFuente,
                fontSize = 13.sp,
                color = BocadoGris
            )
        }
    }
}

private fun textoEstrellas(cantidad: Int): String = when (cantidad) {
    1 -> "Malo"
    2 -> "Regular"
    3 -> "Bien"
    4 -> "Muy bueno"
    5 -> "¡Me encantó!"
    else -> ""
}
