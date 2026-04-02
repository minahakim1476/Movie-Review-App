package com.droidmaster.moviereviewapp.features.home.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.droidmaster.moviereviewapp.core.network.utils.Resource
import com.droidmaster.moviereviewapp.data.dto.MovieDto
import com.droidmaster.moviereviewapp.data.dto.MovieListDto
import com.droidmaster.moviereviewapp.ui.theme.AccentRed
import com.droidmaster.moviereviewapp.ui.theme.TextPrimary

@Composable
fun MovieSection(
    title: String,
    resource: Resource<MovieListDto>,
    onSeeAllClick: () -> Unit,
    onMovieClick: (MovieDto) -> Unit
) {
    Column(modifier = Modifier.padding(vertical = 12.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.width(4.dp).height(18.dp).background(AccentRed, RoundedCornerShape(2.dp)))
                Spacer(Modifier.width(10.dp))
                Text(title, fontSize = 14.sp, fontWeight = FontWeight.Black, color = TextPrimary, letterSpacing = 2.sp)
            }
            Text(
                text = "See All",
                fontSize = 12.sp,
                color = AccentRed,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable { onSeeAllClick() }
            )
        }

        when (resource) {
            is Resource.Loading -> ShimmerMovieRow()
            is Resource.Error   -> ErrorRow(resource.message)
            is Resource.Success -> {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp)
                ) {
                    items(resource.data.movieList) { movie ->
                        MovieCard(movie = movie, onClick = { onMovieClick(movie) })
                    }
                }
            }
        }
    }
}
