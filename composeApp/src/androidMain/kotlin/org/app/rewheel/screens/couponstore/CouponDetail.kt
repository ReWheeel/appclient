package org.app.rewheel.screens.couponstore

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.AlertDialog

import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.runtime.Composable

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.default
import cafe.adriel.voyager.core.screen.Screen
import org.app.rewheel.components.CustomButton
import org.app.rewheel.components.InfoRow
import org.app.rewheel.components.TopBarCustomText
import org.app.rewheel.components.common.LoadScreens
import org.app.rewheel.components.common.OtherImageAsync
import org.app.rewheel.models.Business
import org.app.rewheel.models.Reward
import org.app.rewheel.theme.PrimaryColor
import org.app.rewheel.viewmodels.CouponViewModel
import org.jetbrains.compose.resources.painterResource

class CouponDetailScreen(private val rewardUuid: String) : Screen {
    @Composable
    override fun Content() {
        val showDialog = remember { mutableStateOf(false) }
        val rewardUUID = remember { mutableStateOf<String?>(rewardUuid) }
        val bgGradient = Brush.linearGradient(
            0.0f to Color(0xFFFF5C02),
            500.0f to Color(0xFFF5853F),
            start = Offset.Zero,
            end = Offset.Infinite,
        )
        val primaryColor = androidx.compose.material3.MaterialTheme.colorScheme.primary

        val couponViewModel = CouponViewModel()

        LoadScreens(
            loadData = {
                couponViewModel.getRewardByUUID(rewardUUID.value ?:"")
            },
            content = { reward ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFFF5F5F5))
                ) {
                    TopBarCustomText(text = "Detalles del cupón")
                    Column(
                        modifier = Modifier.padding(horizontal = 32.dp, vertical = 24.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(300.dp)
                                .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                                .background(bgGradient),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                OtherImageAsync(
                                    reward?.image_url ?: "",
                                    modifier = Modifier.fillMaxSize()
                                        .padding(16.dp)
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = reward.title.uppercase(),
                                    style = MaterialTheme.typography.h6.copy(
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                                Spacer(modifier = Modifier.height(21.dp))

                            }
                        }
                        Card(
                            shape = RoundedCornerShape(24.dp),
                            modifier = Modifier
                                .offset(y = (-40).dp)
                                .fillMaxWidth(),
                            elevation = 8.dp,
                            ) {
                            Column(
                                modifier = Modifier
                                    .background(Color.White)
                                    .padding(24.dp)
                            ) {
                                Text(
                                    text = "Cupón de ${reward?.business?.name ?: ""}",
                                    style = MaterialTheme.typography.h5.copy(fontWeight = FontWeight.Bold),
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = reward.description,
                                    style = MaterialTheme.typography.body1,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(16.dp))


                                InfoRow(
                                    label = "Puntos necesarios",
                                    value = "${reward.points}",
                                    labelColor = PrimaryColor,
                                    valueColor = PrimaryColor
                                )
                                reward?.business?.let { business ->
                                    InfoRow(label = "Ubicación", value = business.location ?: "")
                                    InfoRow(label = "Contacto", value = business.phone ?: "")
                                    InfoRow(label = "Sitio web", value = business.website ?: "")
                                }


                                Spacer(modifier = Modifier.height(16.dp))

                                Text(
                                    text = "Expira: 30 Ago 2025",
                                    style = MaterialTheme.typography.body2.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Gray
                                    )
                                )

                                Spacer(modifier = Modifier.height(24.dp))

                                CustomButton(
                                    text = "Reclamar cupón",
                                    onClick = { showDialog.value = true },
                                    backgroundColor = Color(0xFFFF8C42),
                                    enabled = true,
                                    textColor = Color.White,
                                )
                                if (showDialog.value) {
                                    AlertDialog(
                                        onDismissRequest = { showDialog.value = false },
                                        title = {
                                            Text(
                                                text = "¿Estás seguro?",
                                                style = MaterialTheme.typography.h6.copy(fontWeight = FontWeight.Bold)
                                            )
                                        },
                                        text = {
                                            Text("Esta acción es irreversible. ¿Deseas reclamar este cupón ahora?")
                                        },
                                        confirmButton = {
                                            TextButton(onClick = {
                                                showDialog.value = false
                                                // lógica del back para el cupon
                                            }) {
                                                Text("Reclamar", color = Color(0xFF367345))
                                            }
                                        },
                                        dismissButton = {
                                            TextButton(onClick = {
                                                showDialog.value = false
                                            }) {
                                                Text("Cancelar", color = Color.Red)
                                            }
                                        },
                                        shape = RoundedCornerShape(16.dp),
                                        backgroundColor = Color.White,
                                    )
                                }
                            }
                        }
                    }
                }
            }
        )
    }
}
