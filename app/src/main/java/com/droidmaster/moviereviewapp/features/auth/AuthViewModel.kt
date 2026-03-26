package com.droidmaster.moviereviewapp.features.auth

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthViewModel : ViewModel() {
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun login(email: String, password: String, onSuccess: () -> Unit) {
        // Mock login logic
        _isLoading.value = true
        // Simulate network call
        onSuccess()
        _isLoading.value = false
    }

    fun signUp(name: String, email: String, password: String, onSuccess: () -> Unit) {
        // Mock signup logic
        _isLoading.value = true
        // Simulate network call
        onSuccess()
        _isLoading.value = false
    }
}