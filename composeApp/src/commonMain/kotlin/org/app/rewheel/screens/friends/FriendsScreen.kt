package org.app.rewheel.screens.friends

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.TextStyle

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.leaderboard
import appclient.composeapp.generated.resources.add
import appclient.composeapp.generated.resources.cupon
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import org.app.rewheel.components.CustomButtonWithIcon
import org.app.rewheel.components.SearchRequestRow
import org.app.rewheel.components.FriendsRow
import org.app.rewheel.components.TopBar
import org.app.rewheel.screens.couponstore.CouponStoreScreen


object FriendsScreen : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.current!!
        LazyColumn() {
            item {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TopBar()
                }
                Spacer(modifier = Modifier.height(16.dp))
                CustomButtonWithIcon(
                    text = "Nuevo Amigo",
                    drawableResId = Res.drawable.add,
                    onClick = { navigator.push(SearchFriendsScreen("Hol"))},
                    backgroundColor = Color(0xFFFF8C42),
                    modifier = Modifier
                        .padding(horizontal = 32.dp)
                        .height(64.dp),
                    textColor = Color.White
                )
                CustomButtonWithIcon(
                    text = "Tabla de posiciones",
                    drawableResId = Res.drawable.leaderboard,
                    onClick = { navigator.push(LeaderboardScreen) },
                    backgroundColor = Color(0xFFFF8C42),
                    modifier = Modifier
                        .padding(horizontal = 32.dp),
                    textColor = Color.White
                )
                val navigator = LocalNavigator.current!!
                CustomButtonWithIcon(
                    text = "Tabla de posiciones",
                    drawableResId = Res.drawable.cupon,
                    onClick = { navigator.push(CouponStoreScreen) },
                    backgroundColor = Color(0xFFFF8C42),
                    modifier = Modifier
                        .padding(horizontal = 32.dp),
                    textColor = Color.White
                )
                Spacer(modifier = Modifier.height(21.dp))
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
                    modifier = Modifier.padding(horizontal = 32.dp, vertical = 8.dp)
                )
                FriendsRow()
                FriendsRow()
                Spacer(modifier = Modifier.height(21.dp))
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
                    modifier = Modifier.padding(horizontal = 32.dp, vertical = 8.dp)
                )
                SearchRequestRow()
                SearchRequestRow()
            }

        }
    }
}