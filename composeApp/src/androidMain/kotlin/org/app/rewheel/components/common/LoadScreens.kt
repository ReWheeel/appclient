package org.app.rewheel.components.common

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.app.rewheel.components.CustomButton

@Composable
fun <T> LoadScreens(
    loadData: suspend () -> T,
    content: @Composable (T) -> Unit,
    modifier: Modifier = Modifier,
    errorMessage: String = "Hubo un error al cargar. Revise su conexión a internet o intente más tarde.",
) {
    var isLoading by remember { mutableStateOf(true) }
    var hasError by remember { mutableStateOf(false) }
    var data by remember { mutableStateOf<T?>(null) }
    var reloadTrigger by remember { mutableStateOf(0) }

    LaunchedEffect(reloadTrigger) {
        isLoading = true
        hasError = false
        try {
            data = loadData()
        } catch (e: Exception) {
            println("Error: ${e.message}")
            hasError = true
        } finally {
            isLoading = false
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        when {
            isLoading -> {
                FullScreenLoader()
            }

            hasError -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.Center ,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = errorMessage, color = Color.Red,
                        modifier = Modifier.padding(16.dp)
                            .align(Alignment.CenterHorizontally)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    CustomButton(
                        onClick = {
                            reloadTrigger++
                        },
                        text = "Reintentar",
                        modifier = Modifier.fillMaxWidth(0.5f)
                    )
                }
            }

            data != null -> {
                content(data!!)
            }
        }
    }
}
