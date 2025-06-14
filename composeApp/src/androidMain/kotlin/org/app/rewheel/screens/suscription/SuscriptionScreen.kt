package org.app.rewheel.screens.suscription

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen
import org.app.rewheel.R
import org.app.rewheel.components.bars.TopBar
import org.app.rewheel.components.buttons.CustomButton
import org.app.rewheel.components.common.MessageDialog
import org.app.rewheel.components.common.StateContent
import org.app.rewheel.data.AppContainer
import org.app.rewheel.enums.TypePlan
import org.app.rewheel.models.Suscription
import org.app.rewheel.state.LoadScreenModel
import org.app.rewheel.utils.formatPrice

private const val MONTHS_IN_YEAR = 12

data class SuscriptionData(val current: TypePlan, val plans: List<Suscription>) {

    val benefits: List<String> get() = plans.flatMap { it.benefits }.distinct()

    /** How much cheaper the yearly plan is than paying every month, in percent. */
    val yearlyDiscount: Int
        get() {
            val month = price(TypePlan.PREMIUM) ?: return 0
            val year = price(TypePlan.PREMIUM_PLUS) ?: return 0
            return if (month == 0.0) 0 else ((1 - year / (month * MONTHS_IN_YEAR)) * 100).toInt()
        }

    private fun price(plan: TypePlan) = plans.find { it.plan == plan }?.price?.toDoubleOrNull()
}

class SuscriptionScreenModel : LoadScreenModel<SuscriptionData>() {

    override suspend fun fetch() = SuscriptionData(
        current = AppContainer.users.me().suscription?.plan ?: TypePlan.BASIC,
        plans = AppContainer.suscriptions.getPlans().sortedByDescending { it.plan },
    )

    fun subscribe(suscription: Suscription) = launchAction {
        AppContainer.suscriptions.subscribe(suscription.uuid)
        updateData { it.copy(current = suscription.plan) }
    }
}

class SuscriptionScreen : Screen {
    @Composable
    override fun Content() {
        val model = rememberScreenModel { SuscriptionScreenModel() }
        val busy by model.busy.collectAsState()
        val message by model.message.collectAsState()
        message?.let { MessageDialog("No pudimos cambiar tu plan", it, onDismiss = model::clearMessage) }

        Column(modifier = Modifier.fillMaxSize()) {
            TopBar(title = "Suscripción")
            StateContent(model) { data ->
                var selected by remember(data.current) { mutableStateOf(data.current) }
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .navigationBarsPadding()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    if (data.current == TypePlan.BASIC) {
                        Text("Escoge tu suscripción", style = MaterialTheme.typography.headlineSmall)
                        Text("¡Disfruta de ventajas únicas!", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    } else {
                        Text(
                            "¡Bienvenido a ReWheel Pro!",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Text("Disfruta beneficios exclusivos y lleva tus recorridos al siguiente nivel. 🔥")
                    }
                    Column(modifier = Modifier.selectableGroup(), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        data.plans.forEach { plan ->
                            PlanOption(plan, data, selected = plan.plan == selected, onSelect = { selected = plan.plan })
                        }
                    }
                    Text("Beneficios de pago:", style = MaterialTheme.typography.titleMedium)
                    data.benefits.forEach { Benefit(it) }
                    CustomButton(
                        text = if (selected == data.current) "Es tu plan actual" else "Cambiar de plan",
                        enabled = selected != data.current,
                        loading = busy,
                        onClick = { data.plans.find { it.plan == selected }?.let(model::subscribe) },
                    )
                    Text(
                        "Versión de demostración: no se realiza ningún cobro.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}

@Composable
private fun PlanOption(suscription: Suscription, data: SuscriptionData, selected: Boolean, onSelect: () -> Unit) {
    Box {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.medium)
                .background(if (selected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent)
                .border(
                    1.dp,
                    if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                    MaterialTheme.shapes.medium,
                )
                .selectable(selected, role = Role.RadioButton, onClick = onSelect)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            RadioButton(selected = selected, onClick = null)
            Column(modifier = Modifier.weight(1f)) {
                Text(suscription.name, style = MaterialTheme.typography.titleMedium)
                if (suscription.plan == TypePlan.PREMIUM_PLUS && data.yearlyDiscount > 0) {
                    Text("Ahorra ${data.yearlyDiscount}%", color = MaterialTheme.colorScheme.primary)
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(formatPrice(suscription.price), style = MaterialTheme.typography.titleMedium)
                Text(suscription.period, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        if (selected) {
            Image(
                painterResource(R.drawable.white_star),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 8.dp, y = (-8).dp)
                    .size(24.dp)
                    .background(MaterialTheme.colorScheme.primary, CircleShape)
                    .padding(4.dp),
            )
        }
    }
}

@Composable
private fun Benefit(text: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Image(painterResource(R.drawable.orange_star), contentDescription = null, modifier = Modifier.size(24.dp))
        Text(text)
    }
}
