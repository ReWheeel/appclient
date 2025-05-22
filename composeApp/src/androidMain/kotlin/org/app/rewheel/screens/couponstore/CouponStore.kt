package org.app.rewheel.screens.couponstore

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material.Text
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.components.CouponCard
import org.app.rewheel.components.NavBar
import org.app.rewheel.components.FiltersRow
import org.app.rewheel.components.TopBar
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
        val primaryColor = androidx.compose.material3.MaterialTheme.colorScheme.primary

        LoadScreens(
            loadData = {
                couponViewModel.getFilterRewardsForUser()
            },
            content = { rewards ->
                var selectedCategory by remember { mutableStateOf("Todos") }
                val categories = listOf("Todos", "Alimentos", "Tecnología", "Hogar", "Salud")
                val user = couponViewModel._currentUser.value
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp)
                    ) {
                        TopBar(withBackButton = true)
                        Spacer(modifier = Modifier.height(32.dp))
                        Text(
                            text = "Tienda de cupones",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Mis puntos para canjear: ${user?.points ?: 0}",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = primaryColor,
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                        Spacer(modifier = Modifier.height(32.dp))

                        Text(
                            text = "Filtros:",
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                        LazyRow(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(categories) { category ->
                                val isSelected = category == selectedCategory

                                Button (
                                    onClick = { selectedCategory = category },

                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (isSelected) primaryColor else Color.LightGray,
                                        contentColor = if (isSelected) Color.White else Color.Black
                                    ),
                                    shape = RoundedCornerShape(20.dp),
                                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
                                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp)
                                ) {
                                    Text(text = category, fontSize = 14.sp, color = Color.White)
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(32.dp))
                        Text(
                            text = "Cupones disponibles:",
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 16.dp)
                    ) {
                        items(rewards) { reward ->
                            CouponCard(
                                reward = reward,
                                onClick = {
                                    navigator?.push(
                                        CouponDetailScreen(rewardUuid = reward.uuid)
                                    )
                                }
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                        }
                    }
                    NavBar(
                        selectedIndex = selectedTab,
                        onItemSelected = { selectedTab = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .alpha(1f)
                    )
                }
            }
        )


    }
}