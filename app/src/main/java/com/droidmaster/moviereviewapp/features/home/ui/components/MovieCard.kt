package com.droidmaster.moviereviewapp.features.home.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.droidmaster.moviereviewapp.data.dto.MovieDto
import com.droidmaster.moviereviewapp.ui.theme.AccentRed
import com.droidmaster.moviereviewapp.ui.theme.TextPrimary
import com.droidmaster.moviereviewapp.ui.theme.TextSecondary


@Composable
fun MovieCard(movie: MovieDto, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .width(130.dp)
            .clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(185.dp)
                .clip(RoundedCornerShape(14.dp))
        ) {
            AsyncImage(
                model = "https://image.tmdb.org/t/p/w342${movie.poster_path}",   // ← snake_case
                contentDescription = movie.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color(0xCC000000)),
                            startY = 80f
                        )
                    )
            )
            // Rating badge
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = AccentRed,
                modifier = Modifier.align(Alignment.TopStart).padding(8.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = Color.White, modifier = Modifier.size(9.dp))
                    Spacer(Modifier.width(3.dp))
                    Text(
                        text = String.format("%.1f", movie.vote_average),   // ← snake_case
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
            // Year
            Text(
                text = movie.release_date.take(4),                          // ← snake_case
                fontSize = 10.sp,
                color = TextSecondary,
                modifier = Modifier.align(Alignment.BottomStart).padding(8.dp)
            )
        }
        Spacer(Modifier.height(7.dp))
        Text(
            text = if (movie.original_language.equals(
                    "ar",
                    ignoreCase = true
                )
            ) movie.original_title else movie.title,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            lineHeight = 16.sp
        )
    }
}