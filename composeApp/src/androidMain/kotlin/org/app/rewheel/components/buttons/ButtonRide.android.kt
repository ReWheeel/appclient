package org.app.rewheel.components.buttons

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import org.app.rewheel.R

@Composable
actual fun ButtonRide(is_active: Boolean, onClick: () -> Unit, modifier: Modifier) {
    Button(
        onClick = onClick,
        modifier = modifier
            .padding(56.dp)
            .size(104.dp)
            .clip(CircleShape)
            .background(
                if (is_active)
                    Color(0xFFF5853F)
                else
                    Color.White
            ),
        colors = ButtonDefaults.buttonColors(
            backgroundColor = if (is_active) Color(0xFFF5853F) else Color.White,
            contentColor = if (is_active) Color.White else Color(0xFFF5853F)
        )
    ) {
        val imageRes = if (is_active) {
            painterResource(id = R.drawable.icon_bicycle_active)
        } else {
            painterResource(id = R.drawable.icon_bicycle_default)
        }
        Image(
            painter = imageRes,
            contentDescription = null,
            modifier = Modifier.fillMaxSize()
        )
    }
}

