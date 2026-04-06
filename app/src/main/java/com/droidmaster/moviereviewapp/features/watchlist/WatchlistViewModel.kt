package com.droidmaster.moviereviewapp.features.watchlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.droidmaster.moviereviewapp.data.dto.MovieDetailsDto
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed class WatchlistUiState {
    object Loading : WatchlistUiState()
    data class Success(val movies: List<WatchlistMovie>) : WatchlistUiState()
    object Empty : WatchlistUiState()
    data class Error(val message: String) : WatchlistUiState()
}

class WatchlistViewModel : ViewModel() {
    private val repository = WatchlistRepository()

    // All watchlisted movie IDs — used to show filled/outline heart icon
    val watchlistIds: StateFlow<Set<Int>> = repository.watchlistIdsFlow()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptySet()
        )

    // Full movie list for the watchlist screen
    val uiState: StateFlow<WatchlistUiState> = repository.watchlistMoviesFlow()
        .map { movies ->
            when {
                movies.isEmpty() -> WatchlistUiState.Empty
                else             -> WatchlistUiState.Success(movies)
            }
        }
        .catch { emit(WatchlistUiState.Error(it.message ?: "Unknown error")) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = WatchlistUiState.Loading
        )

    // Count for profile page
    val watchlistCount: StateFlow<Int> = watchlistIds
        .map { it.size }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

    fun toggleWatchlist(movie: MovieDetailsDto, isLoggedIn: Boolean, onNotLoggedIn: () -> Unit) {
        if (!isLoggedIn) {
            onNotLoggedIn()
            return
        }
        viewModelScope.launch {
            val isCurrentlyWatchlisted = watchlistIds.value.contains(movie.id)
            if (isCurrentlyWatchlisted) {
                repository.removeFromWatchlist(movie.id)
            } else {
                repository.addToWatchlist(
                    WatchlistMovie(
                        id          = movie.id,
                        title       = movie.title,
                        posterPath  = movie.poster_path ?: "",
                        backdropPath = movie.backdrop_path ?: "",
                        voteAverage = movie.vote_average,
                        releaseDate = movie.release_date ?: "",
                        overview    = movie.overview ?: ""
                    )
                )
            }
        }
    }

    fun removeFromWatchlist(movieId: Int) {
        viewModelScope.launch {
            repository.removeFromWatchlist(movieId)
        }
    }

    fun isWatchlisted(movieId: Int): Boolean = watchlistIds.value.contains(movieId)
}