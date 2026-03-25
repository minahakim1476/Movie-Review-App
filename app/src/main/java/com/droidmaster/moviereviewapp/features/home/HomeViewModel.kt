package com.droidmaster.moviereviewapp.features.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.droidmaster.moviereviewapp.core.network.RetrofitHelper
import com.droidmaster.moviereviewapp.core.network.utils.Resource
import com.droidmaster.moviereviewapp.data.api.MovieAPI
import com.droidmaster.moviereviewapp.data.dto.MovieListDto
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class HomeUiState(
    val nowPlaying: Resource<MovieListDto> = Resource.Loading(),
    val popular: Resource<MovieListDto> = Resource.Loading(),
    val topRated: Resource<MovieListDto> = Resource.Loading(),
    val upcoming: Resource<MovieListDto> = Resource.Loading(),
)

class HomeViewModel : ViewModel() {

    private val api = RetrofitHelper.getInstance().create(MovieAPI::class.java)

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    init {
        fetchAllSections()
    }

    fun fetchAllSections() {
        viewModelScope.launch {
            _uiState.value = HomeUiState()

            val nowPlayingDeferred = async { safeCall { api.getNowPlayingMovies() } }
            val popularDeferred    = async { safeCall { api.getPopularMovies() } }
            val topRatedDeferred   = async { safeCall { api.getTopRatedMovies() } }
            val upcomingDeferred   = async { safeCall { api.getUpcomingMovies() } }

            _uiState.value = HomeUiState(
                nowPlaying = nowPlayingDeferred.await(),
                popular = popularDeferred.await(),
                topRated = topRatedDeferred.await(),
                upcoming = upcomingDeferred.await(),
            )
        }
    }

    private suspend fun <T> safeCall(call: suspend () -> T): Resource<T> {
        return try {
            Resource.Success(call())
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Unknown error")
        }
    }
}