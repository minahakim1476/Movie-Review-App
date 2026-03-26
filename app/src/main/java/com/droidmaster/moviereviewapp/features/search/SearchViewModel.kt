package com.droidmaster.moviereviewapp.features.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.droidmaster.moviereviewapp.core.network.RetrofitHelper
import com.droidmaster.moviereviewapp.core.network.utils.Resource
import com.droidmaster.moviereviewapp.data.api.MovieAPI
import com.droidmaster.moviereviewapp.data.dto.MovieDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SearchViewModel : ViewModel() {
    private val api = RetrofitHelper.getInstance().create(MovieAPI::class.java)

    private val _searchResult = MutableStateFlow<Resource<List<MovieDto>>>(Resource.Success(emptyList()))
    val searchResult: StateFlow<Resource<List<MovieDto>>> = _searchResult.asStateFlow()

    fun searchMovies(query: String) {
        if (query.isBlank()) {
            _searchResult.value = Resource.Success(emptyList())
            return
        }
        viewModelScope.launch {
            _searchResult.value = Resource.Loading()
            try {
                val response = api.searchMovies(query)
                _searchResult.value = Resource.Success(response.movieList)
            } catch (e: Exception) {
                _searchResult.value = Resource.Error(e.message ?: "Unknown error")
            }
        }
    }
}