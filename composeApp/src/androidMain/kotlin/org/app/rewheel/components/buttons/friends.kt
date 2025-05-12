package org.app.rewheel.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons

import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.addfriend
import appclient.composeapp.generated.resources.default
import org.app.rewheel.models.User
import org.jetbrains.compose.resources.painterResource
import org.app.rewheel.R



@Composable
fun FriendsRow(){
    Row (modifier = Modifier
        .padding(start = 32.dp, end = 32.dp, top = 32.dp, bottom = 16.dp)
        .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween) {
        Image(
            painter = painterResource(Res.drawable.default),
            contentDescription = null,
            modifier = Modifier
                .height(39.dp)
                .width(39.dp)
                .clip(CircleShape)
                .border(2.dp, Color(0xFFFF8C42), CircleShape),
            contentScale = ContentScale.Crop
        )
        Text(
            text = "Evelio Alvarez",
            style = MaterialTheme.typography.body1,
            modifier = Modifier.padding(start = 16.dp,end = 140.dp),
            overflow = TextOverflow.Ellipsis,
            maxLines = 1


        )
        Row(verticalAlignment = Alignment.CenterVertically){
            IconButton(onClick = {  },
                modifier = Modifier.size(32.dp)) {
                Icon(
                    imageVector = Icons.Default.Close,
                    tint = Color.Red,
                    contentDescription = "Eliminar amigo",
                    modifier = Modifier.size(32.dp)
                )
            }
        }
    }
    Divider(color = Color.LightGray, thickness = 1.dp, modifier = Modifier.padding(horizontal = 32.dp))
}

@Composable
fun SearchRequestRow(){
    Row (modifier = Modifier
        .padding(start = 32.dp, end = 32.dp, top = 32.dp, bottom = 16.dp)
        .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween) {
        Image(
            painter = painterResource(Res.drawable.default),
            contentDescription = null,
            modifier = Modifier
                .height(39.dp)
                .width(39.dp)
                .clip(CircleShape)
                .border(2.dp, Color(0xFFFF8C42), CircleShape),
            contentScale = ContentScale.Crop
        )
        Text(
            text = "Evelio Alvarez",
            style = MaterialTheme.typography.body1,
            modifier = Modifier.padding(start = 16.dp,end = 100.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis


        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = {  },
                modifier = Modifier.size(32.dp)) {
                Icon(
                    imageVector = Icons.Default.Check,
                    tint = Color.Green,
                    contentDescription = "Solicitud de amigo aceptar",
                    modifier = Modifier
                        .size(32.dp)
                        .padding(end = 12.dp)
                )
            }
            IconButton(onClick = {  },
                modifier = Modifier.size(32.dp)) {
                Icon(
                    imageVector = Icons.Default.Close,
                    tint = Color.Red,
                    contentDescription = "Solicitud de amigo rechazar",
                    modifier = Modifier
                        .size(32.dp)

                )
            }
        }

    }
    Divider(color = Color.LightGray, thickness = 1.dp, modifier = Modifier.padding(horizontal = 32.dp))
}

@Composable
fun SearchFriendsRow(user:User){
    Row (modifier = Modifier
        .padding(start = 32.dp, end = 32.dp, top = 32.dp, bottom = 16.dp)
        .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween) {
        Image(
            painter = painterResource(Res.drawable.default),
            contentDescription = null,
            modifier = Modifier
                .height(75.dp)
                .width(75.dp)
                .clip(CircleShape)
                .border(2.dp, Color(0xFFFF8C42), CircleShape),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(
                text =  user.name,
                style = MaterialTheme.typography.h6,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis


            )


                CustomButtonWithIcon(
                    text = "Enviar solicitud",
                    drawableResId = R.drawable.add,
                    onClick = {  },
                    modifier = Modifier
                        .padding(end = 16.dp)
                        .height(56.dp)
                        .width(250.dp),
                    textColor = Color.White,
                    backgroundColor = Color(0xFFFF8C42)
                )

        }



    }
}