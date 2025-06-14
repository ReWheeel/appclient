package org.app.rewheel.components.maps

import android.graphics.Paint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.toBitmap
import androidx.core.graphics.drawable.toDrawable
import org.app.rewheel.R
import org.app.rewheel.models.GeoPoint
import org.app.rewheel.theme.PrimaryColor
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.BoundingBox
import org.osmdroid.views.CustomZoomButtonsController
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.CopyrightOverlay
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.Polyline
import org.osmdroid.util.GeoPoint as MapPoint

private const val PIN_SIZE_DP = 40

/**
 * OpenStreetMap view.
 * With [fitPath] it shows the whole path, otherwise it follows [center].
 */
@Composable
fun MapComponent(
    center: GeoPoint,
    modifier: Modifier = Modifier,
    path: List<GeoPoint> = emptyList(),
    zoom: Double = 17.0,
    fitPath: Boolean = false,
) {
    val context = LocalContext.current
    val mapView = remember {
        // OpenStreetMap blocks requests without an app identifier
        Configuration.getInstance().userAgentValue = context.packageName
        MapView(context).apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(true)
            isTilesScaledToDpi = true
            zoomController.setVisibility(CustomZoomButtonsController.Visibility.NEVER)
            controller.setZoom(zoom)
        }
    }
    DisposableEffect(mapView) {
        mapView.onResume()
        onDispose {
            mapView.onPause()
            mapView.onDetach()
        }
    }

    AndroidView(
        factory = { mapView },
        modifier = modifier.clipToBounds(),
        update = { map ->
            val points = path.map { MapPoint(it.latitude, it.longitude) }
            map.overlays.clear()
            map.overlays.add(CopyrightOverlay(context))
            if (points.size > 1) map.overlays.add(map.line(points))
            map.overlays.add(map.marker(points.lastOrNull() ?: MapPoint(center.latitude, center.longitude)))

            if (fitPath && points.size > 1) {
                val bounds = BoundingBox.fromGeoPoints(points)
                // The map has no size until the first layout
                map.post { map.zoomToBoundingBox(bounds, false, 96) }
            } else {
                map.controller.setCenter(MapPoint(center.latitude, center.longitude))
            }
            map.invalidate()
        },
    )
}

private fun MapView.line(points: List<MapPoint>) = Polyline(this).apply {
    setPoints(points)
    outlinePaint.color = PrimaryColor.toArgb()
    outlinePaint.strokeWidth = 14f
    outlinePaint.strokeCap = Paint.Cap.ROUND
    outlinePaint.strokeJoin = Paint.Join.ROUND
    infoWindow = null
}

private fun MapView.marker(point: MapPoint) = Marker(this).apply {
    position = point
    // osmdroid draws the bitmap without scaling it, so it needs the final size and density
    val metrics = resources.displayMetrics
    val size = (PIN_SIZE_DP * metrics.density).toInt()
    icon = ContextCompat.getDrawable(context, R.drawable.location)
        ?.toBitmap(size, size)
        ?.apply { density = metrics.densityDpi }
        ?.toDrawable(resources)
    setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
    setInfoWindow(null)
}
