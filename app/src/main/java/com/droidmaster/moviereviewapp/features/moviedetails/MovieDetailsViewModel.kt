package com.droidmaster.moviereviewapp.features.moviedetails

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.droidmaster.moviereviewapp.core.network.RetrofitHelper
import com.droidmaster.moviereviewapp.core.network.utils.Resource
import com.droidmaster.moviereviewapp.data.api.MovieAPI
import com.droidmaster.moviereviewapp.data.dto.MovieDetailsDto
import com.droidmaster.moviereviewapp.data.dto.MovieRecommendationsDto
import com.droidmaster.moviereviewapp.data.dto.MovieReviewDto
import com.example.tmdbteset.Backdrop
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

// MovieDetailsUiState
data class MovieDetailsUiState(
    val movie:           Resource<MovieDetailsDto>         = Resource.Loading(),
    val images:          Resource<List<Backdrop>>       = Resource.Loading(),
    val reviews:         Resource<MovieReviewDto>          = Resource.Loading(),
    val recommendations: Resource<MovieRecommendationsDto> = Resource.Loading(),
)

class MovieDetailsViewModel : ViewModel() {

    private val api = RetrofitHelper.getInstance().create(MovieAPI::class.java)

    private val _uiState = MutableStateFlow(MovieDetailsUiState())
    val uiState: StateFlow<MovieDetailsUiState> = _uiState

    fun loadMovie(movieId: Int) {
        viewModelScope.launch {
            _uiState.value = MovieDetailsUiState()

            val detailsDeferred         = async { safeCall { api.getMovieDetails(movieId) } }
            // MovieDetailsViewModel — fix the images call
            val imagesDeferred   = async { safeCall { api.getMovieImages(movieId).backdrops } }
            val reviewsDeferred  = async { safeCall { api.getMovieReviews(movieId) } }          // ← whole DTO
            val recsDeferred     = async { safeCall { api.getMovieRecommendations(movieId) } }  // ← whole DTO

            Log.d("recs" , recsDeferred.await().toString())

            _uiState.value = MovieDetailsUiState(
                movie = detailsDeferred.await(),
                images = imagesDeferred.await(),
                reviews = reviewsDeferred.await(),
                recommendations = recsDeferred.await(),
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