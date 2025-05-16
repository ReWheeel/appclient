package org.app.rewheel.screens.events

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.logo
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import org.app.rewheel.components.NavBar
import org.app.rewheel.components.common.LoadScreens
import org.app.rewheel.components.events.EventCard
import org.app.rewheel.models.Event
import org.app.rewheel.viewmodels.EventsViewModel
import org.app.rewheel.viewmodels.HomeViewModel
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource




class EventsListScreen (private val initialSelectedTab: Int = 1) : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.current!!

        val eventViewModel = remember { EventsViewModel() }
        val primaryColor = androidx.compose.material3.MaterialTheme.colorScheme.primary
        var selectedTab by remember { mutableStateOf(initialSelectedTab) }

        LoadScreens(
            loadData = {
                eventViewModel.fetchEvents()
            },
            content = { events ->
                Column(
                    modifier = Modifier.Companion
                        .fillMaxSize()
                ) {
                    Row(
                        modifier = Modifier.Companion
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                        verticalAlignment = Alignment.Companion.CenterVertically
                    ) {
                        IconButton(onClick = { navigator.pop() }) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Volver"
                            )
                        }

                        Spacer(modifier = Modifier.Companion.weight(1f))

                        Image(
                            painter = painterResource(Res.drawable.logo),
                            contentDescription = null,
                            contentScale = ContentScale.Companion.Crop,
                            modifier = Modifier.Companion.height(100.dp).padding(16.dp)
                        )

                        Spacer(modifier = Modifier.Companion.weight(1f))
                    }

                    Text(
                        text = "Próximos eventos:",
                        fontWeight = FontWeight.Companion.Bold,
                        fontSize = 22.sp,
                        modifier = Modifier.Companion.padding(horizontal = 16.dp, vertical = 8.dp)
                    )

                    LazyColumn(
                        modifier = Modifier.Companion
                            .fillMaxWidth()
                            .weight(1f),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(events) { event ->
                            EventCard (
                                event = event,
                                onClick = {
                                    println("Evento seleccionado: ${event.name}")
                                    navigator.push(EventDetailScreen(event.uuid))
                                }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.Companion.height(56.dp))
                    NavBar(
                        selectedIndex = selectedTab,
                        onItemSelected = { selectedTab = it },
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                }
            }
        )


    }
}

