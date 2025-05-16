package org.app.rewheel.components.maps


import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.preference.PreferenceManager
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.DrawableCompat
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.Overlay
import org.osmdroid.views.overlay.Polyline


//* In this component, we create a MapView using the OpenStreetMap library.
//* The MapView is configured to display a map centered at a specific latitude and longitude.
//* The default values for latitude and longitude are set to Mexico City.
@Composable
fun MapComponent(
    modifier: Modifier = Modifier,
    latitude: Double = 19.4326,
    longitude: Double = -99.1332,
    zoom_level: Double = 17.25,
    route_points: List<GeoPoint> = emptyList()

) {
    val context = LocalContext.current


    AndroidView(
        modifier = modifier,
        factory = {
            Configuration.getInstance().load(
                context,
                PreferenceManager.getDefaultSharedPreferences(context)
            )
            MapView(context).apply {
                setTileSource(TileSourceFactory.MAPNIK)
                setMultiTouchControls(true)
                controller.setZoom(zoom_level)
                controller.setCenter(GeoPoint(latitude, longitude))

                if (route_points.isNotEmpty()) {
                    markLine(route_points, Color.BLUE, this, overlays)
                } else {
                    overlays.clear()
                }
            }
        },
        update = { mapView ->
            mapView.controller.setZoom(zoom_level)
            mapView.controller.setCenter(GeoPoint(latitude, longitude))
            mapView.overlays.clear()
            if (route_points.isNotEmpty()) {
                markLine(route_points, Color.BLUE, mapView, mapView.overlays)
            } else {
                mapView.overlays.clear()
            }
        }
    )
}
fun markPoint(geoPoint: GeoPoint, color: Int, mapView: MapView, overlays: MutableList<Overlay>) {
    val drawable = ContextCompat.getDrawable(mapView.context, org.app.rewheel.R.drawable.location)
    val wrappedDrawable = DrawableCompat.wrap(drawable!!)
    DrawableCompat.setTint(wrappedDrawable, color)
    val marker = Marker(mapView).apply {
        position = geoPoint
        icon = wrappedDrawable
        setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_CENTER)
    }
    overlays.add(marker)
}
fun markLine(allPoints: List<GeoPoint>, color: Int, mapView: MapView, overlays: MutableList<Overlay>) {
    val polyline = Polyline().apply {
        setPoints(allPoints)
        setColor(color)
        width = 5f
    }
    mapView.overlays.add(polyline)
    for (routePoint in allPoints) {
        markPoint(routePoint, Color.RED, mapView, overlays)
    }
}