package org.app.rewheel.screens.couponstore

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import org.app.rewheel.components.TopBarCustomText
import org.app.rewheel.models.Business
import org.app.rewheel.models.Reward

data class CouponDetailScreen(
    val reward: Reward,
    val business: Business
) : Screen {
    @Composable
    override fun Content() {
        Column {
            TopBarCustomText(text = "Detalles del cupón")
            Spacer(modifier = Modifier.height(32.dp))
            Text(text = "Cupón: ${reward.title}")
            Text(text = "Negocio: ${business.name}")
            Text(text = "Descripción: ${reward.descrition}")
            Text(text = "Puntos necesarios: ${reward.points}")
            Text(text = "Ubicación: ${business.location}")
            Text(text = "Contacto: ${business.phone}")
            Text(text = "Sitio web: ${business.website}")
        }

    }
}
