package com.droidmaster.moviereviewapp.features.genre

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

sealed class GenreMoviesUiState {
    object Loading : GenreMoviesUiState()
    data class Success(
        val movies: List<MovieDto>,
        val isLoadingMore: Boolean = false,
        val isEndReached: Boolean = false
    ) : GenreMoviesUiState()
    data class Error(val message: String) : GenreMoviesUiState()
}

class GenreMoviesViewModel : ViewModel() {
    private val api = RetrofitHelper.getInstance().create(MovieAPI::class.java)

    private val _uiState = MutableStateFlow<GenreMoviesUiState>(GenreMoviesUiState.Loading)
    val uiState: StateFlow<GenreMoviesUiState> = _uiState.asStateFlow()

    private var currentPage = 1
    private var allMovies = mutableListOf<MovieDto>()
    private var isEndReached = false
    private var currentGenreId = -1

    fun loadMovies(genreId: Int) {
        // Reset if genre changed
        if (genreId != currentGenreId) {
            currentGenreId = genreId
            currentPage = 1
            allMovies.clear()
            isEndReached = false
            _uiState.value = GenreMoviesUiState.Loading
        }

        if (isEndReached) return
        val currentState = _uiState.value
        if (currentState is GenreMoviesUiState.Success && currentState.isLoadingMore) return

        viewModelScope.launch {
            if (currentPage > 1 && currentState is GenreMoviesUiState.Success) {
                _uiState.value = currentState.copy(isLoadingMore = true)
            }

            try {
                val response: MovieListDto = api.getMoviesByGenre(genreId, currentPage)
                allMovies.addAll(response.movieList)
                isEndReached = currentPage >= response.total_pages

                _uiState.value = GenreMoviesUiState.Success(
                    movies = allMovies.toList(),
                    isLoadingMore = false,
                    isEndReached = isEndReached
                )
                currentPage++
            } catch (e: Exception) {
                if (currentPage == 1) {
                    _uiState.value = GenreMoviesUiState.Error(e.message ?: "Unknown error")
                } else if (currentState is GenreMoviesUiState.Success) {
                    _uiState.value = currentState.copy(isLoadingMore = false)
                }
            }
        }
    }
}