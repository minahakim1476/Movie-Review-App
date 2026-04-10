package com.droidmaster.moviereviewapp.features.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.droidmaster.moviereviewapp.features.watchlist.WatchlistRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.UserProfileChangeRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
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

sealed class ProfileUpdateState {
    object Idle : ProfileUpdateState()
    object Loading : ProfileUpdateState()
    object Success : ProfileUpdateState()
    data class Error(val message: String) : ProfileUpdateState()
}

class ProfileViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()

    private val _userProfile = MutableStateFlow(UserProfile())
    val userProfile: StateFlow<UserProfile> = _userProfile.asStateFlow()

    private val _updateState = MutableStateFlow<ProfileUpdateState>(ProfileUpdateState.Idle)
    val updateState: StateFlow<ProfileUpdateState> = _updateState.asStateFlow()

    private val watchlistRepository = WatchlistRepository()

    val watchlistCount: StateFlow<Int> = auth.currentUser?.uid?.let { uid ->
        watchlistRepository.getWatchlistCount(uid)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)
    } ?: MutableStateFlow(0)

    // ── Auth state listener ───────────────────────────────────────
    // This fires on sign-in and sign-out, but NOT on profile updates.
    // That is why we also expose refreshUserProfile() to be called
    // explicitly after updateProfile() completes in AuthViewModel.
    private val authListener = FirebaseAuth.AuthStateListener { firebaseAuth ->
        loadProfileFrom(firebaseAuth.currentUser)
    }

    init {
        auth.addAuthStateListener(authListener)
    }

    override fun onCleared() {
        super.onCleared()
        auth.removeAuthStateListener(authListener)
    }

    // ── Called by AuthViewModel after sign-up + updateProfile ─────
    // Firebase's AuthStateListener does NOT fire when only the display
    // name changes, so we must pull the latest user explicitly.
    fun refreshUserProfile() {
        loadProfileFrom(auth.currentUser)
    }

    // ── Internal helper ───────────────────────────────────────────
    private fun loadProfileFrom(user: FirebaseUser?) {
        if (user == null) {
            _userProfile.value = UserProfile()
            return
        }

        val creationTime = user.metadata?.creationTimestamp ?: 0L
        val dateStr = if (creationTime > 0) {
            SimpleDateFormat("MMM yyyy", Locale.getDefault()).format(Date(creationTime))
        } else ""

        _userProfile.value = UserProfile(
            name        = user.displayName ?: "",
            email       = user.email ?: "",
            photoUrl    = user.photoUrl?.toString(),
            memberSince = dateStr,
            watchlistCount = 0,
            reviewsCount   = 0
        )
    }

    // ── Update display name ───────────────────────────────────────
    fun updateProfile(name: String) {
        val user = auth.currentUser ?: run {
            _updateState.value = ProfileUpdateState.Error("Not logged in")
            return
        }

        if (name.isBlank()) {
            _updateState.value = ProfileUpdateState.Error("Name cannot be empty")
            return
        }

        viewModelScope.launch {
            _updateState.value = ProfileUpdateState.Loading
            try {
                val profileUpdate = UserProfileChangeRequest.Builder()
                    .setDisplayName(name.trim())
                    .build()
                user.updateProfile(profileUpdate).await()

                // Immediately reflect the change locally without waiting for
                // the AuthStateListener (which won't fire for profile updates)
                _userProfile.value = _userProfile.value.copy(name = name.trim())
                _updateState.value = ProfileUpdateState.Success
            } catch (e: Exception) {
                _updateState.value = ProfileUpdateState.Error(e.message ?: "Update failed")
            }
        }
    }

    fun resetUpdateState() {
        _updateState.value = ProfileUpdateState.Idle
    }
}