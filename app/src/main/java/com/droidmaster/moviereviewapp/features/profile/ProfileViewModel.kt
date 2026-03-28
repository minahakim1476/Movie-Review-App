package com.droidmaster.moviereviewapp.features.profile

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class UserProfile(
    val name: String,
    val email: String,
    val memberSince: String,
    val watchlistCount: Int,
    val reviewsCount: Int
)

class ProfileViewModel : ViewModel() {
    private val _userProfile = MutableStateFlow(
        UserProfile(
            name = "ALEX MORGAN",
            email = "alex.morgan@email.com",
            memberSince = "June 2023",
            watchlistCount = 12,
            reviewsCount = 8
        )
    )
    val userProfile: StateFlow<UserProfile> = _userProfile.asStateFlow()

    fun updateProfile(name: String, email: String) {
        _userProfile.value = _userProfile.value.copy(name = name, email = email)
    }
}
