package org.app.rewheel.screens.couponstore

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.components.CouponCard
import org.app.rewheel.components.NavBar
import org.app.rewheel.components.FiltersRow
import org.app.rewheel.components.TopBarCustomText
import org.app.rewheel.components.common.LoadScreens
import org.app.rewheel.models.Business
import org.app.rewheel.models.Reward
import org.app.rewheel.viewmodels.CouponViewModel


class CouponStoreScreen() : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.current
        var selectedTab by remember { mutableStateOf(0) }
        val couponViewModel = CouponViewModel()
        LoadScreens(
            loadData = {
                couponViewModel.getAllRewards()
            },
            content = {
                rewards->
                LazyColumn ()
                {
                    item{
                        TopBarCustomText(text = "Tienda de cupones")
                        Spacer(modifier = Modifier.height(32.dp))
                    }
                    item{
                        Text(
                            text = "Filtros:",
                            fontWeight = FontWeight.Companion.Bold,
                            fontSize = 22.sp,
                            modifier = Modifier.Companion.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                        FiltersRow()
                        Spacer(modifier = Modifier.height(32.dp))
                        Text(
                            text = "Cupones disponibles:",
                            fontWeight = FontWeight.Companion.Bold,
                            fontSize = 22.sp,
                            modifier = Modifier.Companion.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                    items(rewards) {
                        reward ->
                        CouponCard(
                            reward = reward,
                            onClick = {
                                navigator?.push(CouponDetailScreen(
                                    rewardUuid = reward.uuid,
                                ))
                            }
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                    item{
                        Spacer(modifier = Modifier.Companion.height(56.dp))
                        NavBar(
                            selectedIndex = selectedTab,
                            onItemSelected = { selectedTab = it },
                            modifier = Modifier.alpha(1f)
                        )
                    }

                }

            }
        )
    }
}