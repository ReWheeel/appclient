package org.app.rewheel.components.friends

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import org.app.rewheel.R
import org.app.rewheel.components.common.UserProfileImage
import org.app.rewheel.models.User
import org.app.rewheel.utils.formatPoints

/** Expects the users sorted by points. */
@Composable
fun Podium(users: List<User>, currentUserId: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.Bottom,
    ) {
        // The first place goes in the middle
        listOf(1, 0, 2).forEach { index ->
            users.getOrNull(index)?.let { PodiumItem(it, position = index + 1, isCurrentUser = it.uuid == currentUserId) }
        }
    }
}

@Composable
private fun PodiumItem(user: User, position: Int, isCurrentUser: Boolean) {
    val isFirst = position == 1
    Column(
        modifier = Modifier
            .width(104.dp)
            .padding(bottom = if (isFirst) 32.dp else 0.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        if (isFirst) {
            Image(painterResource(R.drawable.crown), contentDescription = null, modifier = Modifier.size(32.dp))
        }
        UserProfileImage(
            user.photo,
            size = if (isFirst) 84.dp else 64.dp,
            modifier = Modifier.border(3.dp, MaterialTheme.colorScheme.primary, CircleShape),
        )
        Text("$position", style = MaterialTheme.typography.titleMedium)
        Text(if (isCurrentUser) "Tú" else user.displayName, maxLines = 1, overflow = TextOverflow.Ellipsis)
        Text(
            "${formatPoints(user.points ?: 0)} pts",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
