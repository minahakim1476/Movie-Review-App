package com.droidmaster.moviereviewapp.features.auth

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthViewModel : ViewModel() {
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    fun login(email: String, password: String, onSuccess: () -> Unit) {
        // Mock login logic
        _isLoading.value = true
        // Simulate network call
        _isLoggedIn.value = true
        onSuccess()
        _isLoading.value = false
    }

    fun logout() {
        _isLoggedIn.value = false
    }

    fun signUp(name: String, email: String, password: String, onSuccess: () -> Unit) {
        // Mock signup logic
        _isLoading.value = true
        // Simulate network call
        _isLoggedIn.value = true
        onSuccess()
        _isLoading.value = false
    }
}
