package org.app.rewheel.components.common

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import org.app.rewheel.R
import org.app.rewheel.models.User

@Composable
fun UserProfileImage(user: User, size: Int, onClick: () -> Unit) {
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data(user.photo)
            .crossfade(true)
            .error(R.drawable.default_user)
            .placeholder(R.drawable.default_user)
            .build(),
        contentDescription = "Imagen de usuario",
        modifier = Modifier
            .size(size.dp)
            .clip(CircleShape)
            .clickable(onClick = onClick)
    )
}

@Composable
fun OtherImageAsync(
    url: String,
    modifier: Modifier = Modifier
) {
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data(url)
            .crossfade(true)
            .build()
        ,
        contentDescription = "Otra imagen",
        contentScale = ContentScale.Crop,
        modifier = modifier
            .background(Color.Gray)
            .fillMaxSize()
    )
}
