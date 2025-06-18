package org.app.rewheel.screens.couponstore

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.app.rewheel.R
import org.app.rewheel.components.bars.NavBar
import org.app.rewheel.components.bars.NavTab
import org.app.rewheel.components.bars.TopBar
import org.app.rewheel.components.common.EmptyMessage
import org.app.rewheel.components.common.StateContent
import org.app.rewheel.components.coupons.CouponCard
import org.app.rewheel.data.AppContainer
import org.app.rewheel.models.Reward
import org.app.rewheel.state.LoadScreenModel
import org.app.rewheel.utils.formatPoints

data class CouponStoreData(val points: Long, val rewards: List<Reward>)

class CouponStoreScreenModel : LoadScreenModel<CouponStoreData>() {
    override suspend fun fetch(): CouponStoreData {
        val me = AppContainer.users.me()
        return CouponStoreData(me.points ?: 0, AppContainer.rewards.getAvailable(me.uuid).sortedBy { it.points })
    }
}

class CouponStoreScreen : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val model = rememberScreenModel { CouponStoreScreenModel() }
        // null means all of them
        var category by rememberSaveable { mutableStateOf<String?>(null) }

        Column(modifier = Modifier.fillMaxSize()) {
            TopBar()
            StateContent(model, modifier = Modifier.weight(1f)) { store ->
                val categories = store.rewards.mapNotNull { it.business?.category }.distinct().sorted()
                val rewards = store.rewards.filter { category == null || it.business?.category == category }
                LazyColumn(
                    contentPadding = PaddingValues(vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    item {
                        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                            Text("Tienda de cupones", style = MaterialTheme.typography.headlineSmall)
                            Text(
                                "Mis puntos para canjear: ${formatPoints(store.points)}",
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Medium,
                            )
                        }
                    }
                    item { CategoryFilter(categories, category, onSelect = { category = it }) }
                    if (rewards.isEmpty()) {
                        item { EmptyMessage("No hay cupones", "Ya canjeaste todos los de esta categoría.", icon = R.drawable.coupons) }
                    }
                    items(rewards, key = { it.uuid }) { reward ->
                        CouponCard(
                            reward,
                            modifier = Modifier.padding(horizontal = 16.dp),
                            onClick = { navigator.push(CouponDetailScreen(reward.uuid)) },
                        )
                    }
                }
            }
            NavBar(NavTab.HOME)
        }
    }
}

@Composable
private fun CategoryFilter(categories: List<String>, selected: String?, onSelect: (String?) -> Unit) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(listOf(null) + categories) { category ->
            FilterChip(
                selected = category == selected,
                onClick = { onSelect(category) },
                label = { Text(category ?: "Todos") },
                shape = RoundedCornerShape(20.dp),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    selectedLabelColor = Color.White,
                ),
            )
        }
    }
}
