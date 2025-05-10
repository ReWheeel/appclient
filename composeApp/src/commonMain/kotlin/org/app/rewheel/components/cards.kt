package org.app.rewheel.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.default
import org.app.rewheel.models.Reward
import org.jetbrains.compose.resources.painterResource

@Composable
fun CouponCard(
    reward: Reward,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .fillMaxWidth()
            .height(140.dp)
            .clickable{onClick()},
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            Image(
                painter = painterResource(Res.drawable.default),
                contentDescription = null,
                modifier = Modifier
                    .size(100.dp)
            )
            //            AsyncImage(
//                model = reward.image_url,
//                contentDescription = "Logo ${reward.business.name}",
//                modifier = Modifier.size(100.dp)
//            )

            Spacer(modifier = Modifier.width(24.dp))

            Column(
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxHeight()
            ) {
                Text(
                    text = reward.business.name,
                    style = MaterialTheme.typography.h6
                )
                Text(
                    text = reward.title,
                    style = MaterialTheme.typography.subtitle1.copy(fontWeight = FontWeight.Bold),
                    color = Color(0xFFFF8C42)
                )
                Text(
                    text = reward.descrition,
                    style = MaterialTheme.typography.caption,
                    color = Color.Gray,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${reward.points} puntos",
                    style = MaterialTheme.typography.body2,
                    color = Color.Blue
                )
            }
        }
    }
}