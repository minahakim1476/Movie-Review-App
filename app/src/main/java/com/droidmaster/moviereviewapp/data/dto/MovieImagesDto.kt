package com.droidmaster.moviereviewapp.data.dto

import com.example.tmdbteset.Backdrop
import com.example.tmdbteset.Logo
import com.example.tmdbteset.Poster

data class MovieImagesDto(
    val backdrops: List<Backdrop>,
    val id: Int,
    val logos: List<Logo>,
    val posters: List<Poster>
)
