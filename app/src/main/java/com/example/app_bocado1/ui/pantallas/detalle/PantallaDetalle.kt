package com.example.app_bocado1.ui.pantallas.detalle

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.app_bocado1.modelo.Opinion
import com.example.app_bocado1.modelo.Restaurante
import com.example.app_bocado1.ui.componentes.BotonPrincipalBocado
import com.example.app_bocado1.ui.componentes.CalificacionBocado
import com.example.app_bocado1.ui.componentes.EstrellasFijas
import com.example.app_bocado1.ui.componentes.EtiquetaDemo
import com.example.app_bocado1.ui.componentes.FotoRestaurante
import com.example.app_bocado1.ui.componentes.TarjetaBocado
import com.example.app_bocado1.ui.componentes.TextoSecundarioBocado
import com.example.app_bocado1.ui.theme.BocadoBlanco
import com.example.app_bocado1.ui.theme.BocadoCoral
import com.example.app_bocado1.ui.theme.BocadoCrema
import com.example.app_bocado1.ui.theme.BocadoFuente
import com.example.app_bocado1.ui.theme.BocadoGris
import com.example.app_bocado1.ui.theme.BocadoVerde
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun PantallaDetalle(
    restauranteId: String,
    onVolver: () -> Unit,
    uidActual: String,
    onOpinar: (String) -> Unit,
    viewModel: DetalleViewModel = viewModel()
) {
    val context = LocalContext.current

    LaunchedEffect(restauranteId) { viewModel.cargar(restauranteId) }
    LaunchedEffect(restauranteId, uidActual) { viewModel.cargarFavorito(uidActual, restauranteId) }

    LaunchedEffect(viewModel.errorFavorito) {
        if (viewModel.errorFavorito.isNotEmpty()) {
            Toast.makeText(context, viewModel.errorFavorito, Toast.LENGTH_LONG).show()
            viewModel.limpiarErrorFavorito()
        }
    }

    val restaurante = viewModel.restaurante
    val miOpinion = viewModel.opiniones.firstOrNull { uidActual.isNotEmpty() && it.uid == uidActual }

    when {
        restaurante != null -> {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(BocadoCrema),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                item {
                    Encabezado(
                        restaurante = restaurante,
                        onVolver = onVolver,
                        esFavorito = viewModel.esFavorito,
                        onFavorito = { viewModel.alternarFavorito(uidActual) }
                    )
                }

                item {
                    ContenidoConMargen {
                        Text(
                            text = restaurante.nombre,
                            fontFamily = BocadoFuente,
                            fontWeight = FontWeight.Bold,
                            fontSize = 28.sp,
                            lineHeight = 34.sp,
                            color = BocadoVerde
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            CalificacionBocado(viewModel.resumen)
                            if (restaurante.categoria.isNotBlank()) {
                                Text(
                                    text = if (viewModel.resumen != null) "  ·  ${restaurante.categoria}" else restaurante.categoria,
                                    fontFamily = BocadoFuente,
                                    fontSize = 14.sp,
                                    color = BocadoGris
                                )
                            }
                        }
                        if (restaurante.descripcion.isNotBlank()) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = restaurante.descripcion,
                                fontFamily = BocadoFuente,
                                fontSize = 15.sp,
                                lineHeight = 22.sp,
                                color = BocadoGris
                            )
                        }
                    }
                }

                item {
                    ContenidoConMargen {
                        Spacer(modifier = Modifier.height(20.dp))
                        TarjetaBocado {
                            if (restaurante.direccion.isNotBlank()) {
                                FilaInfo(Icons.Outlined.LocationOn, restaurante.direccion)
                            }
                            if (restaurante.horario.isNotBlank()) {
                                Spacer(modifier = Modifier.height(12.dp))
                                FilaInfo(Icons.Outlined.Schedule, restaurante.horario)
                            }
                            if (restaurante.telefono.isNotBlank()) {
                                Spacer(modifier = Modifier.height(12.dp))
                                FilaInfo(Icons.Outlined.Phone, restaurante.telefono)
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                            BotonPrincipalBocado(
                                texto = "Cómo llegar",
                                icono = Icons.Outlined.LocationOn,
                                onClick = { abrirEnGoogleMaps(context, restaurante) }
                            )
                        }
                    }
                }

                item {
                    ContenidoConMargen {
                        Spacer(modifier = Modifier.height(16.dp))
                        BotonPrincipalBocado(
                            texto = if (miOpinion != null) "Editar mi opinión" else "Opinar",
                            icono = Icons.Outlined.StarBorder,
                            onClick = { onOpinar(restaurante.id) }
                        )
                    }
                }

                item {
                    ContenidoConMargen {
                        Spacer(modifier = Modifier.height(24.dp))
                        Text(
                            text = if (viewModel.opiniones.isEmpty()) "Opiniones" else "Opiniones (${viewModel.opiniones.size})",
                            fontFamily = BocadoFuente,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = BocadoVerde
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }

                if (viewModel.errorOpiniones) {
                    item {
                        ContenidoConMargen {
                            TarjetaBocado {
                                TextoSecundarioBocado("No se pudieron cargar las opiniones.")
                                Spacer(modifier = Modifier.height(12.dp))
                                BotonPrincipalBocado(
                                    texto = "Reintentar",
                                    onClick = { viewModel.cargar(restauranteId, forzar = true) }
                                )
                            }
                        }
                    }
                } else if (viewModel.opiniones.isEmpty()) {
                    item {
                        ContenidoConMargen {
                            TarjetaBocado {
                                TextoSecundarioBocado("Aún no hay opiniones. ¡Sé el primero en opinar!")
                            }
                        }
                    }
                } else {
                    items(viewModel.opiniones, key = { it.id }) { opinion ->
                        ContenidoConMargen {
                            TarjetaOpinion(opinion, esMia = uidActual.isNotEmpty() && opinion.uid == uidActual)
                            Spacer(modifier = Modifier.height(12.dp))
                        }
                    }
                }
            }
        }

        viewModel.cargando -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(BocadoCrema),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = BocadoVerde)
            }
        }

        else -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(BocadoCrema)
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                TarjetaBocado {
                    TextoSecundarioBocado(viewModel.error.ifEmpty { "No se pudo cargar el restaurante." })
                    Spacer(modifier = Modifier.height(16.dp))
                    BotonPrincipalBocado(
                        texto = "Reintentar",
                        onClick = { viewModel.cargar(restauranteId, forzar = true) }
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    BotonPrincipalBocado(texto = "Volver", onClick = onVolver)
                }
            }
        }
    }
}

