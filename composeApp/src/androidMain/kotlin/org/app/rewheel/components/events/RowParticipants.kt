package org.app.rewheel.components.events

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import org.app.rewheel.components.common.UserProfileImage
import org.app.rewheel.models.User

private const val MAX_PHOTOS = 5

@Composable
fun RowParticipants(participants: List<User>) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Icon(Icons.Default.Person, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        // Overlapped photos, like a group
        Row(horizontalArrangement = Arrangement.spacedBy((-10).dp)) {
            participants.take(MAX_PHOTOS).forEach { UserProfileImage(it.photo, size = 32.dp) }
        }
        Text(
            when (participants.size) {
                0 -> "Sé la primera persona en unirte"
                1 -> "1 participante"
                else -> "${participants.size} participantes"
            },
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
