package org.app.rewheel.components.events

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.person
import org.app.rewheel.components.common.UserProfileImage
import org.app.rewheel.models.User
import org.jetbrains.compose.resources.painterResource

@Composable
fun RowParticipants(participants: List<User>, totalParticipants: Int) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
    ) {
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "Participantes",
            tint = Color(0xFFFF8D4E),
            modifier = Modifier.size(20.dp)
        )

        Spacer(modifier = Modifier.width(2.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            participants.take(5).forEach { participant ->
                UserProfileImage(
                    participant,
                    size = 32,
                    onClick = {}
                )
                Spacer(modifier = Modifier.width(4.dp))
            }
        }
        Spacer(modifier = Modifier.width(1.dp))
        Text(
            text = "$totalParticipants participantes",
            fontSize = 14.sp,
            color = Color.DarkGray
        )
    }
}
