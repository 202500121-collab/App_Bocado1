package com.example.app_bocado1.ui.pantallas.perfil

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.app_bocado1.datos.usuarios.UsuariosRepositorio
import com.example.app_bocado1.modelo.UsuarioSesion
import com.example.app_bocado1.ui.componentes.AreaTextoBocado
import com.example.app_bocado1.ui.componentes.AvatarIniciales
import com.example.app_bocado1.ui.componentes.BotonPrincipalBocado
import com.example.app_bocado1.ui.componentes.BotonSecundarioBocado
import com.example.app_bocado1.ui.componentes.CampoBocado
import com.example.app_bocado1.ui.theme.BocadoCrema
import com.example.app_bocado1.ui.theme.BocadoError
import com.example.app_bocado1.ui.theme.BocadoFuente
import com.example.app_bocado1.ui.theme.BocadoGris
import com.example.app_bocado1.ui.theme.BocadoVerde

@Composable
fun PantallaEditarPerfil(
    sesion: UsuarioSesion?,
    onVolver: () -> Unit,
    viewModel: EditarPerfilViewModel = viewModel()
) {
    LaunchedEffect(sesion?.uid) { sesion?.let { viewModel.cargar(it) } }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BocadoCrema)
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(horizontal = 24.dp, vertical = 24.dp)
    ) {
        Text(
            text = "Editar perfil",
            fontFamily = BocadoFuente,
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            lineHeight = 34.sp,
            color = BocadoVerde
        )
        Spacer(modifier = Modifier.height(20.dp))

        if (viewModel.cargando) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 32.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = BocadoVerde)
            }
        } else {
            AvatarIniciales(
                nombre = viewModel.nombre.ifBlank { viewModel.nombreUsuario }
            )
            Spacer(modifier = Modifier.height(20.dp))

            Etiqueta("Nombre")
            Spacer(modifier = Modifier.height(8.dp))
            CampoBocado(
                valor = viewModel.nombre,
                onValorChange = viewModel::cambiarNombre,
                placeholder = "Tu nombre",
                iconoInicial = Icons.Outlined.Person
            )

            Spacer(modifier = Modifier.height(20.dp))
            Etiqueta("Nombre de usuario")
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "@${viewModel.nombreUsuario}",
                fontFamily = BocadoFuente,
                fontSize = 15.sp,
                color = BocadoGris
            )
            Text(
                text = "El nombre de usuario no se puede cambiar.",
                fontFamily = BocadoFuente,
                fontSize = 12.sp,
                color = BocadoGris
            )

            Spacer(modifier = Modifier.height(20.dp))
            Etiqueta("Biografía (opcional)")
            Spacer(modifier = Modifier.height(8.dp))
            AreaTextoBocado(
                valor = viewModel.biografia,
                onValorChange = viewModel::cambiarBiografia,
                placeholder = "Cuéntanos algo sobre ti...",
                maximo = UsuariosRepositorio.LIMITE_BIOGRAFIA
            )

            Spacer(modifier = Modifier.height(16.dp))
            BotonPrincipalBocado(
                texto = if (viewModel.guardando) "Guardando..." else "Guardar cambios",
                enabled = !viewModel.guardando && sesion != null,
                onClick = { if (sesion != null) viewModel.guardar(sesion) { onVolver() } }
            )
            Spacer(modifier = Modifier.height(12.dp))
            BotonSecundarioBocado(
                texto = "Cancelar",
                enabled = !viewModel.guardando,
                onClick = onVolver
            )
        }

        if (viewModel.mensaje.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = viewModel.mensaje,
                fontFamily = BocadoFuente,
                fontSize = 14.sp,
                color = BocadoError
            )
        }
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
