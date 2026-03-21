package com.droidmaster.moviereviewapp.data.dto

import com.example.tmdbteset.AuthorDetails

data class MovieReviewDto(
    val author: String,
    val author_details: AuthorDetails,
    val content: String,
    val created_at: String,
    val id: String,
    val updated_at: String,
    val url: String
)
