package org.app.rewheel.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.app.rewheel.R
import org.app.rewheel.components.bars.NavBar
import org.app.rewheel.components.bars.NavTab
import org.app.rewheel.components.bars.TopBar
import org.app.rewheel.components.common.StateContent
import org.app.rewheel.components.common.UserProfileImage
import org.app.rewheel.components.events.EventCard
import org.app.rewheel.components.maps.RouteItem
import org.app.rewheel.data.AppContainer
import org.app.rewheel.models.Event
import org.app.rewheel.models.Route
import org.app.rewheel.models.User
import org.app.rewheel.screens.couponstore.CouponStoreScreen
import org.app.rewheel.screens.events.EventDetailScreen
import org.app.rewheel.screens.profile.SettingsScreen
import org.app.rewheel.screens.suscription.SuscriptionScreen
import org.app.rewheel.screens.tours.TourDetails
import org.app.rewheel.state.LoadScreenModel
import org.app.rewheel.theme.OrangeGradient
import org.app.rewheel.utils.formatKm
import org.app.rewheel.utils.formatPoints

data class HomeData(val user: User, val routes: List<Route>, val nextEvent: Event?)

class HomeScreenModel : LoadScreenModel<HomeData>() {
    override suspend fun fetch(): HomeData {
        val user = AppContainer.users.me()
        return HomeData(
            user = user,
            routes = AppContainer.routes.getMine(user.uuid),
            nextEvent = AppContainer.events.getAll().minByOrNull { it.start_date },
        )
    }
}

class HomeScreen : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val model = rememberScreenModel { HomeScreenModel() }

        Column(modifier = Modifier.fillMaxSize()) {
            TopBar(withBackButton = false)
            StateContent(model, modifier = Modifier.weight(1f)) { home ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "¡Bienvenido, ${home.user.displayName}! 👋",
                            style = MaterialTheme.typography.headlineSmall,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier
                                .weight(1f)
                                .padding(end = 16.dp),
                        )
                        UserProfileImage(home.user.photo, size = 52.dp, onClick = { navigator.push(SettingsScreen()) })
                    }
                    PointsCard(home.user.points ?: 0, home.routes)
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        HomeButton(
                            text = "Recompensas",
                            icon = R.drawable.rewards,
                            color = MaterialTheme.colorScheme.primary,
                            textColor = Color.White,
                            onClick = { navigator.push(CouponStoreScreen()) },
                            modifier = Modifier.weight(1f),
                        )
                        HomeButton(
                            text = "Suscripción",
                            icon = R.drawable.subscription,
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            textColor = MaterialTheme.colorScheme.primary,
                            onClick = { navigator.push(SuscriptionScreen()) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                    home.nextEvent?.let { event ->
                        Text("Próximo evento", style = MaterialTheme.typography.titleLarge)
                        EventCard(event, onClick = { navigator.push(EventDetailScreen(event.uuid)) })
                    }
                    home.routes.firstOrNull()?.let { route ->
                        Text("Último recorrido", style = MaterialTheme.typography.titleLarge)
                        RouteItem(route, onClick = { navigator.push(TourDetails(route.uuid)) })
                    }
                }
            }
            NavBar(NavTab.HOME)
        }
    }
}

@Composable
private fun PointsCard(points: Long, routes: List<Route>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .background(OrangeGradient)
            .padding(20.dp),
    ) {
        Text("Tus puntos", color = Color.White)
        Text(formatPoints(points), color = Color.White, style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
        Text(
            "${routes.size} recorridos · ${formatKm(routes.sumOf { it.distance_kilometers })}",
            color = Color.White,
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

@Composable
private fun HomeButton(
    text: String,
    @DrawableRes icon: Int,
    color: Color,
    textColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(onClick = onClick, shape = MaterialTheme.shapes.medium, color = color, shadowElevation = 3.dp, modifier = modifier) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Image(painterResource(icon), contentDescription = null, modifier = Modifier.size(40.dp))
            Text(text, color = textColor, fontWeight = FontWeight.SemiBold)
        }
    }
}
