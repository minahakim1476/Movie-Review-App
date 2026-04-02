package com.droidmaster.moviereviewapp.features.moviedetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.droidmaster.moviereviewapp.core.network.RetrofitHelper
import com.droidmaster.moviereviewapp.data.api.MovieAPI
import com.droidmaster.moviereviewapp.data.dto.ReviewDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class ReviewsUiState {
    object Loading : ReviewsUiState()
    data class Success(
        val reviews: List<ReviewDto>,
        val isLoadingMore: Boolean = false,
        val isEndReached: Boolean = false
    ) : ReviewsUiState()
    data class Error(val message: String) : ReviewsUiState()
}

class ReviewsViewModel : ViewModel() {
    private val api = RetrofitHelper.getInstance().create(MovieAPI::class.java)

    private val _uiState = MutableStateFlow<ReviewsUiState>(ReviewsUiState.Loading)
    val uiState: StateFlow<ReviewsUiState> = _uiState.asStateFlow()

    private var currentPage = 1
    private var allReviews = mutableListOf<ReviewDto>()
    private var isEndReached = false

    fun loadReviews(movieId: Int) {
        if (isEndReached) return
        
        val currentState = _uiState.value
        if (currentState is ReviewsUiState.Success && currentState.isLoadingMore) return

        viewModelScope.launch {
            if (currentPage == 1) {
                _uiState.value = ReviewsUiState.Loading
            } else if (currentState is ReviewsUiState.Success) {
                _uiState.value = currentState.copy(isLoadingMore = true)
            }

            try {
                val response = api.getMovieReviews(movieId, currentPage)
                allReviews.addAll(response.results)
                isEndReached = currentPage >= response.total_pages
                
                _uiState.value = ReviewsUiState.Success(
                    reviews = allReviews.toList(),
                    isLoadingMore = false,
                    isEndReached = isEndReached
                )
                currentPage++
            } catch (e: Exception) {
                if (currentPage == 1) {
                    _uiState.value = ReviewsUiState.Error(e.message ?: "Unknown error")
                } else if (currentState is ReviewsUiState.Success) {
                    _uiState.value = currentState.copy(isLoadingMore = false)
                }
            }
        }
    }
}
