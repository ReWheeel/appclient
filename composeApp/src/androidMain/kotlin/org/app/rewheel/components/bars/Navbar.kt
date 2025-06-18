package org.app.rewheel.components.bars

import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.app.rewheel.R
import org.app.rewheel.components.buttons.ButtonRide
import org.app.rewheel.screens.HomeScreen
import org.app.rewheel.screens.events.EventsListScreen
import org.app.rewheel.screens.friends.FriendsScreen
import org.app.rewheel.screens.tours.LiveTourScreen
import org.app.rewheel.screens.tours.MyTours

enum class NavTab(val label: String, @DrawableRes val icon: Int) {
    HOME("Inicio", R.drawable.ic_home_black),
    EVENTS("Eventos", R.drawable.ic_calendar_black),
    TOURS("Mis rutas", R.drawable.ic_navigation_black),
    FRIENDS("Amigos", R.drawable.ic_people_black);

    fun screen(): Screen = when (this) {
        HOME -> HomeScreen()
        EVENTS -> EventsListScreen()
        TOURS -> MyTours()
        FRIENDS -> FriendsScreen()
    }
}

@Composable
fun NavBar(selected: NavTab, modifier: Modifier = Modifier) {
    val navigator = LocalNavigator.currentOrThrow

    fun open(tab: NavTab) {
        // Home stays at the bottom of the stack so "back" always returns there
        if (tab == NavTab.HOME) navigator.replaceAll(HomeScreen())
        else navigator.replaceAll(listOf(HomeScreen(), tab.screen()))
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shadowElevation = 12.dp,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
    ) {
        Row(
            modifier = Modifier
                .navigationBarsPadding()
                .fillMaxWidth()
                .height(84.dp)
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            NavItem(NavTab.HOME, selected, ::open)
            NavItem(NavTab.EVENTS, selected, ::open)
            ButtonRide(isActive = false, onClick = { navigator.push(LiveTourScreen()) })
            NavItem(NavTab.TOURS, selected, ::open)
            NavItem(NavTab.FRIENDS, selected, ::open)
        }
    }
}

@Composable
private fun NavItem(tab: NavTab, selected: NavTab, onOpen: (NavTab) -> Unit) {
    val isSelected = tab == selected
    val background by animateColorAsState(
        if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent, label = "tab"
    )
    Box(
        modifier = Modifier
            .size(52.dp)
            .clip(CircleShape)
            .background(background)
            .clickable(enabled = !isSelected) { onOpen(tab) },
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = painterResource(tab.icon),
            contentDescription = tab.label,
            tint = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(24.dp),
        )
    }
}
