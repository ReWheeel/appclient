package org.app.rewheel.screens.couponstore

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen
import org.app.rewheel.R
import org.app.rewheel.components.bars.TopBar
import org.app.rewheel.components.common.EmptyMessage
import org.app.rewheel.components.common.StateContent
import org.app.rewheel.components.coupons.CouponCard
import org.app.rewheel.data.AppContainer
import org.app.rewheel.models.Reward
import org.app.rewheel.state.LoadScreenModel

class MyRewardsScreenModel : LoadScreenModel<List<Reward>>() {
    override suspend fun fetch() = AppContainer.rewards.getRedeemed(AppContainer.users.me().uuid)
}

class MyRewards : Screen {
    @Composable
    override fun Content() {
        val model = rememberScreenModel { MyRewardsScreenModel() }

        Column(modifier = Modifier.fillMaxSize()) {
            TopBar(title = "Mis cupones")
            StateContent(model) { rewards ->
                if (rewards.isEmpty()) {
                    EmptyMessage(
                        "Aún no tienes cupones",
                        "Suma puntos en tus recorridos y canjéalos en la tienda.",
                        icon = R.drawable.coupons,
                    )
                }
                LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    items(rewards) { CouponCard(it) }
                }
            }
        }
    }
}
