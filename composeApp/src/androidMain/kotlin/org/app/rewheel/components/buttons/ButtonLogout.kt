package org.app.rewheel.components.buttons

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.navigator.LocalNavigator
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.app.rewheel.components.CustomButton
import org.app.rewheel.components.common.ErrorDialog
import org.app.rewheel.components.common.FullScreenLoader
import org.app.rewheel.screens.HomeScreen
import org.app.rewheel.screens.auth.LoginScreen
import org.app.rewheel.viewmodels.AuthViewModel

@Composable
fun ButtonLogout(modifier: Modifier) {

    val authViewModel = AuthViewModel()
    val navigator = LocalNavigator.current!!
    val coroutineScope = rememberCoroutineScope()
    val primaryColor =    MaterialTheme.colorScheme.primary

    var isLoading by remember { mutableStateOf(false) }
    var showErrorDialog by remember { mutableStateOf(false) }

    if (showErrorDialog) {
        ErrorDialog(message =
            "El registro ha fallado, revise su conexion de internet e intente mas tarde" ,
            onDismiss = {
                showErrorDialog = false
            }
        )
    }
    if (isLoading) {
        FullScreenLoader()
    }

    CustomButton(
        text = "Cerrar sesión",
        onClick = {
            coroutineScope.launch {
                isLoading = true
                try {
                    authViewModel.logout()
                    delay(4000)
                    isLoading = false
                    navigator.replace(LoginScreen())
                }catch (e:Exception){
                    isLoading = false
                    println("Error a cerrar sesion: ${e.message}")
                    showErrorDialog = true
                }
            }
        },
        backgroundColor = primaryColor,
        modifier = modifier,
    )

}