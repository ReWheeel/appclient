package org.app.rewheel.screens.tours

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import org.app.rewheel.components.TopBarCustomText
import org.app.rewheel.components.common.LoadScreens
import org.app.rewheel.components.maps.MapComponent
import org.app.rewheel.components.maps.RouteDetailRow
import org.app.rewheel.models.GeoPoint
import org.app.rewheel.models.Route
import org.app.rewheel.utils.JsonGeoPointsUtil
import org.app.rewheel.viewmodels.LiveTourViewModel

class TourDetails(private val routeUUID: String?): Screen {
    @Composable
    override fun Content() {
        val context = LocalContext.current
        var tourViewModel = remember { LiveTourViewModel(context) }
        var routeId = routeUUID ?: "default_route_id"
        var jsonGeoPointsUtil = JsonGeoPointsUtil()
        LoadScreens(
            loadData = {
                tourViewModel.fetchRouteByUUID(routeId = routeId)
            },
            content = { route ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.White)
                        .verticalScroll(rememberScrollState())
                ) {
                    TopBarCustomText(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                        text = route?.name ?: "N/A",
                    )


                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(500.dp)
                            .padding(16.dp)
                            .clip(RoundedCornerShape(16.dp))
                    ) {
                        MapComponent(
                            modifier = Modifier.fillMaxSize(),
                            latitude = route?.geo_points?.firstOrNull()?.latitude ?: 19.4326,
                            longitude = route?.geo_points?.firstOrNull()?.longitude ?: -99.1332,
                            zoom_level = 17.25,
                            route_points = jsonGeoPointsUtil.convertModelToGeoPoints(route?.geo_points ?: emptyList())
                        )
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFF5F5F5))
                            .padding(16.dp)
                    ) {
                        Text(
                            text = "Detalles de la Ruta",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )

                        RouteDetailRow(label = "Nombre de la ruta", value = route?.name ?: "N/A")
                        Spacer(modifier = Modifier.height(8.dp))
                        RouteDetailRow(label = "Puntos ganados", value = route?.points.toString())
                        Spacer(modifier = Modifier.height(8.dp))
                        RouteDetailRow(label = "Distancia recorrida", value = "${route?.distance_kilometers ?: 0.0} km")
                        Spacer(modifier = Modifier.height(8.dp))
                        RouteDetailRow(label = "Tiempo total", value = "${route?.duration_minutes ?: 0} minutos")
                        Spacer(modifier = Modifier.height(32.dp))
                    }
                }
            }
        )
    }
}