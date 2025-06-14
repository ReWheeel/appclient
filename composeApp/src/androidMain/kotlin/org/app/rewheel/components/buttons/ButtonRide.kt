package org.app.rewheel.components.buttons

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.app.rewheel.R
import org.app.rewheel.theme.PrimaryColor

@Composable
fun ButtonRide(isActive: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier, size: Dp = 72.dp) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = if (isActive) PrimaryColor else Color.White,
        shadowElevation = 8.dp,
        modifier = modifier.size(size),
    ) {
        Image(
            painter = painterResource(if (isActive) R.drawable.icon_bicycle_active else R.drawable.icon_bicycle_default),
            contentDescription = if (isActive) "Terminar recorrido" else "Iniciar recorrido",
            modifier = Modifier.padding(size / 5),
        )
    }
}
