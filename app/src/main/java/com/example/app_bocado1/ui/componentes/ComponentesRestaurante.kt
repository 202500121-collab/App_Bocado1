package com.example.app_bocado1.ui.componentes

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.app_bocado1.R
import com.example.app_bocado1.modelo.ResumenCalificacion
import com.example.app_bocado1.modelo.Restaurante
import com.example.app_bocado1.ui.theme.BocadoBlanco
import com.example.app_bocado1.ui.theme.BocadoBorde
import com.example.app_bocado1.ui.theme.BocadoCoral
import com.example.app_bocado1.ui.theme.BocadoFuente
import com.example.app_bocado1.ui.theme.BocadoGris
import com.example.app_bocado1.ui.theme.BocadoVerde
import java.util.Locale


@Composable
fun FotoRestaurante(
    nombreRecurso: String?,
    modifier: Modifier = Modifier,
    descripcion: String? = null
) {
    val context = LocalContext.current
    val recurso = remember(nombreRecurso) {
        val id = if (nombreRecurso.isNullOrBlank()) {
            0
        } else {
            context.resources.getIdentifier(nombreRecurso, "drawable", context.packageName)
        }
        if (id != 0) id else R.drawable.foto_predeterminada
    }
    Image(
        painter = painterResource(id = recurso),
        contentDescription = descripcion,
        modifier = modifier,
        contentScale = ContentScale.Crop
    )
}

@Composable
fun CalificacionBocado(
    resumen: ResumenCalificacion?,
    modifier: Modifier = Modifier
) {
    if (resumen == null) return
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = Icons.Filled.Star,
            contentDescription = null,
            tint = BocadoCoral,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = if (resumen.cantidad == 0L) {
                "Sin calificaciones"
            } else {
                String.format(Locale.forLanguageTag("es-MX"), "%.1f", resumen.promedio) +
                    " (${resumen.cantidad})"
            },
            fontFamily = BocadoFuente,
            fontWeight = FontWeight.SemiBold,
            fontSize = 13.sp,
            color = BocadoVerde
        )
    }
}

@Composable
fun EstrellasFijas(cantidad: Int, modifier: Modifier = Modifier) {
    Row(modifier = modifier) {
        for (posicion in 1..5) {
            Icon(
                imageVector = if (posicion <= cantidad) Icons.Filled.Star else Icons.Outlined.StarBorder,
                contentDescription = null,
                tint = BocadoCoral,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

@Composable
fun ChipBocado(
    texto: String,
    seleccionado: Boolean,
    onClick: () -> Unit
) {
    val forma = RoundedCornerShape(50)
    Box(
        modifier = Modifier
            .clip(forma)
            .background(if (seleccionado) BocadoVerde else BocadoBlanco)
            .border(BorderStroke(1.dp, if (seleccionado) BocadoVerde else BocadoBorde), forma)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 9.dp)
    ) {
        Text(
            text = texto,
            fontFamily = BocadoFuente,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp,
            color = if (seleccionado) BocadoBlanco else BocadoVerde
        )
    }
}

@Composable
fun EtiquetaDemo(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(BocadoCoral)
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(
            text = "Demostración",
            fontFamily = BocadoFuente,
            fontWeight = FontWeight.SemiBold,
            fontSize = 11.sp,
            color = BocadoBlanco
        )
    }
}

@Composable
fun TarjetaRestaurante(
    restaurante: Restaurante,
    resumen: ResumenCalificacion?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    onQuitar: (() -> Unit)? = null
) {
    val forma = RoundedCornerShape(20.dp)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(forma)
            .background(BocadoBlanco)
            .border(BorderStroke(1.dp, BocadoBorde), forma)
            .clickable(onClick = onClick)
    ) {
        Box {
            FotoRestaurante(
                nombreRecurso = restaurante.fotos.firstOrNull(),
                descripcion = "Fotografía de ${restaurante.nombre}",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
            )
            if (restaurante.esDemo) {
                EtiquetaDemo(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp)
                )
            }
            if (onQuitar != null) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(BocadoBlanco.copy(alpha = 0.92f))
                        .clickable(onClick = onQuitar),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Bookmark,
                        contentDescription = "Quitar de guardados",
                        tint = BocadoCoral,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = restaurante.nombre,
                    modifier = Modifier.weight(1f),
                    fontFamily = BocadoFuente,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = BocadoVerde
                )
                Spacer(modifier = Modifier.width(8.dp))
                CalificacionBocado(resumen)
            }
            if (restaurante.categoria.isNotBlank()) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = restaurante.categoria,
                    fontFamily = BocadoFuente,
                    fontSize = 13.sp,
                    color = BocadoGris
                )
            }
            if (restaurante.descripcion.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = restaurante.descripcion,
                    fontFamily = BocadoFuente,
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    color = BocadoGris
                )
            }
        }
    }
}

@Composable
fun SelectorEstrellas(
    valor: Int,
    onCambio: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        for (posicion in 1..5) {
            Icon(
                imageVector = if (posicion <= valor) Icons.Filled.Star else Icons.Outlined.StarBorder,
                contentDescription = "$posicion de 5 estrellas",
                tint = BocadoCoral,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .clickable { onCambio(posicion) }
            )
        }
    }
}

@Composable
fun AvatarIniciales(
    nombre: String,
    modifier: Modifier = Modifier,
    tamano: Dp = 72.dp
) {
    val iniciales = nombre.trim()
        .split(" ")
        .filter { it.isNotBlank() }
        .take(2)
        .joinToString("") { it.first().uppercase() }
        .ifEmpty { "?" }

    Box(
        modifier = modifier
            .size(tamano)
            .clip(CircleShape)
            .background(BocadoVerde),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = iniciales,
            fontFamily = BocadoFuente,
            fontWeight = FontWeight.Bold,
            fontSize = (tamano.value * 0.38f).sp,
            color = BocadoBlanco
        )
    }
}
