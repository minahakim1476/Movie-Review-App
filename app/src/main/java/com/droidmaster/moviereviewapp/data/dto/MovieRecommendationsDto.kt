package com.droidmaster.moviereviewapp.data.dto

import com.droidmaster.moviereviewapp.data.components.RecommendationModel


data class MovieRecommendationsDto(
    val results: List<RecommendationModel> = emptyList(),  // ← 'results' not 'recommendations'
    val page: Int = 0,
    val total_pages: Int = 0,
    val total_results: Int = 0
)