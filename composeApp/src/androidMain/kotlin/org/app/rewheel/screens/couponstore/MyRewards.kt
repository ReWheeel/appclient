package org.app.rewheel.screens.couponstore

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import cafe.adriel.voyager.core.screen.Screen
import org.app.rewheel.components.TopBar
import org.app.rewheel.components.common.LoadScreens
import org.app.rewheel.components.coupons.EmptyRewardsContent
import org.app.rewheel.components.coupons.RewardsContent
import org.app.rewheel.viewmodels.CouponViewModel
class MyRewards(): Screen {
    @Composable
    override fun Content() {
        val couponViewModel = CouponViewModel()
        val primaryColor = MaterialTheme.colorScheme.primary
        val secondaryColor = MaterialTheme.colorScheme.secondary
        val backgroundColor = MaterialTheme.colorScheme.background
        val surfaceColor = MaterialTheme.colorScheme.surface
        
        LoadScreens(
            loadData = {
                couponViewModel.getMyRewards()
            },
            content = { rewards ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    backgroundColor,
                                    backgroundColor.copy(alpha = 0.95f),
                                    backgroundColor.copy(alpha = 0.9f)
                                )
                            )
                        )
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        TopBar(withBackButton = true)
                        
                        if (rewards.isEmpty()) {
                            EmptyRewardsContent(primaryColor)
                        } else {
                            RewardsContent(rewards, primaryColor, secondaryColor, surfaceColor)
                        }
                    }
                }
            }
        )
    }
    

}