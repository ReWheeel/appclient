package org.app.rewheel.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun InfoRow(
    label: String,
    value: String,
    labelColor: Color = MaterialTheme.colors.onSurface,
    valueColor: Color = MaterialTheme.colors.onSurface
) {
    Row(modifier = Modifier.padding(vertical = 4.dp)) {
        Text(
            text = "$label: ",
            style = MaterialTheme.typography.body2.copy(
                fontWeight = FontWeight.Bold,
                color = labelColor
            )
        )
        Text(
            text = value,
            style = MaterialTheme.typography.body2.copy(
                color = valueColor
            )
        )
    }
}