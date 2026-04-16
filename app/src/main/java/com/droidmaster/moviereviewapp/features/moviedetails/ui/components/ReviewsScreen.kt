package com.droidmaster.moviereviewapp.features.moviedetails.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.droidmaster.moviereviewapp.core.network.utils.Resource
import com.droidmaster.moviereviewapp.features.moviedetails.MovieDetailsViewModel
import com.droidmaster.moviereviewapp.features.moviedetails.ReviewsUiState
import com.droidmaster.moviereviewapp.features.moviedetails.ReviewsViewModel
import com.droidmaster.moviereviewapp.navigation.Routes
import com.droidmaster.moviereviewapp.ui.theme.AccentRed
import com.droidmaster.moviereviewapp.ui.theme.BackgroundDark
import com.droidmaster.moviereviewapp.ui.theme.CardDark
import com.droidmaster.moviereviewapp.ui.theme.StarGold
import com.droidmaster.moviereviewapp.ui.theme.TextPrimary
import com.droidmaster.moviereviewapp.ui.theme.TextSecondary
import java.util.Locale

private val BarEmpty = Color(0xFF2A2A32)
private val AvatarGradient = Brush.radialGradient(listOf(Color(0xFF2C3E50), Color(0xFF1A252F)))

@Composable
fun ReviewsScreen(
    movieId: Int,
    detailsViewModel: MovieDetailsViewModel,
    reviewsViewModel: ReviewsViewModel,
    navController: NavController
) {
    val detailsState by detailsViewModel.uiState.collectAsState()
    val reviewsState by reviewsViewModel.uiState.collectAsState()
    
    val movie = (detailsState.movie as? Resource.Success)?.data

    LaunchedEffect(movieId) {
        reviewsViewModel.loadReviews(movieId)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .statusBarsPadding()
    ) {
        // ── Top Bar ───────────────────────────────────────────────────────
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextPrimary)
            }
            Column(modifier = Modifier.padding(start = 4.dp)) {
                Text(
                    text = "REVIEWS",
                    color = TextPrimary,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 2.sp
                )
                Text(
                    text = movie?.title ?: "",
                    color = TextSecondary,
                    fontSize = 12.sp
                )
            }
        }

        when (val state = reviewsState) {
            is ReviewsUiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = AccentRed)
                }
            }
            is ReviewsUiState.Error -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = state.message, color = Color.Red)
                }
            }
            is ReviewsUiState.Success -> {
                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        RatingSummaryCard(
                            average = (movie?.vote_average ?: 0.0).toFloat(),
                            totalReviews = (movie?.vote_count ?: 0)
                        )
                    }

//                    item {
//                        Button(
//                            onClick = { navController.navigate(Routes.WriteReviewScreen(movieId)) },
//                            modifier = Modifier
//                                .fillMaxWidth()
//                                .height(52.dp),
//                            shape = RoundedCornerShape(14.dp),
//                            colors = ButtonDefaults.buttonColors(containerColor = CardDark),
//                            elevation = ButtonDefaults.buttonElevation(0.dp)
//                        ) {
//                            Icon(
//                                imageVector = Icons.Default.Edit,
//                                contentDescription = null,
//                                tint = AccentRed,
//                                modifier = Modifier.size(18.dp)
//                            )
//                            Spacer(modifier = Modifier.width(10.dp))
//                            Text(
//                                text = "Write a Review",
//                                color = TextPrimary,
//                                fontSize = 14.sp,
//                                fontWeight = FontWeight.SemiBold
//                            )
//                        }
//                    }

                    itemsIndexed(state.reviews) { index, review ->
                        // Pagination trigger
                        if (index >= state.reviews.size - 3 && !state.isLoadingMore && !state.isEndReached) {
                            LaunchedEffect(state.reviews.size) {
                                reviewsViewModel.loadReviews(movieId)
                            }
                        }

                        ReviewCard(
                            username = review.author ?: "Anonymous",
                            date = review.created_at?.take(10) ?: "Unknown Date",
                            rating = review.author_details?.rating?.toInt() ?: 0,
                            text = review.content ?: ""
                        )
                    }

                    if (state.isLoadingMore) {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(color = AccentRed, modifier = Modifier.size(32.dp))
                            }
                        }
                    }

                    item { Spacer(modifier = Modifier.height(16.dp)) }
                }
            }
        }
    }
}

@Composable
private fun RatingSummaryCard(
    average: Float,
    totalReviews: Int
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(CardDark)
            .padding(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(90.dp)
        ) {
            Text(
                text = String.format(Locale.getDefault(), "%.1f", average),
                color = TextPrimary,
                fontSize = 42.sp,
                fontWeight = FontWeight.ExtraBold,
                lineHeight = 44.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                repeat(5) { i ->
                    Icon(
                        imageVector = if (i < (average / 2).toInt()) Icons.Filled.Star else Icons.Outlined.Star,
                        contentDescription = null,
                        tint = if (i < (average / 2).toInt()) StarGold else BarEmpty,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "$totalReviews reviews",
                color = TextSecondary,
                fontSize = 11.sp
            )
        }

        Spacer(modifier = Modifier.width(20.dp))

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Mock distribution for visual consistency
            listOf(0.8f, 0.1f, 0.05f, 0.02f, 0.03f).forEachIndexed { index, fraction ->
                RatingBar(starLabel = (5 - index).toString(), fraction = fraction, highlight = index == 0)
            }
        }
    }
}

@Composable
private fun RatingBar(starLabel: String, fraction: Float, highlight: Boolean) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = starLabel,
            color = TextSecondary,
            fontSize = 11.sp,
            modifier = Modifier.width(10.dp)
        )
        Box(
            modifier = Modifier
                .weight(1f)
                .height(5.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(BarEmpty)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(fraction)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(3.dp))
                    .background(if (highlight) AccentRed else BarEmpty.copy(alpha = 0.3f))
            )
        }
    }
}

@Composable
private fun ReviewCard(username: String, date: String, rating: Int, text: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(CardDark)
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(AvatarGradient),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    tint = TextSecondary,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(username, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Text(date, color = TextSecondary, fontSize = 11.sp)
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(Icons.Filled.Star, contentDescription = null, tint = StarGold, modifier = Modifier.size(14.dp))
                Text(
                    text = rating.toString(),
                    color = TextPrimary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = text,
            color = TextSecondary,
            fontSize = 13.sp,
            lineHeight = 20.sp
        )
    }
}
