package org.app.rewheel.components.coupons

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import org.app.rewheel.components.common.NetworkImage
import org.app.rewheel.models.Reward
import org.app.rewheel.utils.formatPoints

@Composable
fun CouponCard(reward: Reward, modifier: Modifier = Modifier, onClick: (() -> Unit)? = null) {
    Surface(
        shape = TicketShape(16.dp),
        shadowElevation = 6.dp,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        modifier = modifier
            .fillMaxWidth()
            .height(128.dp)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            NetworkImage(
                reward.image_url,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(start = 20.dp, top = 12.dp, bottom = 12.dp, end = 12.dp)
                    .clip(MaterialTheme.shapes.small),
            )
            DashedLine()
            Column(modifier = Modifier.weight(2f).padding(horizontal = 16.dp)) {
                Text(
                    reward.business?.name.orEmpty(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    reward.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text("${formatPoints(reward.points)} puntos", style = MaterialTheme.typography.titleLarge)
            }
        }
    }
}

@Composable
private fun DashedLine() {
    val color = MaterialTheme.colorScheme.outline
    Canvas(modifier = Modifier.fillMaxHeight().width(1.dp).padding(vertical = 12.dp)) {
        drawLine(
            color = color,
            start = Offset.Zero,
            end = Offset(0f, size.height),
            strokeWidth = 2.dp.toPx(),
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(6.dp.toPx(), 4.dp.toPx())),
        )
    }
}
