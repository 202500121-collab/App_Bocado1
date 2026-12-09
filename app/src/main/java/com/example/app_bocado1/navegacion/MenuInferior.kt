package com.example.app_bocado1.navegacion

import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.app_bocado1.ui.theme.BocadoBorde
import com.example.app_bocado1.ui.theme.BocadoCrema
import com.example.app_bocado1.ui.theme.BocadoFuente
import com.example.app_bocado1.ui.theme.BocadoGris
import com.example.app_bocado1.ui.theme.BocadoVerde

private data class OpcionMenu(
    val ruta: String,
    val titulo: String,
    val icono: ImageVector
)

private val opciones = listOf(
    OpcionMenu(Rutas.INICIO, "Inicio", Icons.Outlined.Home),
    OpcionMenu(Rutas.GUARDADOS, "Guardados", Icons.Outlined.BookmarkBorder),
    OpcionMenu(Rutas.OPINAR, "Opinar", Icons.Outlined.StarBorder),
    OpcionMenu(Rutas.PERFIL, "Perfil", Icons.Outlined.PersonOutline)
)

@Composable
fun MenuInferior(
    rutaActual: String?,
    onSeleccion: (String) -> Unit
) {
    Column {
        HorizontalDivider(color = BocadoBorde)
        NavigationBar(
            containerColor = BocadoCrema,
            contentColor = BocadoVerde,
            tonalElevation = 0.dp
        ) {
            opciones.forEach { opcion ->
                val seleccionada = rutaActual == opcion.ruta
                NavigationBarItem(
                    selected = seleccionada,
                    onClick = { onSeleccion(opcion.ruta) },
                    icon = { Icon(imageVector = opcion.icono, contentDescription = opcion.titulo) },
                    label = {
                        Text(
                            text = opcion.titulo,
                            fontFamily = BocadoFuente,
                            fontSize = 11.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            fontWeight = if (seleccionada) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    alwaysShowLabel = true,
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = BocadoVerde,
                        selectedTextColor = BocadoVerde,
                        unselectedIconColor = BocadoGris,
                        unselectedTextColor = BocadoGris,
                        indicatorColor = BocadoVerde.copy(alpha = 0.10f)
                    )
                )
            }
        }
    }
}
