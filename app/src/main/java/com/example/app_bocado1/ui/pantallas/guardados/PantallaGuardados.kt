package com.example.app_bocado1.ui.pantallas.guardados

import android.widget.Toast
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.app_bocado1.ui.componentes.BotonPrincipalBocado
import com.example.app_bocado1.ui.componentes.TarjetaBocado
import com.example.app_bocado1.ui.componentes.TarjetaRestaurante
import com.example.app_bocado1.ui.componentes.TextoSecundarioBocado
import com.example.app_bocado1.ui.theme.BocadoCrema
import com.example.app_bocado1.ui.theme.BocadoFuente
import com.example.app_bocado1.ui.theme.BocadoGris
import com.example.app_bocado1.ui.theme.BocadoVerde

@Composable
fun PantallaGuardados(
    uid: String,
    onAbrirDetalle: (String) -> Unit,
    viewModel: GuardadosViewModel = viewModel()
) {
    val context = LocalContext.current

    LaunchedEffect(uid) { viewModel.cargar(uid) }

    LaunchedEffect(viewModel.mensaje) {
        if (viewModel.mensaje.isNotEmpty()) {
            Toast.makeText(context, viewModel.mensaje, Toast.LENGTH_LONG).show()
            viewModel.limpiarMensaje()
        }
    }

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
                    text = "Guardados",
                    fontFamily = BocadoFuente,
                    fontWeight = FontWeight.Bold,
                    fontSize = 28.sp,
                    lineHeight = 34.sp,
                    color = BocadoVerde
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Tus restaurantes favoritos",
                    fontFamily = BocadoFuente,
                    fontSize = 14.sp,
                    color = BocadoGris
                )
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
                        BotonPrincipalBocado(
                            texto = "Reintentar",
                            onClick = { viewModel.cargar(uid, forzar = true) }
                        )
                    }
                }
            }

            viewModel.restaurantes.isEmpty() -> {
                item {
                    TarjetaBocado {
                        TextoSecundarioBocado(
                            "Aún no tienes restaurantes guardados. Abre un restaurante y toca el marcador para guardarlo."
                        )
                    }
                }
            }

            else -> {
                items(viewModel.restaurantes, key = { it.id }) { restaurante ->
                    TarjetaRestaurante(
                        restaurante = restaurante,
                        resumen = viewModel.resumenes[restaurante.id],
                        onClick = { onAbrirDetalle(restaurante.id) },
                        onQuitar = { viewModel.quitar(uid, restaurante) }
                    )
                }
            }
        }
    }
}
