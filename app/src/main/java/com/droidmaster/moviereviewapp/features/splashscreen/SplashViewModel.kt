package com.droidmaster.moviereviewapp.features.splashscreen

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.droidmaster.moviereviewapp.core.network.utils.AppPreferences
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SplashViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = AppPreferences(application)

    val isOnboardingCompleted: StateFlow<Boolean?> = prefs.isOnboardingCompleted
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null // null = still loading
        )

    fun setOnboardingCompleted() {
        viewModelScope.launch {
            prefs.setOnboardingCompleted()
        }
    }
}