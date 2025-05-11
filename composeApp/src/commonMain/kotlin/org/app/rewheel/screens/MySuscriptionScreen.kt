package org.app.rewheel.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.check
import appclient.composeapp.generated.resources.circle_arrow_right
import org.jetbrains.compose.resources.painterResource

@Composable
fun MySuscriptionScreen(onBackPressed: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colors.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Top Bar with back button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBackPressed) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Volver atrás"
                    )
                }

                Text(
                    text = "Mi\nSuscripcion",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Welcome Message
            Text(
                text = "¡Bienvenido a\nReWheel Pro!",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFF78C35), // Orange color
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Description text
            Text(
                text = "Disfruta beneficios exclusivos y lleva tus recorridos al siguiente nivel. No te arrepentirás. 🔥",
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Benefits title
            Text(
                text = "Tus beneficios:",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            // Benefits Card
            Card(
                shape = RoundedCornerShape(16.dp),
                backgroundColor = Color(0xFFFDD6BD), // Light orange/peach background
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    BenefitItem("Libre de anuncios")
                    BenefitItem("Eventos exclusivos")
                    BenefitItem("Puntos dobles")
                    BenefitItem("Premios exclusivos")
                    BenefitItem("Estadísticas")
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Next charge info
            Text(
                text = "Siguiente cargo: 01/04/25",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
            )
        }
    }
}

@Composable
private fun BenefitItem(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .background(Color.White, RoundedCornerShape(8.dp))
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(Res.drawable.circle_arrow_right),
            contentDescription = "flecha derecha",
            modifier = Modifier.size(24.dp)
        )

        Text(
            text = text,
            fontSize = 16.sp,
            modifier = Modifier
                .weight(1f)
                .padding(start = 12.dp)
        )

        Image(
            painter = painterResource(Res.drawable.check),
            contentDescription = "check",
            modifier = Modifier.size(24.dp)
        )
    }
}