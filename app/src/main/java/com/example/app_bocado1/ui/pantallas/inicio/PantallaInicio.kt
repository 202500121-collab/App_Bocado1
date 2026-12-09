package com.example.app_bocado1.ui.pantallas.inicio

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.app_bocado1.ui.componentes.BotonPrincipalBocado
import com.example.app_bocado1.ui.componentes.CampoBocado
import com.example.app_bocado1.ui.componentes.ChipBocado
import com.example.app_bocado1.ui.componentes.TarjetaBocado
import com.example.app_bocado1.ui.componentes.TarjetaRestaurante
import com.example.app_bocado1.ui.componentes.TextoSecundarioBocado
import com.example.app_bocado1.ui.theme.BocadoCrema
import com.example.app_bocado1.ui.theme.BocadoFuente
import com.example.app_bocado1.ui.theme.BocadoGris
import com.example.app_bocado1.ui.theme.BocadoVerde

@Composable
fun PantallaInicio(
    usuario: String,
    onAbrirDetalle: (String) -> Unit,
    viewModel: InicioViewModel = viewModel()
) {
    val sinFiltros = viewModel.busqueda.isBlank() && viewModel.categoria == null

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BocadoCrema),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column {
                Text(
                    text = if (usuario.isBlank()) "Hola. ¿Qué te apetece hoy?" else "Hola, $usuario. ¿Qué te apetece hoy?",
                    fontFamily = BocadoFuente,
                    fontWeight = FontWeight.Bold,
                    fontSize = 28.sp,
                    lineHeight = 34.sp,
                    color = BocadoVerde
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Díaz Ordaz, Tamaulipas",
                    fontFamily = BocadoFuente,
                    fontSize = 14.sp,
                    color = BocadoGris
                )
            }
        }

        item {
            CampoBocado(
                valor = viewModel.busqueda,
                onValorChange = viewModel::cambiarBusqueda,
                placeholder = "Busca un restaurante",
                iconoInicial = Icons.Outlined.Search
            )
        }

        if (viewModel.categorias.isNotEmpty()) {
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        ChipBocado(
                            texto = "Todos",
                            seleccionado = viewModel.categoria == null,
                            onClick = { viewModel.seleccionarCategoria(null) }
                        )
                    }
                    items(viewModel.categorias) { categoria ->
                        ChipBocado(
                            texto = categoria,
                            seleccionado = viewModel.categoria == categoria,
                            onClick = { viewModel.seleccionarCategoria(categoria) }
                        )
                    }
                }
            }
        }

        when {
            viewModel.cargando -> {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = BocadoVerde)
                    }
                }
            }

            viewModel.error.isNotEmpty() -> {
                item {
                    TarjetaBocado {
                        TextoSecundarioBocado(viewModel.error)
                        Spacer(modifier = Modifier.height(16.dp))
                        BotonPrincipalBocado(texto = "Reintentar", onClick = { viewModel.cargar() })
                    }
                }
            }

            else -> {
                if (sinFiltros && viewModel.recomendados.isNotEmpty()) {
                    item {
                        Column {
                            TituloSeccion("Recomendados")
                            Spacer(modifier = Modifier.height(12.dp))
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                items(viewModel.recomendados, key = { it.id }) { restaurante ->
                                    TarjetaRestaurante(
                                        restaurante = restaurante,
                                        resumen = viewModel.resumenes[restaurante.id],
                                        onClick = { onAbrirDetalle(restaurante.id) },
                                        modifier = Modifier.width(280.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    TituloSeccion(if (sinFiltros) "Todos los restaurantes" else "Resultados")
                }

                if (viewModel.filtrados.isEmpty()) {
                    item {
                        TarjetaBocado {
                            TextoSecundarioBocado(
                                if (viewModel.restaurantes.isEmpty()) {
                                    "Todavía no hay restaurantes en el catálogo."
                                } else {
                                    "No encontramos restaurantes con esa búsqueda."
                                }
                            )
                        }
                    }
                } else {
                    items(viewModel.filtrados, key = { it.id }) { restaurante ->
                        TarjetaRestaurante(
                            restaurante = restaurante,
                            resumen = viewModel.resumenes[restaurante.id],
                            onClick = { onAbrirDetalle(restaurante.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TituloSeccion(texto: String) {
    Text(
        text = texto,
        fontFamily = BocadoFuente,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        color = BocadoVerde
    )
}
