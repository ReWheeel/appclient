package org.app.rewheel.components.friends

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.app.rewheel.components.common.UserProfileImage
import org.app.rewheel.models.User
import org.app.rewheel.utils.formatPoints

/** List that continues after the podium, so it starts at the fourth place. */
@Composable
fun RankingList(users: List<User>, currentUserId: String, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.primaryContainer,
                RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp),
            ),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        itemsIndexed(users, key = { _, user -> user.uuid }) { index, user ->
            RankingItem(user, position = index + 4, isCurrentUser = user.uuid == currentUserId)
        }
    }
}

@Composable
private fun RankingItem(user: User, position: Int, isCurrentUser: Boolean) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = if (isCurrentUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            UserProfileImage(user.photo, size = 48.dp)
            Text("$position. ${if (isCurrentUser) "Tú" else user.displayName}", modifier = Modifier.weight(1f))
            Text("${formatPoints(user.points ?: 0)} pts", fontWeight = FontWeight.Bold)
        }
    }
}
