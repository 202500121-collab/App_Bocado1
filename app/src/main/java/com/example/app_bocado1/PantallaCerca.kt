package com.example.app_bocado1

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight

@Composable
fun PantallaCerca(
    segundos: Long,
    rotacion: Float
) {
    val context = LocalContext.current
    var desplazamientoX by remember { mutableFloatStateOf(0f) }
    var desplazamientoY by remember { mutableFloatStateOf(0f) }

    DisposableEffect(context) {

        val sensorManager =
            context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val acelerometro =
            sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent?) {

                if (event != null) {
                    desplazamientoX =
                        (-event.values[0] * 8f).coerceIn(-100f, 100f)
                    desplazamientoY =
                        (event.values[1] * 8f).coerceIn(-100f, 100f)
                }
            }
            override fun onAccuracyChanged(
                sensor: Sensor?,
                accuracy: Int
            ) {}
        }
        if (acelerometro != null) {
            sensorManager.registerListener(
                listener,
                acelerometro,
                SensorManager.SENSOR_DELAY_GAME
            )
        }
        onDispose {
            sensorManager.unregisterListener(listener)
        }
    }

    val horas = segundos / 3600
    val minutos = (segundos % 3600) / 60
    val segundosRestantes = segundos % 60
    val tiempo = String.format(
        java.util.Locale.getDefault(),
        "%02d:%02d:%02d",
        horas,
        minutos,
        segundosRestantes
    )
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F5ED)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(
            modifier = Modifier
                .size(width = 130.dp, height = 55.dp)
                .offset(
                    x = desplazamientoX.dp,
                    y = desplazamientoY.dp
                )
                .rotate(rotacion)
                .clip(RoundedCornerShape(50))
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color(0xFFEFA8B8))
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color.White)
            )
        }
        Spacer(modifier = Modifier.height(35.dp))
        Text(
            text = tiempo,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF294C40)
        )
        Text(
            text = "Tiempo transcurrido",
            fontSize = 14.sp,
            color = Color.Gray
        )
    }
}
