package org.app.rewheel.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import org.app.rewheel.R

private const val SPLASH_MS = 1200L

@Composable
fun SplashContent(onFinished: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(SPLASH_MS)
        onFinished()
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    0f to Color(0xFFF5853F),
                    0.57f to Color(0xFFF97527),
                    0.69f to Color(0xFFFF6D18),
                    1f to Color(0xFFFF5C02),
                )
            )
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Image(painterResource(R.drawable.rw), contentDescription = "ReWheel", modifier = Modifier.fillMaxWidth(0.8f))
        Text(
            text = "Convierte cada kilómetro\nen una recompensa",
            color = Color.White,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 24.dp, bottom = 72.dp),
        )
        Image(painterResource(R.drawable.bike), contentDescription = null, modifier = Modifier.size(120.dp))
    }
}
