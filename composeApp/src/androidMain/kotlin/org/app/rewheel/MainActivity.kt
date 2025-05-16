package org.app.rewheel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import org.app.rewheel.storage.SettingsFactory
import org.app.rewheel.storage.TokenStorage


import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.isSystemInDarkTheme
import org.app.rewheel.theme.DarkColorScheme
import org.app.rewheel.theme.LightColorScheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApp()
        }
    }
}

@Composable
fun MyApp() {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColorScheme else LightColorScheme,
    ) {
        TokenStorage.init(SettingsFactory(context = LocalContext.current))
        App()
    }
}

