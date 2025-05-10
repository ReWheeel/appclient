package org.app.rewheel.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
//import org.app.rewheel.screens.SocialLoginButton
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
fun CustomButton(
    text: String,
    onClick: () -> Unit,
    backgroundColor: Color,
    enabled: Boolean = true,
    textColor: Color = Color.White,
    fontSize: Int = 16,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(backgroundColor = backgroundColor),
        enabled = enabled
    ) {
        Text(
            text = text,
            color = textColor,
            fontSize = fontSize.sp
        )
    }
}
@Composable
fun CustomButtonWithIcon(
    text: String,
    drawableResId: DrawableResource,
    onClick: () -> Unit,
    backgroundColor: Color,
    enabled: Boolean = true,
    textColor: Color = Color.White,
    fontSize: Int = 16,
    iconSize: Dp = 24.dp,
    iconTint: Color? = null,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(backgroundColor = backgroundColor),
        enabled = enabled
    ) {
        Text(
            text = text,
            color = textColor,
            fontSize = fontSize.sp
        )
        Spacer(modifier = Modifier.width(12.dp))
        Image(
            painter = painterResource(drawableResId),
            contentDescription = null,
            modifier = Modifier
                            .size(iconSize),
            colorFilter = iconTint?.let { ColorFilter.tint(it) }
        )
    }
}

@Composable
fun SocialMediaRow(){
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        SocialLoginButton(provider = "twitter") {}
        SocialLoginButton(provider = "instagram") {}
        SocialLoginButton(provider = "facebook") {}
        SocialLoginButton(provider = "google") {}
    }
}

@Composable
fun SocialLoginButton(
    provider: String,
    onClick: () -> Unit
) {
    val iconText = when (provider) {
        "twitter" -> "𝕏"
        "instagram" -> "📸"
        "facebook" -> "f"
        "google" -> "G"
        else -> "?"
    }

    Button(
        onClick = onClick,
        modifier = Modifier.size(48.dp),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            backgroundColor = when (provider) {
                "twitter" -> Color.Black
                "instagram" -> Color(0xFFE1306C)
                "facebook" -> Color(0xFF1877F2)
                "google" -> Color.White
                else -> Color.Gray

            }
        ),
        contentPadding = PaddingValues(0.dp)
    ) {
        Text(
            text = iconText,
            color = if (provider == "google") Color.Black else Color.White,
            fontSize = 18.sp
        )
    }
}
