package com.droidmaster.moviereviewapp.data.dto

import com.example.tmdbteset.Dates
import com.google.gson.annotations.SerializedName

data class MovieListDto(
    val dates: Dates,
    val page: Int,
    @SerializedName("results") val movieList: List<MovieDto>,
    val total_pages: Int,
    val total_results: Int
)
