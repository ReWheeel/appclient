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
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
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
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import kotlinx.coroutines.launch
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
        val isLoading = remember { mutableStateOf(false) }
        val errorMessage = remember { mutableStateOf<String?>(null) }
        val rewardUUID = remember { mutableStateOf<String?>(rewardUuid) }
        val hasEnoughPoints = remember { mutableStateOf(false) }
        val pointsDifference = remember { mutableStateOf(0L) }
        val navigator = LocalNavigator.currentOrThrow
        val coroutineScope = rememberCoroutineScope()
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
                val result = couponViewModel.getRewardByUUID(rewardUUID.value ?: "")
                // Check if user has enough points after loading reward
                hasEnoughPoints.value = couponViewModel.hasEnoughPoints()
                pointsDifference.value = couponViewModel.getPointsDifference()
                result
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
                                
                                val userPoints = couponViewModel._currentUser.value?.points ?: 0
                                InfoRow(
                                    label = "Tus puntos",
                                    value = "$userPoints",
                                    labelColor = if (hasEnoughPoints.value) PrimaryColor else Color.Red,
                                    valueColor = if (hasEnoughPoints.value) PrimaryColor else Color.Red
                                )
                                
                                reward?.business?.let { business ->
                                    InfoRow(label = "Ubicación", value = business.location ?: "")
                                    InfoRow(label = "Contacto", value = business.phone ?: "")
                                    InfoRow(label = "Sitio web", value = business.website ?: "")
                                }

                                Spacer(modifier = Modifier.height(16.dp))

                                // Show warning if not enough points
                                if (!hasEnoughPoints.value) {
                                    Text(
                                        text = "No tienes suficientes puntos. Necesitas ${pointsDifference.value} puntos más.",
                                        style = MaterialTheme.typography.body2.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = Color.Red
                                        ),
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
                                    )
                                }

                                Text(
                                    text = "Expira: 30 Ago 2025",
                                    style = MaterialTheme.typography.body2.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Gray
                                    )
                                )

                                Spacer(modifier = Modifier.height(24.dp))

                                CustomButton(
                                    text = if (hasEnoughPoints.value) "Reclamar cupón" else "Puntos insuficientes",
                                    onClick = { if (hasEnoughPoints.value) showDialog.value = true },
                                    backgroundColor = if (hasEnoughPoints.value) Color(0xFFFF8C42) else Color.Gray,
                                    enabled = hasEnoughPoints.value,
                                    textColor = Color.White,
                                )
                                
                                if (showDialog.value) {
                                    AlertDialog(
                                        onDismissRequest = { 
                                            if (!isLoading.value) showDialog.value = false 
                                        },
                                        title = {
                                            Text(
                                                text = "¿Estás seguro?",
                                                style = MaterialTheme.typography.h6.copy(fontWeight = FontWeight.Bold)
                                            )
                                        },
                                        text = {
                                            if (isLoading.value) {
                                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                    CircularProgressIndicator(color = PrimaryColor)
                                                    Spacer(modifier = Modifier.height(8.dp))
                                                    Text("Procesando tu solicitud...")
                                                }
                                            } else if (errorMessage.value != null) {
                                                Text(errorMessage.value ?: "Ha ocurrido un error")
                                            } else {
                                                Text("Esta acción es irreversible. ¿Deseas reclamar este cupón ahora?")
                                            }
                                        },
                                        confirmButton = {
                                            TextButton(
                                                onClick = {
                                                    coroutineScope.launch {
                                                        try {
                                                            isLoading.value = true
                                                            errorMessage.value = null
                                                            val success = couponViewModel.createTransaction()
                                                            isLoading.value = false
                                                            
                                                            if (success) {
                                                                showDialog.value = false
                                                                navigator.pop()
                                                            } else {
                                                                errorMessage.value = "No se pudo completar la transacción"
                                                            }
                                                        } catch (e: Exception) {
                                                            isLoading.value = false
                                                            errorMessage.value = e.message ?: "Error desconocido"
                                                        }
                                                    }
                                                },
                                                enabled = !isLoading.value && errorMessage.value == null
                                            ) {
                                                Text("Reclamar", color = if (!isLoading.value) Color(0xFF367345) else Color.Gray)
                                            }
                                        },
                                        dismissButton = {
                                            TextButton(
                                                onClick = {
                                                    if (!isLoading.value) {
                                                        errorMessage.value = null
                                                        showDialog.value = false
                                                    }
                                                },
                                                enabled = !isLoading.value
                                            ) {
                                                Text(
                                                    if (errorMessage.value != null) "Cerrar" else "Cancelar", 
                                                    color = if (!isLoading.value) Color.Red else Color.Gray
                                                )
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
