package org.app.rewheel.components


import android.preference.PreferenceManager
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView


//* In this component, we create a MapView using the OpenStreetMap library.
//* The MapView is configured to display a map centered at a specific latitude and longitude.
//* The default values for latitude and longitude are set to Mexico City.
@Composable
fun MapComponent(
    modifier: Modifier = Modifier,
    latitude: Double = 19.4326,
    longitude: Double = -99.1332,
    zoomLevel: Double = 17.25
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
                controller.setZoom(zoomLevel)
                controller.setCenter(GeoPoint(latitude, longitude))
            }
        },
        update = { mapView ->
            mapView.controller.setZoom(zoomLevel)
            mapView.controller.setCenter(GeoPoint(latitude, longitude))
        }
    )
}
