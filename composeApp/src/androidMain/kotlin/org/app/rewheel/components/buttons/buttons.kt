package org.app.rewheel.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Text
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
//import org.app.rewheel.screens.SocialLoginButton

@Composable
fun CustomButton(
    text: String,
    onClick: () -> Unit,
    backgroundColor: Color = MaterialTheme.colorScheme.primary,
    enabled: Boolean = true,
    textColor: Color = Color.White,
    fontSize: Int = 16,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(backgroundColor = backgroundColor),
        enabled = enabled
    ) {
        Text(
            text = text,
            color = textColor,
            fontSize = fontSize.sp
        )
    }
}

@Composable
fun CustomButtonWithIcon(
    text: String,
    drawableResId: Int,
    onClick: () -> Unit,
    backgroundColor: Color,
    enabled: Boolean = true,
    textColor: Color = Color.White,
    fontSize: Int = 16,
    iconSize: Dp = 24.dp,
    iconTint: Color? = null,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(backgroundColor = backgroundColor),
        enabled = enabled
    ) {
        Text(
            text = text,
            color = textColor,
            fontSize = fontSize.sp
        )
        Spacer(modifier = Modifier.width(12.dp))
        Image(
            painter = painterResource(id = drawableResId),
            contentDescription = null,
            modifier = Modifier
                            .size(iconSize),
            colorFilter = iconTint?.let { ColorFilter.tint(it) }
        )
    }
}

@Composable
fun TextButtonWithIcon(
    text: String,
    drawableResId: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    iconSize: Dp = 20.dp,
    textColor: Color = MaterialTheme.colorScheme.primary,
    iconTint: Color = Color.Unspecified,
    fontSize: TextUnit = 14.sp,
    backgroundColor: Color = Color.Transparent,
    enabled: Boolean = true,
) {
    TextButton(
        onClick = onClick,
        modifier = modifier
            .shadow(
                elevation = 2.dp,
                shape = RoundedCornerShape(8.dp),
                spotColor = Color.Gray.copy(alpha = 0.3f)
            )
            .clip(RoundedCornerShape(8.dp))
            .background(backgroundColor),
        shape = RoundedCornerShape(8.dp),
        enabled = enabled
    ){
        Icon(
            painter = painterResource(id = drawableResId),
            contentDescription = null,
            modifier = Modifier.size(iconSize),
            tint = if (iconTint == Color.Unspecified) Color.Unspecified else iconTint
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = text,
            color = textColor,
            fontSize = fontSize
        )
    }
}


@Composable
fun FilterButton(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .padding(8.dp)
            .shadow(4.dp, RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        colors = ButtonDefaults.buttonColors(
            backgroundColor = Color.White,
            contentColor = if (selected) Color(0xFFFF8C42) else Color.Black
        ),
        elevation = ButtonDefaults.elevation(
            defaultElevation = 6.dp,
            pressedElevation = 8.dp
        )
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            color = if (selected) Color(0xFFFF8C42) else Color.Black
        )
    }
}

@Composable
fun FiltersRow() {
    val filterOptions = listOf(
        "Todos",
        "Comida",
        "Ropa",
        "Tecnología",
        "Calzado",
        "Vuelos",
        "Accesorios"
    )

    var selectedIndex by remember { mutableStateOf(0) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        filterOptions.forEachIndexed { index, option ->
            FilterButton(
                text = option,
                selected = selectedIndex == index,
                onClick = { selectedIndex = index }
            )
        }
    }
}
