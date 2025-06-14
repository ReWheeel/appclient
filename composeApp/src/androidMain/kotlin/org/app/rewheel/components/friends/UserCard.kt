package org.app.rewheel.components.friends

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import org.app.rewheel.components.common.UserProfileImage
import org.app.rewheel.models.User

@Composable
fun UserCard(user: User, enabled: Boolean, onAdd: () -> Unit) {
    Surface(shape = MaterialTheme.shapes.medium, shadowElevation = 3.dp, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .background(
                    Brush.linearGradient(
                        listOf(MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.surfaceContainerLow)
                    )
                )
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            UserProfileImage(user.photo, size = 44.dp)
            Column(modifier = Modifier.weight(1f)) {
                Text(user.name ?: user.displayName, style = MaterialTheme.typography.titleMedium)
                user.nickname?.let { Text("@$it", color = MaterialTheme.colorScheme.onSurfaceVariant) }
            }
            Button(onClick = onAdd, enabled = enabled) { Text("Agregar") }
        }
    }
}
