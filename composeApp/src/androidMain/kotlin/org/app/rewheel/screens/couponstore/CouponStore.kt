package org.app.rewheel.screens.couponstore

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.components.CouponCard
import org.app.rewheel.components.CustomBottomNavBar
import org.app.rewheel.components.FiltersRow
import org.app.rewheel.components.TopBarCustomText
import org.app.rewheel.models.Business
import org.app.rewheel.models.Reward


object CouponStoreScreen : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.current
        var selectedTab by remember { mutableStateOf(0) }

        val businessesEjemplo = listOf(
            Business(
                uuid = "b001",
                name = "Café del Centro",
                email = "cafe@ejemplo.com",
                category = "Restaurantes",
                location = "Centro Histórico",
                phone = "555-0101",
                website = "www.cafedelcentro.com",
                boolean = true,
                rewards = listOf("r001", "r002")
            ),
            Business(
                uuid = "b002",
                name = "Librería Cultural",
                email = "libreria@ejemplo.com",
                category = "Librerías",
                location = "Zona Norte",
                phone = "555-0202",
                website = "www.libreriacultural.com",
                boolean = true,
                rewards = listOf("r003")
            )
        )

        val rewardsEjemplo = listOf(
            Reward(
                uuid = "r001",
                title = "Café Gratis",
                descrition = "Un café americano grande gratis con la compra de cualquier pastel",
                status = true,
                points = BigInteger.fromInt(100),
                image_url = "https://ejemplo.com/cafe.jpg",
                business = businessesEjemplo[0]
            ),
            Reward(
                uuid = "r002",
                title = "2x1 en Pasteles",
                descrition = "Lleva dos pasteles por el precio de uno",
                status = true,
                points = BigInteger.fromInt(150),
                image_url = "https://ejemplo.com/pastel.jpg",
                business = businessesEjemplo[0]
            ),
            Reward(
                uuid = "r003",
                title = "20% Descuento",
                descrition = "20% de descuento en libros de ficción",
                status = true,
                points = BigInteger.fromInt(200),
                image_url = "https://ejemplo.com/libros.jpg",
                business = businessesEjemplo[1]
            )
        )

        LazyColumn ()
        {
            item{
                TopBarCustomText(text = "Tienda de cupones")
                Spacer(modifier = Modifier.height(32.dp))
            }
            item{
                Text(
                    text = "Filtros:",
                    fontWeight = FontWeight.Companion.Bold,
                    fontSize = 22.sp,
                    modifier = Modifier.Companion.padding(horizontal = 16.dp, vertical = 8.dp)
                )
                FiltersRow()
                Spacer(modifier = Modifier.height(32.dp))
                Text(
                    text = "Cupones disponibles:",
                    fontWeight = FontWeight.Companion.Bold,
                    fontSize = 22.sp,
                    modifier = Modifier.Companion.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
            items(rewardsEjemplo) { reward ->
                CouponCard(
                    reward = reward,
                    onClick = {
                        navigator?.push(CouponDetailScreen(
                            reward = reward,
                            business = reward.business
                        ))
                    }
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
            item{
                Spacer(modifier = Modifier.Companion.height(56.dp))
                CustomBottomNavBar(
                    selectedIndex = selectedTab,
                    onItemSelected = { selectedTab = it },
                   modifier = Modifier.alpha(1f)
                )
            }

        }
    }
}