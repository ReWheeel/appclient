package org.app.rewheel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.viewinterop.AndroidView

import org.app.rewheel.components.MapComponent
import org.osmdroid.util.GeoPoint

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        val route = listOf(
//            GeoPoint(19.4326, -99.1332),
//            GeoPoint(19.4350, -99.1400),
//        )
        setContent {
            MapComponent(
                modifier = Modifier.fillMaxSize(),
//                route_points = route,
            )
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}