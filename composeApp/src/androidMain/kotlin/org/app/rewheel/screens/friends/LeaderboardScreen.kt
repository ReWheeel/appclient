package org.app.rewheel.screens.friends

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.crown
import cafe.adriel.voyager.core.screen.Screen
import org.app.rewheel.components.TopBarCustomText
import org.app.rewheel.components.common.LoadScreens
import org.app.rewheel.models.User
import org.app.rewheel.viewmodels.FriendsViewModel
import org.jetbrains.compose.resources.painterResource

import androidx.compose.foundation.lazy.itemsIndexed
import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.components.common.UserProfileImage
import org.app.rewheel.components.friends.Podium
import org.app.rewheel.components.friends.RankingList

class LeaderboardScreen() : Screen {

    @Composable
    override fun Content() {
        val friendsViewModel = remember { FriendsViewModel() }

        LoadScreens(
            loadData = { friendsViewModel.leaderboardFriendship() },
            content = { users ->
                val currentUserId = friendsViewModel.user.value?.uuid
                val sorted = users.sortedByDescending { it.points ?: BigInteger.ZERO }

                val topThree = sorted.take(3)
                val rest = sorted.drop(3)

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.White)
                ) {
                    TopBarCustomText(text = "Tabla de posiciones")
                    Spacer(modifier = Modifier.height(32.dp))
                    Podium(topThree, currentUserId)
                    Spacer(modifier = Modifier.height(24.dp))
                    RankingList(users = rest, currentUserId = currentUserId, modifier = Modifier.weight(1f))
                }
            }
        )
    }
}
