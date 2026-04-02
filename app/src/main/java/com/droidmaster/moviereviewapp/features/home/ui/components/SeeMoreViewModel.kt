package com.droidmaster.moviereviewapp.features.home.ui.components

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.droidmaster.moviereviewapp.core.network.RetrofitHelper
import com.droidmaster.moviereviewapp.core.network.utils.Resource
import com.droidmaster.moviereviewapp.data.api.MovieAPI
import com.droidmaster.moviereviewapp.data.dto.MovieDto
import com.droidmaster.moviereviewapp.data.dto.MovieListDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class SeeMoreUiState(
    val movies: List<MovieDto> = emptyList(),
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val error: String? = null,
    val page: Int = 1,
    val totalPages: Int = 1,
    val endReached: Boolean = false
)

class SeeMoreViewModel : ViewModel() {
    private val api = RetrofitHelper.getInstance().create(MovieAPI::class.java)

    private val _uiState = MutableStateFlow(SeeMoreUiState())
    val uiState: StateFlow<SeeMoreUiState> = _uiState

    fun loadMovies(category: String, reset: Boolean = false) {
        if (_uiState.value.isLoading || (_uiState.value.endReached && !reset)) return

        viewModelScope.launch {
            if (reset) {
                _uiState.value = SeeMoreUiState(isLoading = true)
            } else {
                _uiState.value = _uiState.value.copy(isLoading = true)
            }

            val currentPage = if (reset) 1 else _uiState.value.page
            val result = try {
                val response = when (category) {
                    "NOW PLAYING" -> api.getNowPlayingMovies(currentPage)
                    "POPULAR"     -> api.getPopularMovies(currentPage)
                    "TOP RATED"   -> api.getTopRatedMovies(currentPage)
                    "UPCOMING"    -> api.getUpcomingMovies(currentPage)
                    else          -> throw Exception("Unknown category")
                }
                Resource.Success(response)
            } catch (e: Exception) {
                Resource.Error(e.message ?: "Unknown error")
            }

            when (result) {
                is Resource.Success -> {
                    val newList = _uiState.value.movies + result.data!!.movieList
                    _uiState.value = _uiState.value.copy(
                        movies = newList,
                        isLoading = false,
                        page = currentPage + 1,
                        totalPages = result.data.total_pages,
                        endReached = currentPage >= result.data.total_pages,
                        error = null
                    )
                }
                is Resource.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = result.message
                    )
                }
                else -> {}
            }
        }
    }
}
