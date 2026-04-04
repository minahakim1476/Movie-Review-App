package com.droidmaster.moviereviewapp.features.profile

import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class UserProfile(
    val name: String = "",
    val email: String = "",
    val photoUrl: String? = null,
    val memberSince: String = "",
    val watchlistCount: Int = 0,
    val reviewsCount: Int = 0
)

class ProfileViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()

    private val _userProfile = MutableStateFlow(UserProfile())
    val userProfile: StateFlow<UserProfile> = _userProfile.asStateFlow()

    // Auth state listener — updates profile whenever auth changes
    private val authListener = FirebaseAuth.AuthStateListener { firebaseAuth ->
        val user = firebaseAuth.currentUser
        if (user != null) {
            val creationTime = user.metadata?.creationTimestamp ?: 0L
            val dateStr = if (creationTime > 0) {
                SimpleDateFormat("MMM yyyy", Locale.getDefault()).format(Date(creationTime))
            } else ""

            _userProfile.value = UserProfile(
                name         = user.displayName ?: "",
                email        = user.email ?: "",
                photoUrl     = user.photoUrl?.toString(),
                memberSince  = dateStr,
                watchlistCount = 0,
                reviewsCount   = 0
            )
        } else {
            _userProfile.value = UserProfile()
        }
    }

    init {
        auth.addAuthStateListener(authListener)
    }

    override fun onCleared() {
        super.onCleared()
        auth.removeAuthStateListener(authListener)
    }

    fun updateProfile(name: String, email: String) {
        _userProfile.value = _userProfile.value.copy(name = name, email = email)
    }
}