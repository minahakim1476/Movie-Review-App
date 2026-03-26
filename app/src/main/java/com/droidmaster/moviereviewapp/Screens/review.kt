package com.droidmaster.moviereviewapp.Screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*

// ─── Colors ───────────────────────────────────────────────────────────────────
private val BgDark        = Color(0xFF0A0A0F)
private val BgCard        = Color(0xFF141418)
private val BgCardLight   = Color(0xFF1C1C23)
private val AccentRed     = Color(0xFFE53935)
private val TextPrimary   = Color(0xFFFFFFFF)
private val TextSecondary = Color(0xFF9E9E9E)
private val StarColor     = Color(0xFFFFB300)
private val BarEmpty      = Color(0xFF2A2A32)

// Hoisted gradient to avoid recreation on every recomposition
private val AvatarGradient = Brush.radialGradient(listOf(Color(0xFF2C3E50), Color(0xFF1A252F)))

// ─── Data ─────────────────────────────────────────────────────────────────────
data class ReviewItem(
    val username: String,
    val date: String,
    val rating: Int,
    val text: String
)

private val sampleReviews = listOf(
    ReviewItem("NoirFanatic",   "2025-01-05", 10, "A masterpiece of modern noir. Every frame is a painting."),
    ReviewItem("MovieBuff2024", "2025-01-02",  9, "The atmosphere is unreal. You can feel the rain through the screen."),
)

private val ratingDistribution = listOf(1f, 0f, 0f, 0f, 1f)

// ─── Screen ───────────────────────────────────────────────────────────────────
@Composable
fun ReviewsScreen(
    movieTitle: String = "Midnight Detective",
    averageRating: Float = 9.5f,
    totalReviews: Int = 2,
    reviews: List<ReviewItem> = sampleReviews,
    onBack: () -> Unit = {},
    onWriteReview: () -> Unit = {}
) {
    // Stable lambda references to prevent recomposition of Button/IconButton
    val stableOnBack = remember { onBack }
    val stableOnWriteReview = remember { onWriteReview }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgDark)
            .statusBarsPadding()
    ) {
        // ── Top Bar ───────────────────────────────────────────────────────
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = stableOnBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = TextPrimary)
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
                    text = movieTitle,
                    color = TextSecondary,
                    fontSize = 12.sp
                )
            }
        }

        // ── Scrollable Content ────────────────────────────────────────────
        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "rating_summary") {
                RatingSummaryCard(
                    average = averageRating,
                    totalReviews = totalReviews,
                    distribution = ratingDistribution
                )
            }

            item(key = "write_review") {
                Button(
                    onClick = stableOnWriteReview,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BgCard),
                    elevation = ButtonDefaults.buttonElevation(0.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = null,
                        tint = AccentRed,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Write a Review",
                        color = TextPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            // key = stable identity prevents full rebind on list changes
            items(reviews, key = { it.username + it.date }) { review ->
                ReviewCard(review = review)
            }

            item(key = "bottom_spacer") { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

// ─── Rating Summary Card ──────────────────────────────────────────────────────
@Composable
private fun RatingSummaryCard(
    average: Float,
    totalReviews: Int,
    distribution: List<Float>
) {
    // Computed once, not on every recomposition
    val max by remember(distribution) {
        derivedStateOf { distribution.maxOrNull()?.coerceAtLeast(1f) ?: 1f }
    }

    // Avoid toString() allocation on every recomposition
    val averageText = remember(average) { average.toString() }
    val reviewsText = remember(totalReviews) { "$totalReviews reviews" }
    val ratingInt   = remember(average) { average.toInt() }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(BgCard)
            .padding(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(90.dp)
        ) {
            Text(
                text = averageText,
                color = TextPrimary,
                fontSize = 42.sp,
                fontWeight = FontWeight.ExtraBold,
                lineHeight = 44.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            StarRow(rating = ratingInt)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = reviewsText,
                color = TextSecondary,
                fontSize = 11.sp
            )
        }

        Spacer(modifier = Modifier.width(20.dp))

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            distribution.forEachIndexed { index, count ->
                // Avoid repeated String allocation for stable labels
                val starLabel = remember(index) { (5 - index).toString() }
                val fraction  = remember(count, max) { count / max }
                RatingBar(starLabel = starLabel, fraction = fraction, highlight = index == 0)
            }
        }
    }
}

@Composable
private fun StarRow(rating: Int) {
    Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
        repeat(5) { i ->
            Icon(
                imageVector = if (i < rating) Icons.Filled.Star else Icons.Outlined.Star,
                contentDescription = null,
                tint = if (i < rating) StarColor else BarEmpty,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}

@Composable
private fun RatingBar(starLabel: String, fraction: Float, highlight: Boolean) {
    // Stable color derived once, not recalculated each frame
    val barColor = remember(highlight) {
        if (highlight) AccentRed else BarEmpty.copy(alpha = 0.3f)
    }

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
                    .background(barColor)
            )
        }
    }
}

// ─── Review Card ──────────────────────────────────────────────────────────────
@Composable
private fun ReviewCard(review: ReviewItem) {
    // Stable string derived once per card instance
    val ratingText = remember(review.rating) { "${review.rating}" }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(BgCard)
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(AvatarGradient), // uses hoisted constant, no allocation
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
                Text(review.username, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Text(review.date, color = TextSecondary, fontSize = 11.sp)
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(Icons.Filled.Star, contentDescription = null, tint = StarColor, modifier = Modifier.size(14.dp))
                Text(
                    text = ratingText,
                    color = TextPrimary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = review.text,
            color = TextSecondary,
            fontSize = 13.sp,
            lineHeight = 20.sp
        )
    }
}

// ─── Preview ──────────────────────────────────────────────────────────────────
@Preview(showBackground = true, backgroundColor = 0xFF0A0A0F, showSystemUi = true)
@Composable
fun ReviewsScreenPreview() {
    MaterialTheme {
        ReviewsScreen()
    }
}