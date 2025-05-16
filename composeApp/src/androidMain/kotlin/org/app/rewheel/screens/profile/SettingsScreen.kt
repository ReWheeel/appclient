package org.app.rewheel.screens.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Switch
import androidx.compose.material.SwitchDefaults
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import org.jetbrains.compose.resources.ExperimentalResourceApi

import org.app.rewheel.R
import org.app.rewheel.components.TopBar
import org.app.rewheel.components.buttons.ButtonLogout
import org.app.rewheel.components.settings.SettingsItem
import org.app.rewheel.components.settings.SettingsSection
import org.app.rewheel.components.settings.buttonColors
import org.app.rewheel.components.settings.switchColors
import org.app.rewheel.screens.couponstore.MyRewards

class SettingsScreen : Screen {
    @OptIn(ExperimentalResourceApi::class)
    @Composable
    override fun Content() {
        var darkModeEnabled by remember { mutableStateOf(false) }
        val scrollState = rememberScrollState()
        val navigator = LocalNavigator.current!!

        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
                    .verticalScroll(scrollState)
                    .padding(16.dp)
                    .padding(bottom = 80.dp)
            ) {
                TopBar(withBackButton = true)
                Text(
                    text = "Ajustes",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 24.dp)
                )
                Text(
                    text = "Cuenta",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                SettingsSection {
                    SettingsItem(
                        icon = {
                            Image(
                                painter = painterResource(id = R.drawable.profile),
                                contentDescription = "Icono Perfil",
                                modifier = Modifier.size(24.dp)
                            )
                        },
                        title = "Editar perfil",
                        onClick = { navigator.push(EditProfileScreen())  }
                    )
                    Divider(color = Color.LightGray.copy(alpha = 0.3f), thickness = 1.dp)
                    SettingsItem(
                        icon = {
                            Image(
                                painter = painterResource(id = R.drawable.subscription),
                                contentDescription = "Icono de cupones",
                                modifier = Modifier.size(24.dp)
                            )
                        },
                        title = "Mis cupones",
                        onClick = { navigator.push(MyRewards())  }
                    )
                    Divider(color = Color.LightGray.copy(alpha = 0.3f), thickness = 1.dp)
                    SettingsItem(
                        icon = {
                            Image(
                                painter = painterResource(id = R.drawable.security),
                                contentDescription = "Suscripcion",
                                modifier = Modifier.size(24.dp)
                            )
                        },
                        title = "Suscripción",
                        onClick = {  }
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Soporte",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                SettingsSection {
                    SettingsItem(
                        icon = {
                            Image(
                                painter = painterResource(id = R.drawable.help),
                                contentDescription = "Ayuda",
                                modifier = Modifier.size(24.dp)
                            )
                        },
                        title = "Ayuda y soporte técnico",
                        onClick = {  }
                    )
                    Divider(color = Color.LightGray.copy(alpha = 0.3f), thickness = 1.dp)
                    SettingsItem(
                        icon = {
                            Image(
                                painter = painterResource(id = R.drawable.terms),
                                contentDescription = "Terminos exclamation",
                                modifier = Modifier.size(24.dp)
                            )
                        },
                        title = "Términos y condiciones",
                        onClick = {  }
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Sistema",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                SettingsSection {
                    SettingsItem (
                        icon = {
                            Image(
                                painter = painterResource(id = R.drawable.language),
                                contentDescription = "Lenguage",
                                modifier = Modifier.size(24.dp)
                            )
                        },
                        title = "Idioma",
                        onClick = { }
                    )
                    Divider(color = Color.LightGray.copy(alpha = 0.3f), thickness = 1.dp)
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 16.dp)
                    ) {
                        Switch(
                            checked = darkModeEnabled,
                            onCheckedChange = {
                                darkModeEnabled = it
                            },
                            modifier = Modifier.padding(start = 3.dp),
                            colors = switchColors(
                                checkedThumbColor = Color(0xFFFF7F50),
                                checkedTrackColor = Color(0xFFFFC0A6)
                            )
                        )
                        Text(
                            text = "Modo Oscuro",
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = 16.dp),
                            fontSize = 16.sp
                        )
                    }
                }
            }

            // Button positioned at bottom
            ButtonLogout(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp)
            )
        }
    }
}
