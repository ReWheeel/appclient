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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.default
import appclient.composeapp.generated.resources.crown
import cafe.adriel.voyager.core.screen.Screen
import org.app.rewheel.components.TopBarCustomText
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

data class UserRanking(
    val position: Int,
    val name: String,
    val points: Int,
    val drawableResId: DrawableResource,
    val isCurrentUser: Boolean = false
)

object LeaderboardScreen : Screen {
    @Composable
    override fun Content() {
        val allUsers = listOf(
            UserRanking(1, "Pistahso", 43, Res.drawable.default),
            UserRanking(2, "P4nque", 40, Res.drawable.default),
            UserRanking(3, "Mataviejitas", 38, Res.drawable.default),
            UserRanking(4, "ElCardona", 36, Res.drawable.default),
            UserRanking(5, "ElC4rdonacuenta2", 35, Res.drawable.default),
            UserRanking(6, "Yo", 34, Res.drawable.default, isCurrentUser = true),
            UserRanking(7, "Chica1", 33, Res.drawable.default),
            UserRanking(8, "Chico1", 32, Res.drawable.default),
            UserRanking(9, "Chica2", 31, Res.drawable.default),
            UserRanking(10, "Chica3", 30, Res.drawable.default),
            UserRanking(11, "Chica3", 30, Res.drawable.default),
            UserRanking(12, "Chica3", 30, Res.drawable.default),
            UserRanking(13, "Chica3", 30, Res.drawable.default),
            UserRanking(14, "Chica3", 30, Res.drawable.default),
        )
        val topThree = allUsers.take(3)
        val rest = allUsers.drop(3)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
        ) {
            TopBarCustomText(text = "Tabla de posiciones")
            Spacer(modifier = Modifier.height(32.dp))
            Podium(topThree = topThree)
            Spacer(modifier = Modifier.height(24.dp))
            RankingList(users = rest, modifier = Modifier.weight(1f))
        }
    }


    @Composable
    fun Podium(topThree: List<UserRanking>) {
        val first = topThree.firstOrNull { it.position == 1 }
        val second = topThree.firstOrNull { it.position == 2 }
        val third = topThree.firstOrNull { it.position == 3 }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.Bottom
        ) {
            if (second != null) {
                PodiumItem(user = second, crown = false, height = 10.dp)
            }
            if (first != null) {
                PodiumItem(user = first, crown = true, height = 50.dp)
            }
            if (third != null) {
                PodiumItem(user = third, crown = false, height = 10.dp)
            }
        }
    }

    @Composable
    fun PodiumItem(user: UserRanking, crown: Boolean, height: Dp) {
        Column(
            modifier = Modifier
                .width(80.dp)
                .padding(top = 8.dp)
                .offset(y = -height),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            if (crown) {
                Image(
                    painter = painterResource(Res.drawable.crown),
                    contentDescription = "corona",
                    modifier = Modifier.size(24.dp)
                )
            }
            Image(
                painter = painterResource(user.drawableResId),
                contentDescription = null,
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .border(2.dp, Color(0xFFFF9800), CircleShape)
            )
            Text(text = "${user.position}", fontWeight = FontWeight.Bold)
            Text(text = user.name, fontSize = 12.sp)
            Text(text = "${user.points} pts", fontSize = 12.sp)
        }
    }

    @Composable
    fun RankingList(users: List<UserRanking>, modifier: Modifier = Modifier) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .background(Color(0xFFFFC9AB), shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp))
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                items(items = users, key = { it.position }) { user ->
                    RankingItem(user)
                }
            }
        }
    }//commit para que cargue la fokin rama

    @Composable
    fun RankingItem(user: UserRanking) {
        val backgroundColor = if (user.isCurrentUser) Color(0xFFFF8C42) else Color.White
        val textColor = if (user.isCurrentUser) Color.White else Color.Black

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
                .background(backgroundColor, shape = RoundedCornerShape(12.dp))
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(user.drawableResId),
                contentDescription = null,
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(text = "${user.position}. ${user.name}", color = textColor, modifier = Modifier.weight(1f))
            Text(text = "${user.points} pts", color = textColor, fontWeight = FontWeight.Bold)
        }
    }
}