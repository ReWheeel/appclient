package org.app.rewheel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import org.app.rewheel.storage.SettingsFactory
import org.app.rewheel.storage.TokenStorage

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TokenStorage.init(SettingsFactory(this))
            //            LiveTour(viewModel = LiveTourViewModel(application))
            App()
        }
    }
}

// @Preview
// @Composable
// fun AppAndroidPreview() {
//    App()
// }
