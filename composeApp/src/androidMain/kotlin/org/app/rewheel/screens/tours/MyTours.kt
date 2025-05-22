package org.app.rewheel.screens.tours

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import org.app.rewheel.components.NavBar
import org.app.rewheel.components.TopBar
import org.app.rewheel.components.common.LoadScreens
import org.app.rewheel.components.maps.RouteItem
import org.app.rewheel.models.Route
import org.app.rewheel.viewmodels.LiveTourViewModel

class MyTours(private val initialSelectedTab: Int = 2): Screen {
    @Composable
    override fun Content() {
        val scrollState = rememberScrollState()
        val scope = rememberCoroutineScope()
        val navigator = LocalNavigator.current!!
        var selectedTab by remember { mutableStateOf(initialSelectedTab) }
        val context = LocalContext.current
        var tourViewModel = remember { LiveTourViewModel(context) }

        LoadScreens(
            loadData = {
                tourViewModel.fetchMyRoutes()
            },
            content = {
                routes: List<Route>? ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.White)
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(bottom = 8.dp)
                    ) {
                        TopBar(withBackButton = true)

                        Text(
                            text = "Mis Rutas",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(16.dp)
                        )

                        if (routes.isNullOrEmpty()) {
                            Text(
                                text = "No tienes rutas guardadas",
                                fontSize = 16.sp,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                                color = Color.Gray
                            )
                        } else {
                            Column(
                                modifier = Modifier.fillMaxSize()
                            ) {
                                for (route in routes ?: emptyList()) {
                                    RouteItem(
                                        route = route,
                                        onClick = {
                                            navigator.push(TourDetails(route.uuid))
                                        },
                                    )
                                }
                            }
                        }
                    }

                    NavBar(
                        selectedIndex = selectedTab,
                        onItemSelected = { selectedTab = it },
                        modifier = Modifier.fillMaxWidth()
                    )
                }


            }
        )
    }
}