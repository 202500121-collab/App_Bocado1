package com.example.app_bocado1

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.app_bocado1.ui.theme.BocadoBlanco
import com.example.app_bocado1.ui.theme.BocadoBorde
import com.example.app_bocado1.ui.theme.BocadoCoral
import com.example.app_bocado1.ui.theme.BocadoFuente
import com.example.app_bocado1.ui.theme.BocadoGris
import com.example.app_bocado1.ui.theme.BocadoGrisClaro
import com.example.app_bocado1.ui.theme.BocadoVerde

// Componentes compartidos por las pantallas de inicio de sesión y registro.

@Composable
fun BocadoLogo(modifier: Modifier = Modifier) {
    Row(modifier = modifier, verticalAlignment = Alignment.Bottom) {
        Text(
            text = "bocado",
            fontFamily = BocadoFuente,
            fontWeight = FontWeight.Bold,
            fontSize = 34.sp,
            letterSpacing = (-0.5).sp,
            color = BocadoVerde
        )
        Spacer(modifier = Modifier.width(5.dp))
        Box(
            modifier = Modifier
                .padding(bottom = 16.dp)
                .size(8.dp)
                .clip(CircleShape)
                .background(BocadoCoral)
        )
    }
}

@Composable
fun CampoBocado(
    valor: String,
    onValorChange: (String) -> Unit,
    placeholder: String,
    iconoInicial: ImageVector,
    modifier: Modifier = Modifier,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    iconoFinal: @Composable (() -> Unit)? = null
) {
    OutlinedTextField(
        value = valor,
        onValueChange = onValorChange,
        modifier = modifier.fillMaxWidth(),
        singleLine = true,
        textStyle = TextStyle(fontFamily = BocadoFuente, fontSize = 15.sp),
        placeholder = {
            Text(
                text = placeholder,
                fontFamily = BocadoFuente,
                fontSize = 15.sp,
                color = BocadoGrisClaro
            )
        },
        leadingIcon = { Icon(imageVector = iconoInicial, contentDescription = null) },
        trailingIcon = iconoFinal,
        visualTransformation = visualTransformation,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = BocadoBlanco,
            unfocusedContainerColor = BocadoBlanco,
            focusedBorderColor = BocadoVerde,
            unfocusedBorderColor = BocadoBorde,
            focusedTextColor = BocadoVerde,
            unfocusedTextColor = BocadoVerde,
            cursorColor = BocadoVerde,
            focusedLeadingIconColor = BocadoGris,
            unfocusedLeadingIconColor = BocadoGris,
            focusedTrailingIconColor = BocadoGris,
            unfocusedTrailingIconColor = BocadoGris
        )
    )
}

@Composable
fun BotonPrincipalBocado(
    texto: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    icono: ImageVector? = null
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = BocadoVerde,
            contentColor = BocadoBlanco,
            disabledContainerColor = BocadoVerde.copy(alpha = 0.6f),
            disabledContentColor = BocadoBlanco
        )
    ) {
        if (icono != null) {
            Icon(imageVector = icono, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(10.dp))
        }
        Text(
            text = texto,
            fontFamily = BocadoFuente,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp
        )
    }
}

@Composable
fun BotonGoogleBocado(onClick: () -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, BocadoBorde),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = BocadoBlanco,
            contentColor = BocadoVerde
        )
    ) {
        Text(
            text = "G",
            fontFamily = BocadoFuente,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = "Continuar con Google",
            fontFamily = BocadoFuente,
            fontWeight = FontWeight.SemiBold,
            fontSize = 15.sp
        )
    }
}

@Composable
fun SeparadorBocado(texto: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        HorizontalDivider(modifier = Modifier.weight(1f), color = BocadoBorde)
        Text(
            text = texto,
            fontFamily = BocadoFuente,
            fontSize = 12.sp,
            color = BocadoGris,
            modifier = Modifier.padding(horizontal = 12.dp)
        )
        HorizontalDivider(modifier = Modifier.weight(1f), color = BocadoBorde)
    }
}

