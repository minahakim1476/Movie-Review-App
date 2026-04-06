package com.droidmaster.moviereviewapp.features.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.droidmaster.moviereviewapp.core.network.RetrofitHelper
import com.droidmaster.moviereviewapp.data.api.MovieAPI
import com.droidmaster.moviereviewapp.data.dto.MovieDto
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class SearchUiState(
    val movies: List<MovieDto> = emptyList(),
    val isLoading: Boolean = false,
    val isLoadingMore: Boolean = false,
    val isEndReached: Boolean = false,
    val error: String? = null
)

class SearchViewModel : ViewModel() {
    private val api = RetrofitHelper.getInstance().create(MovieAPI::class.java)

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    // Persists the query text so the screen restores it after back-navigation
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private var currentQuery = ""
    private var currentPage = 1
    private var searchJob: Job? = null

    fun searchMovies(query: String) {
        // Always persist the typed text immediately
        _searchQuery.value = query

        // No-op if the actual search query didn't change
        if (query == currentQuery) return

        searchJob?.cancel()
        currentQuery = query

        if (query.isBlank()) {
            _uiState.value = SearchUiState()
            return
        }

        searchJob = viewModelScope.launch {
            delay(500) // Debounce
            _uiState.value =
                _uiState.value.copy(isLoading = true, movies = emptyList(), error = null)
            currentPage = 1

            try {
                val response = api.searchMovies(query, currentPage)
                val movieList = response.movieList.filter {
                    !it.adult &&
                            it.original_language != "ja" &&
                            it.original_language != "ko" &&
                            it.original_language != "es" &&
                            it.original_language != "cn"
                }
                _uiState.value = SearchUiState(
                    movies = movieList,
                    isLoading = false,
                    isEndReached = currentPage >= response.total_pages
                )
                currentPage++
            } catch (e: Exception) {
                _uiState.value =
                    SearchUiState(error = e.message ?: "Unknown error", isLoading = false)
            }
        }
    }

    fun loadNextPage() {
        if (_uiState.value.isLoadingMore || _uiState.value.isEndReached || currentQuery.isBlank()) return

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoadingMore = true)
            try {
                val response = api.searchMovies(currentQuery, currentPage)
                val updatedList = (_uiState.value.movies + response.movieList).filter {
                    !it.adult &&
                            it.original_language != "ja" &&
                            it.original_language != "ko" &&
                            it.original_language != "es" &&
                            it.original_language != "cn"
                }
                _uiState.value = _uiState.value.copy(
                    movies = updatedList,
                    isLoadingMore = false,
                    isEndReached = currentPage >= response.total_pages
                )
                currentPage++
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(isLoadingMore = false)
            }
        }
    }
}