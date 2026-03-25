package com.droidmaster.moviereviewapp.data.dto

import com.droidmaster.moviereviewapp.data.components.AuthorDetails

data class ReviewDto(
    val author: String? = null,
    val author_details: AuthorDetails? = null,
    val content: String? = null,
    val created_at: String? = null,
    val id: String? = null,
    val updated_at: String? = null,
    val url: String? = null
)