package com.droidmaster.moviereviewapp.features.seemore

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.droidmaster.moviereviewapp.core.network.RetrofitHelper
import com.droidmaster.moviereviewapp.data.api.MovieAPI
import com.droidmaster.moviereviewapp.data.dto.MovieDto
import com.droidmaster.moviereviewapp.data.dto.MovieListDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class SeeMoreUiState {
    object Loading : SeeMoreUiState()
    data class Success(
        val movies: List<MovieDto>, 
        val isLoadingMore: Boolean = false, 
        val isEndReached: Boolean = false
    ) : SeeMoreUiState()
    data class Error(val message: String) : SeeMoreUiState()
}

class SeeMoreViewModel : ViewModel() {
    private val api = RetrofitHelper.getInstance().create(MovieAPI::class.java)

    private val _uiState = MutableStateFlow<SeeMoreUiState>(SeeMoreUiState.Loading)
    val uiState: StateFlow<SeeMoreUiState> = _uiState.asStateFlow()

    private var currentPage = 1
    private var allMovies = mutableListOf<MovieDto>()
    private var isEndReached = false

    fun loadMovies(category: String) {
        if (isEndReached) return
        
        val currentState = _uiState.value
        if (currentState is SeeMoreUiState.Success && currentState.isLoadingMore) return

        viewModelScope.launch {
            if (currentPage == 1) {
                _uiState.value = SeeMoreUiState.Loading
            } else if (currentState is SeeMoreUiState.Success) {
                _uiState.value = currentState.copy(isLoadingMore = true)
            }

            try {
                val response = fetchMoviesByCategory(category, currentPage)
                allMovies.addAll(response.movieList)
                isEndReached = currentPage >= response.total_pages
                
                _uiState.value = SeeMoreUiState.Success(
                    movies = allMovies.toList(),
                    isLoadingMore = false,
                    isEndReached = isEndReached
                )
                currentPage++
            } catch (e: Exception) {
                if (currentPage == 1) {
                    _uiState.value = SeeMoreUiState.Error(e.message ?: "Unknown error")
                } else if (currentState is SeeMoreUiState.Success) {
                    _uiState.value = currentState.copy(isLoadingMore = false)
                }
            }
        }
    }

    private suspend fun fetchMoviesByCategory(category: String, page: Int): MovieListDto {
        return when (category.uppercase()) {
            "NOW PLAYING" -> api.getNowPlayingMovies(page)
            "POPULAR"     -> api.getPopularMovies(page)
            "TOP RATED"   -> api.getTopRatedMovies(page)
            "UPCOMING"    -> api.getUpcomingMovies(page)
            else          -> throw IllegalArgumentException("Unknown category: $category")
        }
    }
}
