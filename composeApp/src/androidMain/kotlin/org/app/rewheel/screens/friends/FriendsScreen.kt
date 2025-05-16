package org.app.rewheel.screens.friends

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Colors
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.leaderboard
import appclient.composeapp.generated.resources.add
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import org.app.rewheel.components.CustomButtonWithIcon
import org.app.rewheel.components.TopBar
import org.app.rewheel.screens.couponstore.CouponStoreScreen
import org.app.rewheel.R
import org.app.rewheel.components.FriendRow
import org.app.rewheel.components.NavBar
import org.app.rewheel.components.common.LoadScreens
import org.app.rewheel.viewmodels.FriendsViewModel
import androidx.compose.runtime.*
import kotlinx.coroutines.launch

class FriendsScreen(private val initialSelectedTab: Int = 3)  : Screen {
    @Composable
    override fun Content() {
        val scope = rememberCoroutineScope()
        val navigator = LocalNavigator.current!!
        var selectedTab by remember { mutableStateOf(initialSelectedTab) }
        var friendsViewModel = remember { FriendsViewModel() }

        LoadScreens(
            loadData = {
                friendsViewModel.fetchUser()
            },
            content = { user ->
                Box(modifier = Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = 72.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                                .fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TopBar(withBackButton = true)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        CustomButtonWithIcon(
                            text = "Nuevo Amigo",
                            drawableResId = R.drawable.add,
                            onClick = { navigator.push(SearchFriendsScreen("Hol")) },
                            backgroundColor = Color(0xFFFF8C42),
                            modifier = Modifier
                                .padding(horizontal = 32.dp)
                                .height(48.dp),
                            textColor = Color.White
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        CustomButtonWithIcon(
                            text = "Tabla de posiciones",
                            drawableResId = R.drawable.leaderboard,
                            onClick = { navigator.push(LeaderboardScreen()) },
                            backgroundColor = Color(0xFFFF8C42),
                            modifier = Modifier
                                .padding(horizontal = 32.dp)
                                .height(48.dp),
                            textColor = Color.White
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Lista de Amigos",
                            style = TextStyle(
                                color = Color.Black,
                                fontWeight = FontWeight.Bold,
                            ),
                            fontSize = 21.sp,
                            modifier = Modifier.padding(horizontal = 32.dp)
                        )
                        Text(
                            text = "Tus amigos actuales",
                            style = TextStyle(
                                color = Color.Gray,
                                fontWeight = FontWeight.Light,
                            ),
                            fontSize = 16.sp,
                            modifier = Modifier.padding(horizontal = 32.dp, vertical = 4.dp)
                        )
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 180.dp)
                                .padding(horizontal = 16.dp)
                        ) {
                            items(friendsViewModel.friends.value) { friendship ->
                                FriendRow(
                                    friendship = friendship,
                                    currentUserUuid = user.uuid,
                                    onAccept = null,
                                    onDelete = {
                                        scope.launch {
                                            friendsViewModel.rejectFriend(friendship.friend.uuid)
                                        }
                                    }
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Solicitudes de Amistad",
                            style = TextStyle(
                                color = Color.Black,
                                fontWeight = FontWeight.Bold,
                            ),
                            fontSize = 21.sp,
                            modifier = Modifier.padding(horizontal = 32.dp)
                        )
                        Text(
                            text = "Personas que quieren ser tus amigos",
                            style = TextStyle(
                                color = Color.Gray,
                                fontWeight = FontWeight.Light,
                            ),
                            fontSize = 16.sp,
                            modifier = Modifier.padding(horizontal = 32.dp, vertical = 4.dp)
                        )
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 180.dp)
                                .padding(horizontal = 16.dp)
                        ) {
                            items(friendsViewModel.pendingFriends.value) { friendship ->
                                FriendRow(
                                    friendship = friendship,
                                    currentUserUuid = user.uuid,
                                    onAccept = {
                                        scope.launch {
                                            friendsViewModel.acceptFriend(friendship.friend.uuid)
                                        }
                                    },
                                    onReject = {
                                        scope.launch {
                                            friendsViewModel.rejectFriend(friendship.friend.uuid)
                                        }
                                    }
                                )
                                Spacer(modifier = Modifier.height(4.dp))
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