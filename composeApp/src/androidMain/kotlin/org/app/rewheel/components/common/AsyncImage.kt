package org.app.rewheel.components.common

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import org.app.rewheel.R

/** [photo] can be a URL or the Uri of an image picked from the gallery. */
@Composable
fun UserProfileImage(photo: Any?, size: Dp, modifier: Modifier = Modifier, onClick: (() -> Unit)? = null) {
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current).data(photo).crossfade(true).build(),
        contentDescription = "Foto de perfil",
        contentScale = ContentScale.Crop,
        placeholder = painterResource(R.drawable.default_user),
        error = painterResource(R.drawable.default_user),
        fallback = painterResource(R.drawable.default_user),
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier),
    )
}

@Composable
fun NetworkImage(url: String?, modifier: Modifier = Modifier) {
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current).data(url).crossfade(true).build(),
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = modifier.background(MaterialTheme.colorScheme.primaryContainer),
    )
}
