package com.example.app_bocado1

import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun PantallaLogin(
    onLoginCorrecto: (Usuario) -> Unit,
    irARegistro: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var correo by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var mensajeError by remember { mutableStateOf("") }
    var cargando by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAF7F0))
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "bocado",
            fontSize = 42.sp,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
            color = Color(0xFF315C42)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "¡Qué bueno tenerte de vuelta!",
            fontSize = 18.sp,
            color = Color(0xFF555555)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Inicia sesión para continuar",
            fontSize = 14.sp,
            color = Color(0xFF888888)
        )

        Spacer(modifier = Modifier.height(28.dp))

        OutlinedTextField(
            value = correo,
            onValueChange = { correo = it; mensajeError = "" },
            label = { Text("Correo electrónico") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF315C42),
                focusedLabelColor = Color(0xFF315C42)
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it; mensajeError = "" },
            label = { Text("Contraseña") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF315C42),
                focusedLabelColor = Color(0xFF315C42)
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (correo.isBlank() || password.isBlank()) {
                    mensajeError = "Completa todos los campos"
                    return@Button
                }

                scope.launch {
                    cargando = true
                    mensajeError = ""

                    val usuarioValido = withContext(Dispatchers.IO) {
                        if (UsuariosJSON.verificarLogin(context, correo.trim(), password)) {
                            UsuariosJSON.obtenerUsuarioPorCorreo(context, correo.trim())
                        } else {
                            null
                        }
                    }

                    cargando = false

                    if (usuarioValido != null) {
                        onLoginCorrecto(usuarioValido)
                    } else {
                        mensajeError = "Correo o contraseña incorrectos"
                    }
                }
            },
            enabled = !cargando,
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF315C42)
            )
        ) {
            Text(
                text = if (cargando) "Verificando..." else "Iniciar sesión",
                fontSize = 16.sp
            )
        }

        if (mensajeError.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = mensajeError, color = MaterialTheme.colorScheme.error)
        }

        Spacer(modifier = Modifier.height(20.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "¿No tienes una cuenta?",
                color = Color(0xFF555555),
                fontSize = 14.sp
            )
            TextButton(onClick = irARegistro) {
                Text(
                    text = "Regístrate",
                    color = Color(0xFF315C42),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
@Composable
fun PantallaRegistro(onRegistroCorrecto: (Usuario) -> Unit, volverLogin: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var usuario by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmarPassword by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }
    var registroExitoso by remember { mutableStateOf(false) }
    var cargando by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAF7F0))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "bocado",
            fontSize = 42.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF315C42)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "¡Únete a nuestra comunidad!",
            fontSize = 18.sp,
            color = Color(0xFF555555)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Crea tu cuenta para comenzar",
            fontSize = 14.sp,
            color = Color(0xFF888888)
        )
        Spacer(modifier = Modifier.height(28.dp))

        OutlinedTextField(
            value = usuario,
            onValueChange = { usuario = it; mensaje = "" },
            label = { Text("Nombre de usuario") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF315C42),
                focusedLabelColor = Color(0xFF315C42)
            )
        )

        OutlinedTextField(
            value = correo,
            onValueChange = { correo = it; mensaje = "" },
            label = { Text("Correo electrónico") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF315C42),
                focusedLabelColor = Color(0xFF315C42)
            )
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it; mensaje = "" },
            label = { Text("Contraseña") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF315C42),
                focusedLabelColor = Color(0xFF315C42)
            )
        )
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = confirmarPassword,
            onValueChange = { confirmarPassword = it; mensaje = "" },
            label = { Text("Confirmar contraseña") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF315C42),
                focusedLabelColor = Color(0xFF315C42)
            )
        )
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                when {
                    usuario.isBlank() || correo.isBlank() || password.isBlank() || confirmarPassword.isBlank() ->
                        mensaje = "Completa todos los campos"

                    !android.util.Patterns.EMAIL_ADDRESS.matcher(correo.trim()).matches() ->
                        mensaje = "Ingresa un correo electrónico válido"

                    password.length < 4 ->
                        mensaje = "La contraseña debe tener al menos 4 caracteres"

                    password != confirmarPassword ->
                        mensaje = "Las contraseñas no coinciden"

                    else -> {
                        scope.launch {
                            cargando = true
                            mensaje = ""

                            val res = withContext(Dispatchers.IO) {
                                UsuariosJSON.registrarUsuario(
                                    context,
                                    "Usuario",
                                    usuario.trim(),
                                    correo.trim(),
                                    password
                                )
                            }

                            cargando = false

                            if (res == "REGISTRO_CORRECTO") {
                                registroExitoso = true
                                mensaje = "¡Cuenta creada correctamente!"

                                val nuevoUsuario = withContext(Dispatchers.IO) {
                                    UsuariosJSON.obtenerUsuarioPorCorreo(context, correo.trim())
                                }

                                if (nuevoUsuario != null) {
                                    // Entra directo a la app, sin pasar por el inicio de sesión
                                    onRegistroCorrecto(nuevoUsuario)
                                } else {
                                    volverLogin()
                                }
                            } else {
                                mensaje = res
                            }
                        }
                    }
                }
            },
            enabled = !cargando && !registroExitoso,
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF315C42)
            )
        ) {
            Text(
                text = if (cargando) "Registrando..." else "Crear cuenta",
                fontSize = 16.sp
            )
        }
        if (mensaje.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = mensaje,
                color = if (registroExitoso) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "¿Ya tienes cuenta?",
                color = Color(0xFF555555),
                fontSize = 14.sp
            )
            TextButton(onClick = volverLogin) {
                Text(
                    text = "Inicia sesión",
                    color = Color(0xFF315C42),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}