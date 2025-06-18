package org.app.rewheel.screens.friends

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen
import org.app.rewheel.components.bars.TopBar
import org.app.rewheel.components.common.StateContent
import org.app.rewheel.components.friends.Podium
import org.app.rewheel.components.friends.RankingList
import org.app.rewheel.data.AppContainer
import org.app.rewheel.models.User
import org.app.rewheel.state.LoadScreenModel

data class LeaderboardData(val me: User, val users: List<User>)

class LeaderboardScreenModel : LoadScreenModel<LeaderboardData>() {
    override suspend fun fetch(): LeaderboardData {
        val me = AppContainer.users.me()
        return LeaderboardData(me, AppContainer.friends.getLeaderboard(me.uuid).sortedByDescending { it.points ?: 0 })
    }
}

class LeaderboardScreen : Screen {
    @Composable
    override fun Content() {
        val model = rememberScreenModel { LeaderboardScreenModel() }

        Column(modifier = Modifier.fillMaxSize()) {
            TopBar(title = "Tabla de posiciones")
            StateContent(model) { data ->
                Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
                    Podium(data.users.take(3), data.me.uuid)
                    RankingList(data.users.drop(3), data.me.uuid, modifier = Modifier.weight(1f))
                }
            }
        }
    }
}
