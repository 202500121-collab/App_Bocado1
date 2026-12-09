package com.example.app_bocado1.ui.pantallas.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.app_bocado1.ui.componentes.BocadoLogo
import com.example.app_bocado1.ui.componentes.BotonPrincipalBocado
import com.example.app_bocado1.ui.componentes.CampoBocado
import com.example.app_bocado1.ui.theme.BocadoCrema
import com.example.app_bocado1.ui.theme.BocadoError
import com.example.app_bocado1.ui.theme.BocadoFuente
import com.example.app_bocado1.ui.theme.BocadoGris
import com.example.app_bocado1.ui.theme.BocadoVerde

@Composable
fun PantallaLogin(
    estado: AuthEstado,
    onIniciarSesion: (correo: String, password: String) -> Unit,
    irARegistro: () -> Unit,
    onLimpiarError: () -> Unit
) {
    var correo by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var verPassword by remember { mutableStateOf(false) }
    var mensajeLocal by remember { mutableStateOf("") }
    val mensajeError = mensajeLocal.ifEmpty { estado.error }

    // Al entrar a la pantalla se descarta cualquier error anterior.
    LaunchedEffect(Unit) { onLimpiarError() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BocadoCrema)
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(horizontal = 24.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        BocadoLogo()

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "¡Qué bueno tenerte de vuelta!",
            fontFamily = BocadoFuente,
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            lineHeight = 34.sp,
            color = BocadoVerde
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Inicia sesión para continuar",
            fontFamily = BocadoFuente,
            fontSize = 14.sp,
            color = BocadoGris
        )

        Spacer(modifier = Modifier.height(28.dp))

        CampoBocado(
            valor = correo,
            onValorChange = {
                correo = it
                mensajeLocal = ""
                onLimpiarError()
            },
            placeholder = "Correo electrónico",
            iconoInicial = Icons.Outlined.Email,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        Spacer(modifier = Modifier.height(16.dp))

        CampoBocado(
            valor = password,
            onValorChange = {
                password = it
                mensajeLocal = ""
                onLimpiarError()
            },
            placeholder = "Contraseña",
            iconoInicial = Icons.Outlined.Lock,
            visualTransformation = if (verPassword) {
                VisualTransformation.None
            } else {
                PasswordVisualTransformation()
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            iconoFinal = {
                IconButton(onClick = { verPassword = !verPassword }) {
                    Icon(
                        imageVector = if (verPassword) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                        contentDescription = if (verPassword) "Ocultar contraseña" else "Mostrar contraseña"
                    )
                }
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        BotonPrincipalBocado(
            texto = if (estado.cargando) "Verificando..." else "Continuar",
            icono = if (estado.cargando) null else Icons.AutoMirrored.Filled.ArrowForward,
            enabled = !estado.cargando,
            onClick = {
                if (correo.isBlank() || password.isBlank()) {
                    mensajeLocal = "Completa todos los campos"
                } else {
                    mensajeLocal = ""
                    onIniciarSesion(correo.trim(), password)
                }
            }
        )

        if (mensajeError.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = mensajeError,
                fontFamily = BocadoFuente,
                fontSize = 14.sp,
                color = BocadoError
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.align(Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "¿Aún no tienes cuenta?",
                fontFamily = BocadoFuente,
                fontSize = 14.sp,
                color = BocadoGris
            )
            TextButton(onClick = irARegistro) {
                Text(
                    text = "Regístrate",
                    fontFamily = BocadoFuente,
                    fontWeight = FontWeight.Bold,
                    color = BocadoVerde
                )
            }
        }
    }
}
