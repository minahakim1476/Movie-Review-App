package com.droidmaster.moviereviewapp.data.dto

import com.example.tmdbteset.Dates
import com.google.gson.annotations.SerializedName

data class MovieListDto(
    val dates: Dates? = null,          // nullable — not returned by popular/top_rated/upcoming
    val page: Int = 0,
    @SerializedName("results") val movieList: List<MovieDto> = emptyList(),
    val total_pages: Int = 0,
    val total_results: Int = 0
)