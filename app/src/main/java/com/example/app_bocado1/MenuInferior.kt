
package com.example.app_bocado1

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight

// COLORES DEL MENU
private val FondoMenu = Color(0xFFF7F5ED)
private val VerdeActivo = Color(0xFF294C40)
private val GrisIcono = Color(0xFF85877D)
private val NaranjaCrear = Color(0xFFEF876B)

@Composable
fun MenuInferior(
    pantallaSeleccionada: String,
    onPantallaSeleccionada: (String) -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(90.dp)
            .background(FondoMenu)
            .padding(horizontal = 8.dp),

        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {

        // INICIO
        ItemMenu(
            nombre = "Inicio",
            seleccionado = pantallaSeleccionada == "inicio",
            icono = {
                Icon(
                    imageVector = Icons.Outlined.Home,
                    contentDescription = "Inicio",
                    tint = if (pantallaSeleccionada == "inicio")
                        VerdeActivo else GrisIcono
                )
            },
            onClick = { onPantallaSeleccionada("inicio") }
        )

        // CERCA
        ItemMenu(
            nombre = "Cerca",
            seleccionado = pantallaSeleccionada == "cerca",
            icono = {
                Icon(
                    imageVector = Icons.Outlined.LocationOn,
                    contentDescription = "Cerca",
                    tint = if (pantallaSeleccionada == "cerca")
                        VerdeActivo else GrisIcono
                )
            },
            onClick = { onPantallaSeleccionada("cerca") }
        )

        // CREAR
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .clickable {
                    onPantallaSeleccionada("crear")
                },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(NaranjaCrear, CircleShape),

                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Crear",
                    tint = VerdeActivo,
                    modifier = Modifier.size(28.dp)
                )
            }

            Text(
                text = "Crear",
                fontSize = 12.sp,
                color = GrisIcono
            )
        }

        // GUARDADOS
        ItemMenu(
            nombre = "Guardados",
            seleccionado = pantallaSeleccionada == "guardados",
            icono = {
                Icon(
                    imageVector = Icons.Outlined.BookmarkBorder,
                    contentDescription = "Guardados",
                    tint = if (pantallaSeleccionada == "guardados")
                        VerdeActivo else GrisIcono
                )
            },
            onClick = { onPantallaSeleccionada("guardados") }
        )

        // PERFIL
        ItemMenu(
            nombre = "Perfil",
            seleccionado = pantallaSeleccionada == "perfil",
            icono = {
                Icon(
                    imageVector = Icons.Outlined.PersonOutline,
                    contentDescription = "Perfil",
                    tint = if (pantallaSeleccionada == "perfil")
                        VerdeActivo else GrisIcono
                )
            },
            onClick = { onPantallaSeleccionada("perfil") }
        )
    }
}

// COMPONENTE PARA LOS BOTONES DEL MENU
@Composable
fun RowScope.ItemMenu(
    nombre: String,
    seleccionado: Boolean,
    icono: @Composable () -> Unit,
    onClick: () -> Unit
) {

    val color = if (seleccionado) VerdeActivo else GrisIcono

    Column(
        modifier = Modifier
            .weight(1f)
            .fillMaxHeight()
            .clickable { onClick() },

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Box(
            modifier = Modifier.size(38.dp),
            contentAlignment = Alignment.Center
        ) {
            icono()
        }
        Text(
            text = nombre,
            fontSize = 11.sp,
            color = color,
            fontWeight = if (seleccionado)
                FontWeight.Bold
            else
                FontWeight.Normal
        )
    }
}
