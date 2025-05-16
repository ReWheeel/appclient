package org.app.rewheel.components.friends

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.crown
import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.components.common.UserProfileImage
import org.app.rewheel.models.User
import org.jetbrains.compose.resources.painterResource

@Composable
fun Podium(users: List<User>, currentUserId: String?) {
    val first = users.getOrNull(0)
    val second = users.getOrNull(1)
    val third = users.getOrNull(2)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.Bottom
    ) {
        second?.let { PodiumItem(it, position = 2, crown = false, height = 10.dp, currentUserId) }
        first?.let { PodiumItem(it, position = 1, crown = true, height = 50.dp, currentUserId) }
        third?.let { PodiumItem(it, position = 3, crown = false, height = 10.dp, currentUserId) }
    }
}

@Composable
fun PodiumItem(user: User, position: Int, crown: Boolean, height: Dp, currentUserId: String?) {
    val isCurrentUser = user.uuid == currentUserId

    Column(
        modifier = Modifier
            .width(80.dp)
            .padding(top = 8.dp)
            .offset(y = -height),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (crown) {
            Image(
                painter = painterResource(Res.drawable.crown),
                contentDescription = "corona",
                modifier = Modifier.size(24.dp)
            )
        }
        UserProfileImage(user, size = 60, onClick = {})
        Text(text = "$position", fontWeight = FontWeight.Bold)
        Text(text = user.nickname ?: user.name ?: "Desconocido", fontSize = 12.sp)
        Text(text = "${user.points ?: BigInteger.ZERO} pts", fontSize = 12.sp)
        if (isCurrentUser) {
            Text(text = "Tú", fontSize = 10.sp, color = Color(0xFFFF9800))
        }
    }
}