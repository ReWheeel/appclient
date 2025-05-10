package org.app.rewheel.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.material.icons.filled.Warning
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.ExperimentalResourceApi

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

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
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

            // Logo text "RW" with bicycle icon
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "RW",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                // Here you'd add your bicycle icon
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
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Profile Icon",
                        tint = Color(0xFFFF7F50),
                        modifier = Modifier.size(24.dp)
                    )
                },
                title = "Editar perfil",
                onClick = onEditProfileClick
            )

            Divider(color = Color.LightGray.copy(alpha = 0.3f), thickness = 1.dp)

            SettingsItem(
                icon = {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = "Security Icon",
                        tint = Color(0xFFFF7F50),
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
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Help Icon",
                        tint = Color(0xFFFF7F50),
                        modifier = Modifier.size(24.dp)
                    )
                },
                title = "Ayuda y soporte técnico",
                onClick = onHelpSupportClick
            )

            Divider(color = Color.LightGray.copy(alpha = 0.3f), thickness = 1.dp)

            SettingsItem(
                icon = {
                    Icon(
                        imageVector = Icons.Default.Info, // Replace with terms icon
                        contentDescription = "Terms Icon",
                        tint = Color(0xFFFF7F50),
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
                    Icon(
                        imageVector = Icons.Default.ArrowBack, // Replace with language icon
                        contentDescription = "Language Icon",
                        tint = Color(0xFFFF7F50),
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
                Icon(
                    imageVector = Icons.Default.ArrowBack, // Replace with dark mode icon
                    contentDescription = "Dark Mode Icon",
                    tint = Color(0xFFFF7F50),
                    modifier = Modifier.size(24.dp)
                )

                Text(
                    text = "Modo Oscuro",
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 16.dp),
                    fontSize = 16.sp
                )

                Switch(
                    checked = darkModeEnabled,
                    onCheckedChange = {
                        darkModeEnabled = it
                        onDarkModeToggle(it)
                    },
                    colors = switchColors(
                        checkedThumbColor = Color(0xFFFF7F50),
                        checkedTrackColor = Color(0xFFFFC0A6)
                    )
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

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
                text = "Cerrar sesion",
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
        icon()

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 16.dp)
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