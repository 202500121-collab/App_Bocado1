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
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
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
fun PantallaRegistro(
    estado: AuthEstado,
    onRegistrar: (usuario: String, correo: String, password: String) -> Unit,
    volverLogin: () -> Unit,
    onLimpiarError: () -> Unit
) {
    var usuario by rememberSaveable { mutableStateOf("") }
    var correo by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmarPassword by remember { mutableStateOf("") }
    var verPassword by remember { mutableStateOf(false) }
    var mensajeLocal by remember { mutableStateOf("") }
    val mensaje = mensajeLocal.ifEmpty { estado.error }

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
            text = "¡Únete a nuestra comunidad!",
            fontFamily = BocadoFuente,
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            lineHeight = 34.sp,
            color = BocadoVerde
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Crea tu cuenta para comenzar",
            fontFamily = BocadoFuente,
            fontSize = 14.sp,
            color = BocadoGris
        )

        Spacer(modifier = Modifier.height(28.dp))

        CampoBocado(
            valor = usuario,
            onValorChange = { usuario = it; mensajeLocal = ""; onLimpiarError() },
            placeholder = "Nombre de usuario",
            iconoInicial = Icons.Outlined.Person
        )

        Spacer(modifier = Modifier.height(16.dp))

        CampoBocado(
            valor = correo,
            onValorChange = { correo = it; mensajeLocal = ""; onLimpiarError() },
            placeholder = "Correo electrónico",
            iconoInicial = Icons.Outlined.Email,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        Spacer(modifier = Modifier.height(16.dp))

        CampoBocado(
            valor = password,
            onValorChange = { password = it; mensajeLocal = ""; onLimpiarError() },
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

        Spacer(modifier = Modifier.height(16.dp))

        CampoBocado(
            valor = confirmarPassword,
            onValorChange = { confirmarPassword = it; mensajeLocal = ""; onLimpiarError() },
            placeholder = "Confirmar contraseña",
            iconoInicial = Icons.Outlined.Lock,
            visualTransformation = if (verPassword) {
                VisualTransformation.None
            } else {
                PasswordVisualTransformation()
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
        )

        Spacer(modifier = Modifier.height(24.dp))

        BotonPrincipalBocado(
            texto = if (estado.cargando) "Registrando..." else "Crear cuenta",
            enabled = !estado.cargando,
            onClick = {
                when {
                    usuario.isBlank() || correo.isBlank() || password.isBlank() || confirmarPassword.isBlank() ->
                        mensajeLocal = "Completa todos los campos"

                    usuario.trim().length > 30 ->
                        mensajeLocal = "El nombre de usuario puede tener máximo 30 caracteres"

                    !android.util.Patterns.EMAIL_ADDRESS.matcher(correo.trim()).matches() ->
                        mensajeLocal = "Ingresa un correo electrónico válido"

                    password.length < 6 ->
                        mensajeLocal = "La contraseña debe tener al menos 6 caracteres"

                    password != confirmarPassword ->
                        mensajeLocal = "Las contraseñas no coinciden"

                    else -> {
                        mensajeLocal = ""
                        onRegistrar(usuario.trim(), correo.trim(), password)
                    }
                }
            }
        )

        if (mensaje.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = mensaje,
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
                text = "¿Ya tienes cuenta?",
                fontFamily = BocadoFuente,
                fontSize = 14.sp,
                color = BocadoGris
            )
            TextButton(onClick = volverLogin) {
                Text(
                    text = "Inicia sesión",
                    fontFamily = BocadoFuente,
                    fontWeight = FontWeight.Bold,
                    color = BocadoVerde
                )
            }
        }
    }
}
