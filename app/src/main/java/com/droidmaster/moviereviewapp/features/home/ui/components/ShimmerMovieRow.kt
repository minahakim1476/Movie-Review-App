package com.droidmaster.moviereviewapp.features.home.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.droidmaster.moviereviewapp.ui.theme.CardDark

@Composable
fun ShimmerMovieRow() {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(horizontal = 20.dp)
    ) {
        items(5) {
            Box(
                modifier = Modifier
                    .width(130.dp)
                    .height(185.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(CardDark)
            )
        }
    }
}