/** Contenedor con el margen lateral estándar de las pantallas. */
@Composable
private fun ContenidoConMargen(contenido: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        content = contenido
    )
}

@Composable
private fun Encabezado(
    restaurante: Restaurante,
    onVolver: () -> Unit,
    esFavorito: Boolean,
    onFavorito: () -> Unit
) {
    Box {
        if (restaurante.fotos.size > 1) {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(restaurante.fotos) { foto ->
                    FotoRestaurante(
                        nombreRecurso = foto,
                        descripcion = "Fotografía de ${restaurante.nombre}",
                        modifier = Modifier
                            .width(300.dp)
                            .height(240.dp)
                    )
                }
            }
        } else {
            FotoRestaurante(
                nombreRecurso = restaurante.fotos.firstOrNull(),
                descripcion = "Fotografía de ${restaurante.nombre}",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
            )
        }

        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(16.dp)
                .size(40.dp)
                .clip(CircleShape)
                .background(BocadoBlanco.copy(alpha = 0.92f))
                .clickable(onClick = onVolver),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Volver",
                tint = BocadoVerde
            )
        }

        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
                .size(40.dp)
                .clip(CircleShape)
                .background(BocadoBlanco.copy(alpha = 0.92f))
                .clickable(onClick = onFavorito),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (esFavorito) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                contentDescription = if (esFavorito) "Quitar de guardados" else "Guardar restaurante",
                tint = if (esFavorito) BocadoCoral else BocadoVerde
            )
        }

        if (restaurante.esDemo) {
            EtiquetaDemo(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
            )
        }
    }
}

@Composable
private fun FilaInfo(icono: ImageVector, texto: String) {
    Row(verticalAlignment = Alignment.Top) {
        Icon(
            imageVector = icono,
            contentDescription = null,
            tint = BocadoGris,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = texto,
            fontFamily = BocadoFuente,
            fontSize = 15.sp,
            lineHeight = 21.sp,
            color = BocadoVerde
        )
    }
}

@Composable
private fun TarjetaOpinion(opinion: Opinion, esMia: Boolean) {
    TarjetaBocado {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "@${opinion.autorNombreUsuario}" + if (esMia) " (tú)" else "",
                fontFamily = BocadoFuente,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = BocadoVerde
            )
            EstrellasFijas(cantidad = opinion.estrellas)
        }
        if (opinion.comentario.isNotBlank()) {
            Spacer(modifier = Modifier.height(8.dp))
            TextoSecundarioBocado(opinion.comentario)
        }
        if (opinion.actualizadaEn > 0L) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = SimpleDateFormat("dd/MM/yyyy", Locale.forLanguageTag("es-MX"))
                    .format(Date(opinion.actualizadaEn)),
                fontFamily = BocadoFuente,
                fontSize = 12.sp,
                color = BocadoGris
            )
        }
    }
}

/** Abre la dirección en Google Maps (o en el navegador si la aplicación no está instalada). */
private fun abrirEnGoogleMaps(context: Context, restaurante: Restaurante) {
    val consulta = Uri.encode("${restaurante.nombre}, ${restaurante.direccion}, Díaz Ordaz, Tamaulipas, México")
    val intent = Intent(
        Intent.ACTION_VIEW,
        Uri.parse("https://www.google.com/maps/search/?api=1&query=$consulta")
    )
    try {
        context.startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(context, "No se encontró una aplicación para abrir el mapa", Toast.LENGTH_SHORT).show()
    }
}
