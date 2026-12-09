package com.example.app_bocado1.ui.componentes

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.app_bocado1.ui.theme.BocadoBlanco
import com.example.app_bocado1.ui.theme.BocadoBorde
import com.example.app_bocado1.ui.theme.BocadoCoral
import com.example.app_bocado1.ui.theme.BocadoCrema
import com.example.app_bocado1.ui.theme.BocadoFuente
import com.example.app_bocado1.ui.theme.BocadoGris
import com.example.app_bocado1.ui.theme.BocadoGrisClaro
import com.example.app_bocado1.ui.theme.BocadoVerde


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
fun TarjetaBocado(
    modifier: Modifier = Modifier,
    contenido: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = BocadoBlanco),
        border = BorderStroke(1.dp, BocadoBorde),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp), content = contenido)
    }
}

@Composable
fun TextoSecundarioBocado(texto: String, modifier: Modifier = Modifier) {
    Text(
        text = texto,
        modifier = modifier,
        fontFamily = BocadoFuente,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        color = BocadoGris
    )
}

@Composable
fun AreaTextoBocado(
    valor: String,
    onValorChange: (String) -> Unit,
    placeholder: String,
    maximo: Int,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = valor,
            onValueChange = onValorChange,
            modifier = Modifier.fillMaxWidth(),
            minLines = 4,
            maxLines = 8,
            textStyle = TextStyle(fontFamily = BocadoFuente, fontSize = 15.sp, lineHeight = 21.sp),
            placeholder = {
                Text(
                    text = placeholder,
                    fontFamily = BocadoFuente,
                    fontSize = 15.sp,
                    color = BocadoGrisClaro
                )
            },
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = BocadoBlanco,
                unfocusedContainerColor = BocadoBlanco,
                focusedBorderColor = BocadoVerde,
                unfocusedBorderColor = BocadoBorde,
                focusedTextColor = BocadoVerde,
                unfocusedTextColor = BocadoVerde,
                cursorColor = BocadoVerde
            )
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "${valor.length} / $maximo",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.End,
            fontFamily = BocadoFuente,
            fontSize = 12.sp,
            color = BocadoGris
        )
    }
}

@Composable
fun BotonSecundarioBocado(
    texto: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, BocadoBorde),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = BocadoBlanco,
            contentColor = BocadoVerde,
            disabledContainerColor = BocadoBlanco,
            disabledContentColor = BocadoGris
        )
    ) {
        Text(
            text = texto,
            fontFamily = BocadoFuente,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp
        )
    }
}
