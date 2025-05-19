package org.app.rewheel.screens.couponstore

import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.screen.Screen
import org.app.rewheel.components.common.LoadScreens
import org.app.rewheel.viewmodels.CouponViewModel

class MyRewards(): Screen {
    @Composable
    override fun Content() {
        val couponViewModel = CouponViewModel()
        val primaryColor = androidx.compose.material3.MaterialTheme.colorScheme.primary
        LoadScreens(
            loadData = {
//                couponViewModel.getMyTransactionByUUID()
            },
            content = { rewards ->

            }
        )
    }
}