package org.app.rewheel.components


import android.app.Application
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import androidx.compose.ui.platform.LocalContext
import appclient.composeapp.generated.resources.Res
import org.jetbrains.compose.resources.painterResource
import appclient.composeapp.generated.resources.ic_home_black
import appclient.composeapp.generated.resources.ic_home_white
import appclient.composeapp.generated.resources.ic_calendar_black
import appclient.composeapp.generated.resources.ic_calendar_white
import appclient.composeapp.generated.resources.ic_navigation_black
import appclient.composeapp.generated.resources.ic_navigation_white
import appclient.composeapp.generated.resources.ic_people_black
import appclient.composeapp.generated.resources.ic_people_white
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.Navigator
import org.app.rewheel.components.buttons.ButtonRide
import org.app.rewheel.screens.HomeScreen
import org.app.rewheel.screens.LiveTourScreen
import org.app.rewheel.screens.friends.FriendsScreen
import org.app.rewheel.screens.events.EventListScreen
import org.app.rewheel.viewmodels.LiveTourViewModel
import org.jetbrains.compose.resources.DrawableResource

// Colores de la UI
val OrangeColor = Color(0xFFFF7D3B)
val BlackColor = Color.Black
val WhiteColor = Color.White

/**
 * Componente CustomBottomNavBar que permite iconos en lugar central con selección visual
 */
@Composable
fun CustomBottomNavBar(
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,
    modifier: Modifier
) {
    val navigator = LocalNavigator.current!!
    Surface(
        modifier = modifier.fillMaxWidth(),
        elevation = 8.dp,
        color = Color.White
    ) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .height(80.dp)
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Home
            NavItem(
                index = 0,
                selectedIndex = selectedIndex,
                iconResBlack = Res.drawable.ic_home_black,
                iconResWhite = Res.drawable.ic_home_white,
                onItemSelected = onItemSelected,
                screen = HomeScreen,
                navigator = navigator
            )

            // Calendar
            NavItem(
                index = 1,
                selectedIndex = selectedIndex,
                iconResBlack = Res.drawable.ic_calendar_black,
                iconResWhite = Res.drawable.ic_calendar_white,
                onItemSelected = onItemSelected,
                screen = EventListScreen,
                navigator = navigator
            )


            ButtonRide(
                modifier = Modifier,
                is_active = false,
                onClick = {
                    navigator.push(
                        LiveTourScreen
                    )
                }
            )

//            // Espacio central (ignorado)
//            Spacer(modifier = modifier.width(48.dp))

            // Navigation
            NavItem(
                index = 2,
                selectedIndex = selectedIndex,
                iconResBlack = Res.drawable.ic_navigation_black,
                iconResWhite = Res.drawable.ic_navigation_white,
                onItemSelected = onItemSelected,
                screen = HomeScreen,
                navigator = navigator
            )

            // People
            NavItem(
                index = 3,
                selectedIndex = selectedIndex,
                iconResBlack = Res.drawable.ic_people_black,
                iconResWhite = Res.drawable.ic_people_white,
                onItemSelected = onItemSelected,
                screen = FriendsScreen,
                navigator = navigator
            )
        }
    }
}

/**
 * Componente para cada ítem de la barra de navegación
 */
@Composable
fun NavItem(
    index: Int,
    selectedIndex: Int,
    iconResBlack: DrawableResource,
    iconResWhite: DrawableResource,
    onItemSelected: (Int) -> Unit,
    screen: Screen,
    navigator: Navigator
) {
    val isSelected = index == selectedIndex

    Box(
        modifier = Modifier
            .size(52.dp)
            .clip(CircleShape)
            .background(if (isSelected) OrangeColor else Color.Transparent)
            .clickable { navigator.push(screen) },
        contentAlignment = Alignment.Center
    ) {
        // Usar el icono blanco cuando está seleccionado, negro cuando no
        val iconRes = if (isSelected) iconResWhite else iconResBlack

        Image(
            painter = painterResource(iconRes),
            contentDescription = null,
            modifier = Modifier.size(24.dp)
        )
    }
}
//Para agregar la navbar se pone esto en la pantalla

//import org.app.rewheel.components.CustomBottomNavBar

//var selectedTab by remember { mutableStateOf(0) }

// Barra de navegación en la parte inferior
//CustomBottomNavBar(
//    selectedIndex = selectedTab,
//    onItemSelected = { selectedTab = it }
//)