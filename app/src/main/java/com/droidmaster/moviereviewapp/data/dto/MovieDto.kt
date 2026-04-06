package com.droidmaster.moviereviewapp.data.dto

data class MovieDto(
    val adult: Boolean = false,
    val backdrop_path: String? = null,
    val genre_ids: List<Int> = emptyList(),
    val id: Int = 0,
    val original_language: String = "",
    val original_title: String = "",
    val overview: String = "",
    val popularity: Double = 0.0,
    val poster_path: String? = null,
    val title: String = "",
    val release_date: String = "",
    val vote_average: Float = 0f,
)