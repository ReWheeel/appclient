package org.app.rewheel.components.common

import androidx.compose.foundation.Image
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import org.app.rewheel.R

/** The logo is black, so on a dark background it is painted with the text color. */
@Composable
fun Logo(modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    Image(
        painter = painterResource(R.drawable.logo),
        contentDescription = "ReWheel",
        contentScale = ContentScale.Fit,
        colorFilter = if (colors.background.luminance() < 0.5f) ColorFilter.tint(colors.onBackground) else null,
        modifier = modifier,
    )
}
