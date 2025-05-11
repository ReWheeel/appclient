package org.app.rewheel.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Switch
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.help
import appclient.composeapp.generated.resources.language
import appclient.composeapp.generated.resources.logo
import appclient.composeapp.generated.resources.person
import appclient.composeapp.generated.resources.profile
import appclient.composeapp.generated.resources.security
import appclient.composeapp.generated.resources.terms
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalResourceApi::class)
@Composable
fun SettingsScreen(
    onBackClick: () -> Unit,
    onEditProfileClick: () -> Unit,
    onSecurityClick: () -> Unit,
    onHelpSupportClick: () -> Unit,
    onTermsConditionsClick: () -> Unit,
    onLanguageClick: () -> Unit,
    onDarkModeToggle: (Boolean) -> Unit,
    onLogoutClick: () -> Unit
) {
    var darkModeEnabled by remember { mutableStateOf(false) }
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        // Top bar with back button and logo
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 24.dp)
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.Black
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // Logo bicycle Image
            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Image(
                    painter = painterResource(Res.drawable.logo),
                    contentDescription = "Logo Bicicleta",
                    modifier = Modifier.size(150.dp)

                )
            }


        }

        // Settings title
        Text(
            text = "Ajustes",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Account Section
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
                        painter = painterResource(Res.drawable.profile),
                        contentDescription = "Icono Perfil",
                        modifier = Modifier.size(24.dp)
                    )
                },
                title = "Editar perfil",
                onClick = onEditProfileClick
            )

            Divider(color = Color.LightGray.copy(alpha = 0.3f), thickness = 1.dp)

            SettingsItem(
                icon = {
                    Image(
                        painter = painterResource(Res.drawable.security),
                        contentDescription = "Seguridad perfil",
                        modifier = Modifier.size(24.dp)
                    )
                },
                title = "Seguridad",
                onClick = onSecurityClick
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Support Section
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
                        painter = painterResource(Res.drawable.help),
                        contentDescription = "Ayuda",
                        modifier = Modifier.size(24.dp)
                    )
                },
                title = "Ayuda y soporte técnico",
                onClick = onHelpSupportClick
            )

            Divider(color = Color.LightGray.copy(alpha = 0.3f), thickness = 1.dp)

            SettingsItem(
                icon = {
                    Image(
                        painter = painterResource(Res.drawable.terms),
                        contentDescription = "Terminos exclamation",
                        modifier = Modifier.size(24.dp)
                    )
                },
                title = "Términos y condiciones",
                onClick = onTermsConditionsClick
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // System Section
        Text(
            text = "Sistema",
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        SettingsSection {
            SettingsItem(
                icon = {
                    Image(
                        painter = painterResource(Res.drawable.language),
                        contentDescription = "Lenguage",
                        modifier = Modifier.size(24.dp)
                    )
                },
                title = "Idioma",
                onClick = onLanguageClick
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
                        onDarkModeToggle(it)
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

        Spacer(modifier = Modifier.height(24.dp))

        // Logout Button
        androidx.compose.material.Button(
            onClick = onLogoutClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = buttonColors(
                backgroundColor = Color(0xFFFF7F50),
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(
                text = "Cerrar sesión",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun SettingsSection(
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFFEDED4))
    ) {
        Column {
            content()
        }
    }
}

@Composable
fun SettingsItem(
    icon: @Composable () -> Unit,
    title: String,
    subtitle: String? = null,
    onClick: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 16.dp)
    ) {
        // Espacio fijo para el icono y centrado
        Box(
            modifier = Modifier
                .size(40.dp),
            contentAlignment = Alignment.Center
        ) {
            icon()
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 32.dp)
        ) {
            Text(
                text = title,
                fontSize = 16.sp
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }
    }
}

// Helper functions to replicate Material3 functionality with Material2
@Composable
fun buttonColors(
    backgroundColor: Color,
    contentColor: Color
) = androidx.compose.material.ButtonDefaults.buttonColors(
    backgroundColor = backgroundColor,
    contentColor = contentColor
)

@Composable
fun switchColors(
    checkedThumbColor: Color,
    checkedTrackColor: Color
) = androidx.compose.material.SwitchDefaults.colors(
    checkedThumbColor = checkedThumbColor,
    checkedTrackColor = checkedTrackColor
)
