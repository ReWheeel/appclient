package org.app.rewheel.components.buttons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import org.app.rewheel.R
import org.app.rewheel.viewmodels.AuthViewModel

@Composable
fun SocialMediaRow(){
    val authViewModel = AuthViewModel()
    val coroutineScope = rememberCoroutineScope()

    val onGoogleClick: () -> Unit = {
        coroutineScope.launch {
            try {
                authViewModel.googleOauth()
            } catch (e: Exception) {
                println("Error during Google OAuth: ${e.message}")
            }
        }
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        SocialButton(provider = "twitter") {}
        SocialButton(provider = "facebook") {}
        SocialButton(provider = "google") {onGoogleClick()}
    }
}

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