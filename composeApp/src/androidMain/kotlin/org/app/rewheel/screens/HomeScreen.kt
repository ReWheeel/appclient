package org.app.rewheel.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import cafe.adriel.voyager.navigator.LocalNavigator
import org.app.rewheel.screens.couponstore.CouponStoreScreen
import org.app.rewheel.R
import org.app.rewheel.components.NavBar
import org.app.rewheel.components.TextButtonWithIcon
import org.app.rewheel.components.TopBar
import org.app.rewheel.components.common.LoadScreens
import org.app.rewheel.components.common.UserProfileImage
import org.app.rewheel.screens.profile.SettingsScreen
import org.app.rewheel.storage.TokenStorage
import org.app.rewheel.viewmodels.HomeViewModel


class HomeScreen(private val initialSelectedTab: Int = 0) : Screen {
    @Composable
    override fun Content() {
        val homeViewModel = remember { HomeViewModel() }
        val navigator = LocalNavigator.current!!
        val primaryColor = androidx.compose.material3.MaterialTheme.colorScheme.primary
        var selectedTab by remember { mutableStateOf(initialSelectedTab) }
        LoadScreens(
            loadData = {
                homeViewModel.fetchUser()
            },
            content = { user ->
                Box(modifier = Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = 72.dp) 
                    ) {
                        TopBar(withBackButton = false)
                        androidx.compose.foundation.rememberScrollState().let { scrollState ->
                            Column(
                                modifier = Modifier
                                    .verticalScroll(scrollState)
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Row {
                                    Text(
                                        text = "¡Bienvenido, ${user.nickname ?: user.name}  !👋",
                                        style = MaterialTheme.typography.h5,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.widthIn(max = 200.dp)
                                    )
                                    Spacer(modifier = Modifier.weight(2f))
                                    UserProfileImage(user = user, size = 50, onClick = {
                                        navigator.push(SettingsScreen())
                                    })
                                }

                                Spacer(
                                    modifier = Modifier
                                        .padding(vertical = 16.dp)
                                )
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp),
                                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    TextButtonWithIcon(
                                        text = "Recompensas",
                                        drawableResId = R.drawable.rewards,
                                        onClick = { navigator.push(CouponStoreScreen()) },
                                        backgroundColor = primaryColor,
                                        modifier = Modifier.weight(1f),
                                        textColor = Color.White,
                                        iconSize = 40.dp,
                                    )
                                    TextButtonWithIcon(
                                        text = "Suscripciones",
                                        drawableResId = R.drawable.subscription,
                                        onClick = { navigator.push(CouponStoreScreen()) },
                                        backgroundColor = Color.White,
                                        modifier = Modifier.weight(1f),
                                        textColor = primaryColor,
                                        iconSize = 40.dp,
                                    )
                                }
                            }
                        }
                    }
                    NavBar(
                        selectedIndex = selectedTab,
                        onItemSelected = { selectedTab = it },
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth()
                    )
                }
            }
        )
    }
}
