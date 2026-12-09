package com.example.app_bocado1.ui.pantallas.perfil

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.app_bocado1.modelo.Opinion
import com.example.app_bocado1.modelo.UsuarioSesion
import com.example.app_bocado1.ui.componentes.AvatarIniciales
import com.example.app_bocado1.ui.componentes.BotonPrincipalBocado
import com.example.app_bocado1.ui.componentes.BotonSecundarioBocado
import com.example.app_bocado1.ui.componentes.EstrellasFijas
import com.example.app_bocado1.ui.componentes.TarjetaBocado
import com.example.app_bocado1.ui.componentes.TextoSecundarioBocado
import com.example.app_bocado1.ui.theme.BocadoCrema
import com.example.app_bocado1.ui.theme.BocadoFuente
import com.example.app_bocado1.ui.theme.BocadoGris
import com.example.app_bocado1.ui.theme.BocadoVerde
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun PantallaPerfil(
    sesion: UsuarioSesion?,
    onEditar: () -> Unit,
    onAbrirRestaurante: (String) -> Unit,
    onCerrarSesion: () -> Unit,
    viewModel: PerfilViewModel = viewModel()
) {
    val uid = sesion?.uid.orEmpty()
    LaunchedEffect(uid) { viewModel.cargar(uid) }

    val perfil = viewModel.perfil
    val nombreUsuario = perfil?.nombreUsuario ?: sesion?.nombreUsuario.orEmpty()
    val nombre = perfil?.nombre?.takeIf { it.isNotBlank() } ?: nombreUsuario
    val biografia = perfil?.biografia.orEmpty()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BocadoCrema),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AvatarIniciales(nombre = nombre)
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = nombre,
                            fontFamily = BocadoFuente,
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp,
                            lineHeight = 30.sp,
                            color = BocadoVerde
                        )
                        Text(
                            text = "@$nombreUsuario",
                            fontFamily = BocadoFuente,
                            fontSize = 14.sp,
                            color = BocadoGris
                        )
                    }
                }
                if (biografia.isNotBlank()) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = biografia,
                        fontFamily = BocadoFuente,
                        fontSize = 15.sp,
                        lineHeight = 22.sp,
                        color = BocadoGris
                    )
                }
            }
        }

        item {
            Column {
                BotonSecundarioBocado(texto = "Editar perfil", onClick = onEditar)
                TextButton(
                    onClick = onCerrarSesion,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text(
                        text = "Cerrar sesión",
                        fontFamily = BocadoFuente,
                        fontWeight = FontWeight.SemiBold,
                        color = BocadoGris
                    )
                }
            }
        }

        item {
            Text(
                text = "Mis opiniones",
                fontFamily = BocadoFuente,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = BocadoVerde
            )
        }

        when {
            viewModel.cargando -> {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = BocadoVerde)
                    }
                }
            }

            viewModel.errorOpiniones -> {
                item {
                    TarjetaBocado {
                        TextoSecundarioBocado("No se pudieron cargar tus opiniones.")
                        Spacer(modifier = Modifier.height(12.dp))
                        BotonPrincipalBocado(
                            texto = "Reintentar",
                            onClick = { viewModel.cargar(uid, forzar = true) }
                        )
                    }
                }
            }

            viewModel.opiniones.isEmpty() -> {
                item {
                    TarjetaBocado {
                        TextoSecundarioBocado(
                            "Todavía no has opinado. Entra a un restaurante y cuéntanos qué te pareció."
                        )
                    }
                }
            }

            else -> {
                items(viewModel.opiniones, key = { it.id }) { opinion ->
                    TarjetaOpinionPropia(
                        opinion = opinion,
                        nombreRestaurante = viewModel.nombresRestaurantes[opinion.restauranteId]
                            ?: "Restaurante",
                        onClick = { onAbrirRestaurante(opinion.restauranteId) }
                    )
                }
            }
        }
    }
}

@Composable
private fun TarjetaOpinionPropia(
    opinion: Opinion,
    nombreRestaurante: String,
    onClick: () -> Unit
) {
    TarjetaBocado(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = nombreRestaurante,
                modifier = Modifier.weight(1f),
                fontFamily = BocadoFuente,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = BocadoVerde
            )
            Spacer(modifier = Modifier.width(8.dp))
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
