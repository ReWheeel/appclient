package org.app.rewheel.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.RadioButton
import androidx.compose.material.RadioButtonDefaults
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.orange_star
import appclient.composeapp.generated.resources.terms
import appclient.composeapp.generated.resources.white_star
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalResourceApi::class)
@Composable
fun SuscriptionScreen(onBackClicked: () -> Unit) {
    val subscriptionOptions = listOf(
        SubscriptionOption("Anual", "$1500.00", "cada año", "-65% de descuento", true),
        SubscriptionOption("Mensual", "$172.00", "cada mes", "-10% de descuento", false),
        SubscriptionOption("Gratis", "$0.00", "por siempre", null, false)
    )

    val benefits = listOf(
        "Eventos ilimitados",
        "Libre de anuncios",
        "Puntajes dobles"
    )

    var selectedOption by remember { mutableStateOf(subscriptionOptions[0]) }

    val orangeColor = Color(0xFFFF8A3D)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 8.dp)
        ) {
            IconButton(onClick = onBackClicked) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Volver atrás"
                )
            }

            Text(
                text = "Escoge\ntu suscripcion",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "¡Disfruta de ventajas únicas!",
            color = Color.Gray,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Column(Modifier.selectableGroup()) {
            subscriptionOptions.forEach { option ->
                Box {
                    SubscriptionOptionItem(
                        option = option,
                        selected = option == selectedOption,
                        orangeColor = orangeColor,
                        onSelected = { selectedOption = option }
                    )

                    // Mostrar la estrella cuando la opción está seleccionada
                    if (option == selectedOption) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(20.dp)
                                .offset(x = (8).dp, y = (-8).dp)
                                .align(Alignment.TopEnd)
                                .zIndex(1f)
                                .background(orangeColor, CircleShape)
                        ) {
                            Image(
                                painter = painterResource(Res.drawable.white_star),
                                contentDescription = "estrella blanca",
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Beneficios:",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        benefits.forEach { benefit ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(vertical = 4.dp)
            ) {
                Image(
                    painter = painterResource(Res.drawable.orange_star),
                    contentDescription = "estrella naranja",
                    modifier = Modifier.size(24.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = benefit,
                    fontSize = 16.sp
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { /* Implementar acción de suscripción */ },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(backgroundColor = orangeColor)
        ) {
            Text(
                text = "Suscribirse",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@OptIn(ExperimentalResourceApi::class)
@Composable
fun SubscriptionOptionItem(
    option: SubscriptionOption,
    selected: Boolean,
    orangeColor: Color,
    onSelected: () -> Unit
) {
    val backgroundColor = if (selected) orangeColor.copy(alpha = 0.2f) else Color.Transparent
    val borderColor = if (selected) orangeColor else Color.LightGray

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(1.dp, borderColor, RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .selectable(
                selected = selected,
                onClick = onSelected,
                role = Role.RadioButton
            )
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = null,
            colors = RadioButtonDefaults.colors(
                selectedColor = orangeColor,
                unselectedColor = Color.Gray
            )
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp)
        ) {
            Text(
                text = option.name,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )

            if (option.discount != null) {
                Text(
                    text = option.discount,
                    color = orangeColor,
                    fontSize = 14.sp
                )
            }
        }

        Column(
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = option.price,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )

            Text(
                text = option.frequency,
                color = Color.Gray,
                fontSize = 14.sp
            )
        }
    }
}

data class SubscriptionOption(
    val name: String,
    val price: String,
    val frequency: String,
    val discount: String?,
    val isRecommended: Boolean
)