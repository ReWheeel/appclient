package org.app.rewheel.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = PrimaryColor,
    onPrimary = Color.White,
    primaryContainer = PeachColor,
    onPrimaryContainer = Color(0xFF5A2300),
    secondary = SecondaryColor,
    onSecondary = Color(0xFF3B1700),
    secondaryContainer = PeachColor,
    onSecondaryContainer = Color(0xFF5A2300),
    tertiary = TertiaryColor,
    background = Color.White,
    onBackground = Color(0xFF231A16),
    surface = Color.White,
    onSurface = Color(0xFF231A16),
    surfaceVariant = Color(0xFFFFF4EE),
    onSurfaceVariant = Color(0xFF6B5D56),
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFFFFAF7),
    surfaceContainer = Color(0xFFFFF7F2),
    surfaceContainerHigh = Color(0xFFFFF4EE),
    surfaceContainerHighest = Color(0xFFFDEEE6),
    outline = Color(0xFFBFA99E),
    outlineVariant = Color(0xFFF0E0D8),
)

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryColor,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF56301C),
    onPrimaryContainer = Color(0xFFFFDBCB),
    secondary = SecondaryColor,
    onSecondary = Color(0xFF3B1700),
    secondaryContainer = Color(0xFF56301C),
    onSecondaryContainer = Color(0xFFFFDBCB),
    tertiary = SecondaryColor,
    background = Color(0xFF121212),
    onBackground = Color(0xFFF1E6E1),
    surface = Color(0xFF121212),
    onSurface = Color(0xFFF1E6E1),
    surfaceVariant = Color(0xFF241E1B),
    onSurfaceVariant = Color(0xFFC9B8AF),
    surfaceContainerLowest = Color(0xFF0E0E0E),
    surfaceContainerLow = Color(0xFF1B1816),
    surfaceContainer = Color(0xFF1F1B19),
    surfaceContainerHigh = Color(0xFF282320),
    surfaceContainerHighest = Color(0xFF332C29),
    outline = Color(0xFF8D7B72),
    outlineVariant = Color(0xFF3D332E),
)

private val AppShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
)

private val AppTypography = Typography().run {
    copy(
        headlineMedium = headlineMedium.copy(fontWeight = FontWeight.Bold),
        headlineSmall = headlineSmall.copy(fontWeight = FontWeight.Bold),
        titleLarge = titleLarge.copy(fontWeight = FontWeight.Bold),
        titleMedium = titleMedium.copy(fontWeight = FontWeight.Bold),
    )
}

@Composable
fun ReWheelTheme(darkTheme: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        shapes = AppShapes,
        typography = AppTypography,
        content = content,
    )
}
