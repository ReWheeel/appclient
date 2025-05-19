package org.app.rewheel.components.coupons

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.app.rewheel.R
import org.app.rewheel.components.CouponCard
import org.app.rewheel.models.Reward

@Composable
 fun EmptyRewardsContent(primaryColor: Color) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            val infiniteTransition = rememberInfiniteTransition(label = "giftAnimation")
            val iconSize by infiniteTransition.animateFloat(
                initialValue = 100f,
                targetValue = 110f,
                animationSpec = infiniteRepeatable(
                    animation = tween(1500),
                    repeatMode = RepeatMode.Reverse
                ),
                label = "iconSize"
            )

            Image(
                painter = painterResource(id = R.drawable.cupon),
                contentDescription = "Sin cupones",
                modifier = Modifier.size(iconSize.dp),
                colorFilter = ColorFilter.tint(primaryColor)
            )

            Text(
                text = "No tienes cupones activos",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Medium),
                textAlign = TextAlign.Center,
                color = primaryColor
            )

            Text(
                text = "¡Gana puntos reciclando para obtener cupones exclusivos!",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                color = primaryColor.copy(alpha = 0.7f)
            )
        }
    }
}

@Composable
 fun RewardsContent(rewards: List<Reward>, primaryColor: Color, secondaryColor: Color, surfaceColor: Color) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Header(primaryColor, secondaryColor)
        }

        itemsIndexed(rewards) { index, reward ->
            AnimatedVisibility(
                visible = true,
                enter = fadeIn(animationSpec = tween(durationMillis = 300, delayMillis = index * 100)) +
                        slideInVertically(animationSpec = tween(durationMillis = 300, delayMillis = index * 100)) { it }
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(
                                elevation = 4.dp,
                                shape = RoundedCornerShape(16.dp)
                            )
                            .clip(RoundedCornerShape(16.dp)),
                        colors = CardDefaults.cardColors(containerColor = surfaceColor)
                    ) {
                        CouponCard(
                            reward = reward,
                            onClick = {
                                // Handle coupon click if needed
                            }
                        )
                    }
                }
            }

            if (index < rewards.size - 1) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 32.dp, vertical = 8.dp)
                        .height(1.dp)
                        .background(primaryColor.copy(alpha = 0.2f))
                )
            }
        }
    }
}

@Composable
 fun Header(primaryColor: Color, secondaryColor: Color) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Favorite,
                contentDescription = "Mis Cupones",
                tint = secondaryColor,
                modifier = Modifier.size(32.dp)
            )

            Text(
                text = "Mis Cupones",
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                color = primaryColor
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .padding(top = 48.dp)
                .fillMaxWidth()
                .height(1.dp)
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            primaryColor.copy(alpha = 0.0f),
                            primaryColor.copy(alpha = 0.5f),
                            primaryColor.copy(alpha = 0.5f),
                            primaryColor.copy(alpha = 0.0f)
                        )
                    )
                )
        )
    }
}