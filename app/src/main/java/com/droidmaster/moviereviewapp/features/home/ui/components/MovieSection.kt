package com.droidmaster.moviereviewapp.features.home.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.droidmaster.moviereviewapp.core.network.utils.Resource
import com.droidmaster.moviereviewapp.data.dto.MovieDto
import com.droidmaster.moviereviewapp.data.dto.MovieListDto
import com.droidmaster.moviereviewapp.ui.theme.AccentRed
import com.droidmaster.moviereviewapp.ui.theme.CardDark
import com.droidmaster.moviereviewapp.ui.theme.StarGold
import com.droidmaster.moviereviewapp.ui.theme.TextPrimary
import com.droidmaster.moviereviewapp.ui.theme.TextSecondary

// ── Fixed card dimensions ─────────────────────────────────────────────────────
val CARD_WIDTH    = 130.dp
val POSTER_HEIGHT = 185.dp

// Title area is always exactly 2 lines tall so no card ever shifts its neighbours.
// 2 lines × 17sp lineHeight = 34sp ≈ 36dp with a touch of breathing room.
val TITLE_HEIGHT  = 36.dp

@Composable
fun MovieSection(
    title: String,
    resource: Resource<*>,
    onSeeAllClick: () -> Unit,
    onMovieClick: (MovieDto) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 24.dp)
    ) {
        // ── Section header ────────────────────────────────────────────────────
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Black,
                color = TextPrimary,
                letterSpacing = 1.5.sp
            )
            TextButton(onClick = onSeeAllClick) {
                Text(
                    "See All",
                    fontSize = 12.sp,
                    color = AccentRed,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        // ── Content ───────────────────────────────────────────────────────────
        when (resource) {

            is Resource.Loading -> {
                // Same fixed height as a loaded row so nothing below jumps
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(POSTER_HEIGHT + TITLE_HEIGHT + 24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = AccentRed, strokeWidth = 2.dp)
                }
            }

            is Resource.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(POSTER_HEIGHT + TITLE_HEIGHT + 24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = resource.message ?: "Something went wrong",
                        color = TextSecondary,
                        fontSize = 13.sp
                    )
                }
            }

            is Resource.Success<*> -> {
                @Suppress("UNCHECKED_CAST")
                val movies = (resource.data as? MovieListDto)?.movieList ?: emptyList()

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(movies) { movie ->
                        MovieCard(
                            movie = movie,
                            onClick = { onMovieClick(movie) }
                        )
                    }
                }
            }
        }
    }
}

// ── Single movie card ─────────────────────────────────────────────────────────
@Composable
private fun MovieCard(
    movie: MovieDto,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .width(CARD_WIDTH)
            .clickable(onClick = onClick)
    ) {
        // Poster
        Box(
            modifier = Modifier
                .width(CARD_WIDTH)
                .height(POSTER_HEIGHT)
                .clip(RoundedCornerShape(12.dp))
                .background(CardDark)
        ) {
            AsyncImage(
                model = "https://image.tmdb.org/t/p/w342${movie.poster_path}",
                contentDescription = movie.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }

        Spacer(Modifier.height(8.dp))

        // Rating
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 4.dp)
        ) {
            Icon(
                Icons.Default.Star,
                contentDescription = null,
                tint = StarGold,
                modifier = Modifier.size(11.dp)
            )
            Spacer(Modifier.width(3.dp))
            Text(
                String.format("%.1f", movie.vote_average),
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = StarGold
            )
        }

        // Fixed-height title — always 2 lines, never expands, never pushes neighbours
        Text(
            text = movie.title,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary,
            lineHeight = 17.sp,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.height(TITLE_HEIGHT)
        )
    }
}