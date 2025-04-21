package org.app.rewheel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

import org.app.rewheel.components.MapComponent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MapComponent(
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}