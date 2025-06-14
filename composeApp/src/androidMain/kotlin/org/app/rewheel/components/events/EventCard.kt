package org.app.rewheel.components.events

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import org.app.rewheel.components.common.NetworkImage
import org.app.rewheel.models.Event
import org.app.rewheel.theme.SecondaryColor
import org.app.rewheel.utils.formatEventDate
import org.app.rewheel.utils.formatPoints

@Composable
fun EventCard(event: Event, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = MaterialTheme.shapes.medium,
        shadowElevation = 4.dp,
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp),
    ) {
        NetworkImage(event.image_url, modifier = Modifier.fillMaxSize())
        // Darkens the photo so the text is always readable
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Color.Black.copy(alpha = 0.55f), Color.Black.copy(alpha = 0.75f))))
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                event.name,
                color = SecondaryColor,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Row(verticalAlignment = Alignment.Bottom) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    IconText(Icons.Default.LocationOn, event.place_name ?: "Ubicación por confirmar", Color.White)
                    IconText(Icons.Default.DateRange, formatEventDate(event.start_date), Color.White)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("Pts.", color = Color.White, style = MaterialTheme.typography.bodySmall)
                    Text(formatPoints(event.points), color = SecondaryColor, style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}

@Composable
fun IconText(icon: ImageVector, text: String, color: Color, iconColor: Color = color) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Icon(icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(18.dp))
        Text(text, color = color, style = MaterialTheme.typography.bodyMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}
