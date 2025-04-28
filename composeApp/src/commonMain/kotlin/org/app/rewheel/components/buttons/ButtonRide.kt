package org.app.rewheel.components.buttons

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun ButtonRide(is_active: Boolean, onClick: () -> Unit, modifier: Modifier)
