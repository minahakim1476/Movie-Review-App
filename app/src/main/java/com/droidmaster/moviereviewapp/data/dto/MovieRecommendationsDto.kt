package com.droidmaster.moviereviewapp.data.dto

import com.example.tmdbteset.RecommendationModel

data class MovieRecommendationsDto(
    val page: Int,
    val recommendations: List<RecommendationModel>,
    val total_pages: Int,
    val total_results: Int
)