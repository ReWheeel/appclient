package org.app.rewheel.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import org.app.rewheel.config.HttpClientProvider
import org.app.rewheel.models.Friendship
import org.app.rewheel.models.User
import org.app.rewheel.serviceImpl.AuthServiceImpl
import org.app.rewheel.serviceImpl.FriendshipServiceImpl
import org.app.rewheel.serviceImpl.UserServiceImpl
import org.app.rewheel.storage.TokenStorage
import org.app.rewheel.usescase.AuthUseCase
import org.app.rewheel.usescase.FriendshipUseCase
import org.app.rewheel.usescase.UserUseCase

class FriendsViewModel : ViewModel() {
    private val authService = AuthServiceImpl(
        client = HttpClientProvider.client,
        tokenStorage = TokenStorage
    )
    private val friendshipService = FriendshipServiceImpl(
        client = HttpClientProvider.client,
        tokenStorage = TokenStorage
    )
    private val userUseService = UserServiceImpl(
        client = HttpClientProvider.client,
        tokenStorage = TokenStorage
    )

    private val _user = mutableStateOf<User?>(null)
    val user = _user as State<User?>
    
    private val _friends = mutableStateOf<List<Friendship>>(emptyList())
    val friends = _friends as State<List<Friendship>>
    
    private val _pendingFriends = mutableStateOf<List<Friendship>>(emptyList())
    val pendingFriends = _pendingFriends as State<List<Friendship>>

    private val _leaderboardUsers = mutableStateOf<List<User>>(emptyList())
    val leaderboardUsers: State<List<User>> = _leaderboardUsers

    private val authUseCase = AuthUseCase(authService = authService)
    private val userUseCase = UserUseCase(userService = userUseService)
    private val friendshipUseCase = FriendshipUseCase(friendshipService = friendshipService, authUseCase = authUseCase)


    private val _loading = mutableStateOf(false)

    suspend fun fetchUser(): User {
        val result = authUseCase.me()
        _user.value = result
        loadFriends()
        return result
    }

    private suspend fun loadFriends() {
        _friends.value = friendshipUseCase.getAllMyFriendships()
        _pendingFriends.value = friendshipUseCase.getMyPendingFriendships()
    }



    suspend fun addFriend(userId: String) {
        friendshipUseCase.sendFriendshipRequest(userId)
        loadFriends()
    }
    suspend fun acceptFriend(userId: String)  {
        friendshipUseCase.friendshipAccept(userId)
        val friend_accepted = _pendingFriends.value.find( { it.friend.uuid == userId })
        if (friend_accepted != null) {
            _pendingFriends.value = _pendingFriends.value - friend_accepted
            _friends.value = _friends.value + friend_accepted
        }
    //        loadFriends()
    }
    suspend fun rejectFriend(userId: String) {
         friendshipUseCase.friendshipReject(userId)
        val friend_rejected = _pendingFriends.value.find( { it.friend.uuid == userId })
        if (friend_rejected != null) {
            _pendingFriends.value = _pendingFriends.value - friend_rejected
        }
//        loadFriends()
    }
    suspend fun deleteFriend(userId: String) {
        friendshipUseCase.friendshipDelete(userId)
        val friend_rejected = _friends.value.find( { it.friend.uuid == userId })
        if (friend_rejected != null) {
            _friends.value = _friends.value - friend_rejected
        }
//        loadFriends()
    }



    suspend fun leaderboardFriendship(): List<User> {
        return friendshipUseCase.leaderboardFriendship()
    }

    suspend fun getUserForSearch(): List<User> {
        return friendshipUseCase.getUnknownUsers()
   }

}