package org.app.rewheel.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import org.app.rewheel.components.common.UserProfileImage
import org.app.rewheel.models.Friendship
import org.app.rewheel.screens.profile.SettingsScreen


@Composable
fun FriendRow(
    friendship: Friendship,
    currentUserUuid: String,
    modifier: Modifier = Modifier,
    onAccept: (() -> Unit)? = null,
    onReject: (() -> Unit)? = null,
    onDelete: (() -> Unit)? = null
) {
    val friendToShow = if (friendship.user.uuid == currentUserUuid) friendship.friend else friendship.user

    Row(
        modifier = modifier
            .padding(start = 32.dp, end = 32.dp, top = 32.dp, bottom = 16.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        UserProfileImage( user = friendToShow, size = 50, onClick = { })
        Text(
            text = friendToShow?.name ?: "Desconocido",
            style = MaterialTheme.typography.body1,
            modifier = Modifier
                .padding(start = 16.dp)
                .weight(1f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            when {
                onAccept != null && onReject != null -> {
                    IconButton(onClick = onAccept, modifier = Modifier.size(32.dp)) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            tint = Color.Green,
                            contentDescription = "Aceptar solicitud",
                            modifier = Modifier.size(32.dp)
                        )
                    }
                    IconButton(onClick = onReject, modifier = Modifier.size(32.dp)) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            tint = Color.Red,
                            contentDescription = "Rechazar solicitud",
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }

                onDelete != null -> {
                    IconButton(onClick = onDelete, modifier = Modifier.size(32.dp)) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            tint = Color.Red,
                            contentDescription = "Eliminar amigo",
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }
            }
        }
    }

    Divider(
        color = Color.LightGray,
        thickness = 1.dp,
        modifier = Modifier.padding(horizontal = 32.dp)
    )
}