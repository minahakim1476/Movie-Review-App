package com.droidmaster.moviereviewapp.features.moviedetails.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import coil3.compose.AsyncImagePainter
import coil3.compose.rememberAsyncImagePainter
import com.droidmaster.moviereviewapp.data.dto.ReviewDto
import com.droidmaster.moviereviewapp.ui.theme.AccentRed
import com.droidmaster.moviereviewapp.ui.theme.CardDark
import com.droidmaster.moviereviewapp.ui.theme.StarGold
import com.droidmaster.moviereviewapp.ui.theme.SurfaceCard
import com.droidmaster.moviereviewapp.ui.theme.TextPrimary
import com.droidmaster.moviereviewapp.ui.theme.TextSecondary

@Composable
fun ReviewCard(review: ReviewDto) {
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 6.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(SurfaceCard)
            .padding(16.dp)
    ) {

        // ── Author row ────────────────────────────────────────────
        Row(verticalAlignment = Alignment.CenterVertically) {

            // Avatar with fallback icon
            val avatarUrl = formatAvatarUrl(review.author_details?.avatar_path)
            if (avatarUrl != null) {
                AsyncImage(
                    model = avatarUrl,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(CardDark)
                )
            } else {
                // Fallback when no avatar
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(CardDark),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = TextSecondary,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Spacer(Modifier.width(12.dp))

            // Name + date
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = review.author ?: "Anonymous",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = review.created_at?.take(10) ?: "",
                    fontSize = 11.sp,
                    color = TextSecondary
                )
            }

            // Rating badge — only shown if reviewer left a rating
            review.author_details?.rating?.let { rating ->
                Spacer(Modifier.width(8.dp))
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = CardDark
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Star,
                            contentDescription = null,
                            tint = StarGold,
                            modifier = Modifier.size(12.dp)
                        )
                        Spacer(Modifier.width(3.dp))
                        Text(
                            text = rating.toInt().toString(),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = StarGold
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))
        HorizontalDivider(color = Color(0xFF1E1E2E), thickness = 0.5.dp)
        Spacer(Modifier.height(12.dp))

        // ── Review content ────────────────────────────────────────
        Text(
            text = review.content ?: "",
            fontSize = 13.sp,
            color = TextSecondary,
            lineHeight = 21.sp,
            maxLines = if (expanded) Int.MAX_VALUE else 4,
            overflow = TextOverflow.Ellipsis
        )

        // Only show Read more if content is long enough
        val contentLength = review.content?.length ?: 0
        if (contentLength > 200) {
            Spacer(Modifier.height(8.dp))
            Text(
                text = if (expanded) "Show less ↑" else "Read more ↓",
                fontSize = 12.sp,
                color = AccentRed,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable { expanded = !expanded }
            )
        }
    }
}

fun formatAvatarUrl(path: String?): String? {
    if (path == null) return null
    return if (path.startsWith("/https://") || path.startsWith("/http://")) {
        path.removePrefix("/")
    } else {
        "https://image.tmdb.org/t/p/w185$path"
    }
}