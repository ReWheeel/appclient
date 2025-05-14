package org.app.rewheel.components.buttons

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.app.rewheel.R

@Composable
fun SocialButton(
    provider: String,
    onClick: () -> Unit
) {
    val iconResource = when (provider) {
        "twitter" -> R.drawable.twitter
        "facebook" -> R.drawable.facebook
        "google" -> R.drawable.google
        else -> R.drawable.logo
    }

    Button(
        onClick = onClick,
        modifier = Modifier.Companion.size(48.dp),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            backgroundColor = when (provider) {
                "twitter" -> Color.Companion.Black
                "facebook" -> Color(0xFF1877F2)
                "google" -> Color.White
                else -> Color.Companion.Gray
            }
        ),
        contentPadding = PaddingValues(0.dp)
    ) {
        Icon(
            painter = painterResource(id = iconResource),
            contentDescription = null,
            tint = if (provider == "google") Color.Unspecified else Color.White,
            modifier = Modifier.size(24.dp)
        )
    }
}