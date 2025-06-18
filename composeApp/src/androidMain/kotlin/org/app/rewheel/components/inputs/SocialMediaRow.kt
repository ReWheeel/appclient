package org.app.rewheel.components.inputs

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import org.app.rewheel.R
import org.app.rewheel.components.common.MessageDialog

/** Social login needs an OAuth client for each network, so for now it only informs the user. */
@Composable
fun SocialMediaRow(label: String) {
    var showNotice by remember { mutableStateOf(false) }
    if (showNotice) {
        MessageDialog(
            title = "No disponible",
            message = "El acceso con redes sociales todavía no está disponible. Usa tu correo y contraseña.",
            onDismiss = { showNotice = false },
        )
    }
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            HorizontalDivider(modifier = Modifier.weight(1f))
            Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant)
            HorizontalDivider(modifier = Modifier.weight(1f))
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterHorizontally),
        ) {
            SocialButton(R.drawable.twitter, "X", Color.Black, tint = Color.White) { showNotice = true }
            SocialButton(R.drawable.facebook, "Facebook", Color(0xFF1877F2), tint = Color.White) { showNotice = true }
            SocialButton(R.drawable.google, "Google", Color.White) { showNotice = true }
        }
    }
}

@Composable
private fun SocialButton(
    @DrawableRes icon: Int,
    name: String,
    color: Color,
    tint: Color = Color.Unspecified,
    onClick: () -> Unit,
) {
    Surface(onClick = onClick, shape = CircleShape, color = color, shadowElevation = 2.dp, modifier = Modifier.size(48.dp)) {
        Icon(painterResource(icon), contentDescription = name, tint = tint, modifier = Modifier.padding(12.dp))
    }
}
