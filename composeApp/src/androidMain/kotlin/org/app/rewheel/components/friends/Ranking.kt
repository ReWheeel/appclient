package org.app.rewheel.components.friends

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.components.common.UserProfileImage
import org.app.rewheel.models.User

@Composable
fun RankingList(users: List<User>, currentUserId: String?, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFFFFC9AB), shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp))
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            itemsIndexed(users) { index, user ->
                val position = index + 4
                val isCurrentUser = user.uuid == currentUserId
                RankingItem(user = user, position = position, isCurrentUser = isCurrentUser)
            }
        }
    }
}


@Composable
fun RankingItem(user: User, position: Int, isCurrentUser: Boolean) {
    val backgroundColor = if (isCurrentUser) Color(0xFFFF8C42) else Color.White
    val textColor = if (isCurrentUser) Color.White else Color.Black

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .background(backgroundColor, shape = RoundedCornerShape(12.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        UserProfileImage(user, size = 60, onClick = {})
        Spacer(modifier = Modifier.width(12.dp))
        Text(text = "$position. ${user.nickname ?: user.name ?: "Desconocido"}", color = textColor, modifier = Modifier.weight(1f))
        Text(text = "${user.points ?: BigInteger.ZERO} pts", color = textColor, fontWeight = FontWeight.Bold)
    }
}