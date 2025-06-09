package org.app.rewheel.screens.couponstore

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.core.screen.ScreenKey
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.app.rewheel.components.bars.TopBar
import org.app.rewheel.components.buttons.CustomButton
import org.app.rewheel.components.common.ConfirmDialog
import org.app.rewheel.components.common.MessageDialog
import org.app.rewheel.components.common.NetworkImage
import org.app.rewheel.components.common.StateContent
import org.app.rewheel.data.ApiException
import org.app.rewheel.data.AppContainer
import org.app.rewheel.models.Reward
import org.app.rewheel.models.User
import org.app.rewheel.state.LoadScreenModel
import org.app.rewheel.state.userMessage
import org.app.rewheel.theme.OrangeGradient
import org.app.rewheel.utils.formatPoints

data class CouponDetails(val reward: Reward, val me: User) {
    val missingPoints: Long get() = (reward.points - (me.points ?: 0)).coerceAtLeast(0)
}

class CouponDetailScreenModel(private val uuid: String) : LoadScreenModel<CouponDetails>() {

    private val _redeemed = MutableStateFlow(false)
    val redeemed = _redeemed.asStateFlow()

    override suspend fun fetch() = CouponDetails(AppContainer.rewards.get(uuid), AppContainer.users.me())

    fun redeem(details: CouponDetails) = launchAction(::redeemError) {
        AppContainer.rewards.redeem(details.me.uuid, details.reward.uuid)
        _redeemed.value = true
    }

    private fun redeemError(error: Throwable) =
        if ((error as? ApiException)?.status == 409) "Ya canjeaste este cupón o no tienes puntos suficientes."
        else error.userMessage()
}

class CouponDetailScreen(private val rewardUuid: String) : Screen {

    override val key: ScreenKey = "coupon-$rewardUuid"

    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val model = rememberScreenModel { CouponDetailScreenModel(rewardUuid) }
        val busy by model.busy.collectAsState()
        val message by model.message.collectAsState()
        val redeemed by model.redeemed.collectAsState()
        var confirming by remember { mutableStateOf(false) }

        message?.let { MessageDialog("No se pudo canjear", it, onDismiss = model::clearMessage) }
        if (redeemed) {
            MessageDialog("¡Cupón canjeado!", "Ya puedes usarlo, lo encuentras en \"Mis cupones\".") {
                navigator.replace(MyRewards())
            }
        }

        Column(modifier = Modifier.fillMaxSize()) {
            TopBar(title = "Detalles del cupón")
            StateContent(model) { details ->
                if (confirming) {
                    ConfirmDialog(
                        title = "¿Quieres canjearlo?",
                        message = "Usarás ${formatPoints(details.reward.points)} puntos. Esta acción no se puede deshacer.",
                        confirmText = "Canjear",
                        onConfirm = {
                            confirming = false
                            model.redeem(details)
                        },
                        onDismiss = { confirming = false },
                    )
                }
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .navigationBarsPadding()
                        .padding(24.dp),
                ) {
                    CouponHeader(details.reward)
                    CouponInfo(details, busy, onRedeem = { confirming = true })
                }
            }
        }
    }
}

@Composable
private fun CouponHeader(reward: Reward) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
            .background(OrangeGradient)
            .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 56.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        NetworkImage(
            reward.image_url,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(20.dp)),
        )
        Text(
            reward.title.uppercase(),
            color = Color.White,
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun CouponInfo(details: CouponDetails, busy: Boolean, onRedeem: () -> Unit) {
    val enoughPoints = details.missingPoints == 0L
    Surface(
        shape = RoundedCornerShape(24.dp),
        shadowElevation = 8.dp,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        // The ticket body goes over the header
        modifier = Modifier.offset(y = (-36).dp),
    ) {
        Column(modifier = Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            details.reward.business?.let { Text("Cupón de ${it.name}", style = MaterialTheme.typography.headlineSmall) }
            Text(details.reward.description)
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            InfoRow("Puntos necesarios", formatPoints(details.reward.points), MaterialTheme.colorScheme.primary)
            InfoRow(
                "Tus puntos",
                formatPoints(details.me.points ?: 0),
                if (enoughPoints) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
            )
            InfoRow("Ubicación", details.reward.business?.location)
            InfoRow("Contacto", details.reward.business?.phone)
            InfoRow("Sitio web", details.reward.business?.website)
            CustomButton(
                text = if (enoughPoints) "Reclamar cupón" else "Te faltan ${formatPoints(details.missingPoints)} puntos",
                enabled = enoughPoints,
                loading = busy,
                onClick = onRedeem,
            )
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String?, valueColor: Color = MaterialTheme.colorScheme.onSurface) {
    if (value.isNullOrBlank()) return
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, color = valueColor, fontWeight = FontWeight.Bold, textAlign = TextAlign.End, modifier = Modifier.weight(1f))
    }
}
