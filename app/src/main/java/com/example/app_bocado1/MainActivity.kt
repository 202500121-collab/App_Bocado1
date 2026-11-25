package com.example.app_bocado1

import androidx.compose.animation.core.*
import kotlinx.coroutines.delay
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalContext
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.app_bocado1.ui.theme.App_Bocado1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            App_Bocado1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        AppNavegacionPrincipal(modifier = Modifier.padding(innerPadding))
                    }
                }
            }
        }
    }
}


@Composable
fun AppNavegacionPrincipal(modifier: Modifier = Modifier) {

    val transicion = rememberInfiniteTransition(label = "giroGlobal")
    val rotacion by transicion.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 20000,
                easing = LinearEasing
            )
        ),
        label = "rotacion"
    )

    val inicioCronometro = remember {System.currentTimeMillis()}
    var segundosTranscurridos by remember {mutableStateOf(0L)}

    LaunchedEffect(Unit) {
        while (true) {
            segundosTranscurridos =
                (System.currentTimeMillis() - inicioCronometro) / 1000L

            delay(1000L)
        }
    }

    val context = LocalContext.current

    // Sesión guardada de una apertura anterior (null si no hay o el usuario ya no existe)
    val usuarioGuardado = remember { SesionManager.obtenerUsuarioActivo(context) }

    var pantallaActual by rememberSaveable {
        mutableStateOf(if (usuarioGuardado != null) "principal" else "login")
    }

    var usuarioAutenticado by rememberSaveable {
        mutableStateOf(usuarioGuardado?.usuario ?: "")
    }

    // Sección seleccionada del menú
    var seccionActual by rememberSaveable {
        mutableStateOf("inicio")
    }

    when (pantallaActual) {

        "login" -> {
            PantallaLogin(
                onLoginCorrecto = { usuario ->
                    SesionManager.guardarSesion(context, usuario)
                    usuarioAutenticado = usuario.usuario
                    pantallaActual = "principal"
                    seccionActual = "inicio"
                },
                irARegistro = {
                    pantallaActual = "registro"
                }
            )
        }

        "registro" -> {
            PantallaRegistro(
                onRegistroCorrecto = { usuario ->
                    SesionManager.guardarSesion(context, usuario)
                    usuarioAutenticado = usuario.usuario
                    pantallaActual = "principal"
                    seccionActual = "inicio"
                },
                volverLogin = {
                    pantallaActual = "login"
                }
            )
        }

        "principal" -> {

            Scaffold(
                modifier = modifier.fillMaxSize(),
                bottomBar = {
                    MenuInferior(
                        pantallaSeleccionada = seccionActual,
                        onPantallaSeleccionada = { seleccion ->
                            seccionActual = seleccion
                        }
                    )
                }
            ) { innerPadding ->

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {

                    when (seccionActual) {

                        "inicio" -> {
                            WelcomeScreenPersonalizada(
                                usuario = usuarioAutenticado,
                                onLogout = {
                                    SesionManager.cerrarSesion(context)
                                    usuarioAutenticado = ""
                                    pantallaActual = "login"
                                },
                                irAUsuariosApi = {
                                    pantallaActual = "usuariosApi"
                                },
                                modifier = Modifier.fillMaxSize()
                            )
                        }

                        "cerca" -> {
                            PantallaCerca(
                                segundos = segundosTranscurridos,
                                rotacion = rotacion
                            )
                        }

                        "crear" -> {
                            Text("Pantalla Crear")
                        }

                        "guardados" -> {
                            Text("Pantalla Guardados")
                        }

                        "perfil" -> {
                            Text("Pantalla Perfil")
                        }
                    }
                }
            }
        }

        "usuariosApi" -> {
            UsuariosAPI(
                onVolver = {
                    pantallaActual = "principal"
                    seccionActual = "inicio"
                }
            )
        }
    }
}


@Composable
fun WelcomeScreenPersonalizada(
    usuario: String,
    onLogout: () -> Unit,
    irAUsuariosApi: () -> Unit,
    modifier: Modifier = Modifier
) {
    var userText by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = if (userText.isEmpty()) "¡Hola, $usuario! El Sr. Pibble esta mimido" else userText,
            fontSize = 20.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Image(
            painter = painterResource(id = R.drawable.mi_imagen),
            contentDescription = "Imagen personalizada",
            modifier = Modifier
                .size(150.dp)
                .padding(bottom = 24.dp)
        )

        OutlinedTextField(
            value = userText,
            onValueChange = { userText = it },
            label = { Text("Escribe algo bot") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cerrar sesión")
        }

        Button(
            onClick = irAUsuariosApi,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Consultar usuarios de la API")
        }
    }
}