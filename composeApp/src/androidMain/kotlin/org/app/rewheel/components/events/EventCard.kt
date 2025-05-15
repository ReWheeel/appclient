package org.app.rewheel.components.events

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import appclient.composeapp.generated.resources.Res
import org.app.rewheel.models.Event
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource
import org.app.rewheel.R
import org.app.rewheel.components.buttons.IconText
import org.app.rewheel.components.common.OtherImageAsync
import org.app.rewheel.utils.ConvertDateUtil

/**
 * Componente reutilizable de tarjeta de evento
 * Este componente puede ser utilizado de forma independiente
 * en cualquier parte de tu aplicación.
 */


@OptIn(ExperimentalResourceApi::class)
@Composable
fun EventCard(
    event: Event,
    onClick: () -> Unit
) {
    val convertDateUtil = ConvertDateUtil()
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .clickable(onClick = onClick),
        elevation = 4.dp,
        shape = RoundedCornerShape(12.dp)
    ) {
        Box {
            OtherImageAsync(
                url = event.image_url ?: "",
                modifier = Modifier.fillMaxSize(),
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.4f))
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = event.name,
                    color = Color(0xFFFF8D4E),
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Column(
                        modifier = Modifier.weight(0.8f)
                    ) {
                        IconText(
                            icon = Icons.Default.LocationOn,
                            text = event.place_name ?: "Ubicación no disponible"
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        IconText(
                            icon = Icons.Default.DateRange,
                            text = convertDateUtil.formatToFullDateWithNameAndTime(event.start_date ?: "")
                        )
                    }

                    Column(
                        horizontalAlignment = Alignment.End,
                        modifier = Modifier.weight(0.1f)
                    ) {
                        IconText(
                            text = "Pts.",
                            fontSize = 12.sp,
                            textColor = Color.White,
                            modifier = Modifier.fillMaxWidth()
                        )
                        IconText(
                            text = event.points.toString(),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            textColor = Color(0xFFFF8D4E),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}
