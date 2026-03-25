package com.droidmaster.moviereviewapp.data.dto

data class MovieReviewDto(
    val results: List<ReviewDto> = emptyList(),
    val page: Int = 0,
    val total_pages: Int = 0,
    val total_results: Int = 0
)
