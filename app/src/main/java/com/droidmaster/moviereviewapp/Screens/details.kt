package com.droidmaster.moviereviewapp.Screens


import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*

// ─── Colors ───────────────────────────────────────────────────────────────────
private val BgDark         = Color(0xFF0A0A0F)
private val BgCard         = Color(0xFF141418)
private val BgCardLight    = Color(0xFF1C1C23)
private val AccentRed      = Color(0xFFE53935)
private val TextPrimary    = Color(0xFFFFFFFF)
private val TextSecondary  = Color(0xFF9E9E9E)
private val StarColor      = Color(0xFFFFB300)
private val IMaxColor      = Color(0xFF0066FF)
private val ChipBg         = Color(0xFF1E1E26)

// ─── Data Models ──────────────────────────────────────────────────────────────
data class CastMember(val name: String, val role: String)
data class Review(val username: String, val date: String, val rating: Int, val text: String)

// ─── Sample Data ──────────────────────────────────────────────────────────────
private val cast = listOf(
    CastMember("Sofia Chen",    "Lead"),
    CastMember("Daniel Frost",  "Supporting"),
    CastMember("James Carter",  "Lead"),
)

private val reviews = listOf(
    Review("NoirFanatic",   "2025-01-03", 10, "A masterpiece of modern noir. Every frame is a painting."),
    Review("MovieBuff2024", "2025-01-02",  9, "The atmosphere is unreal. You can feel the rain through the screen."),
)

// ─── Main Screen ─────────────────────────────────────────────────────────────
@Composable
fun MovieDetailScreen(
    onBack: () -> Unit = {},
    onPlay: () -> Unit = {},
    onFavourite: () -> Unit = {},
    onShare: () -> Unit = {},
    onSeeAllReviews: () -> Unit = {}
) {
    var isFavourited by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize().background(BgDark)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // ── Hero Image ────────────────────────────────────────────────
            Box(modifier = Modifier.fillMaxWidth().height(300.dp)) {
                // Poster placeholder — replace with AsyncImage
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.linearGradient(
                                listOf(Color(0xFF0D1B2A), Color(0xFF1A0A0A), Color(0xFF0A0A0F))
                            )
                        )
                )
                // Bottom fade
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, BgDark),
                                startY = 120f
                            )
                        )
                )
                // Top bar icons
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = TextPrimary)
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    IconButton(onClick = {
                        isFavourited = !isFavourited
                        onFavourite()
                    }) {
                        Icon(
                            if (isFavourited) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = "Favourite",
                            tint = if (isFavourited) AccentRed else TextPrimary
                        )
                    }
                    IconButton(onClick = onShare) {
                        Icon(Icons.Default.Share, contentDescription = "Share", tint = TextPrimary)
                    }
                }
            }

            // ── Content ───────────────────────────────────────────────────
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {

                // Title
                Text(
                    text = "MIDNIGHT DETECTIVE",
                    color = TextPrimary,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.5.sp,
                    lineHeight = 30.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Meta row: rating, year, runtime, IMAX
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = StarColor, modifier = Modifier.size(14.dp))
                    Text("9.1", color = StarColor, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    MetaDot()
                    Text("2024", color = TextSecondary, fontSize = 12.sp)
                    MetaDot()
                    Icon(Icons.Default.AccessTime, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(12.dp))
                    Text("2h 35m", color = TextSecondary, fontSize = 12.sp)
                    MetaDot()
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .background(IMaxColor)
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text("IMAX", color = TextPrimary, fontSize = 9.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Action buttons
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(
                        onClick = onPlay,
                        modifier = Modifier.weight(1f).height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AccentRed)
                    ) {
                        Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Play Movie", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                    OutlinedButton(
                        onClick = {
                            isFavourited = !isFavourited
                            onFavourite()
                        },
                        modifier = Modifier.size(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, Color(0xFF333340)),
                        colors = ButtonDefaults.outlinedButtonColors(containerColor = BgCard),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Icon(
                            if (isFavourited) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = "Favourite",
                            tint = if (isFavourited) AccentRed else TextPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Genre chips
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    GenreChip("Thriller")
                    GenreChip("Mystery")
                }

                Spacer(modifier = Modifier.height(22.dp))

                // Synopsis
                SectionTitle("SYNOPSIS")
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "A hardboiled detective navigates the rain-soaked streets of a corrupt city, chasing a serial killer whose crimes are connected to his own forgotten past.",
                    color = TextSecondary,
                    fontSize = 13.sp,
                    lineHeight = 20.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row {
                    Text("Directed by ", color = TextSecondary, fontSize = 12.sp)
                    Text("Sarah Mitchell", color = TextPrimary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                }

                Spacer(modifier = Modifier.height(22.dp))

                // Cast
                SectionTitle("CAST")
                Spacer(modifier = Modifier.height(12.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(20.dp),
                    contentPadding = PaddingValues(end = 4.dp)
                ) {
                    items(cast) { member ->
                        CastCard(member = member)
                    }
                }

                Spacer(modifier = Modifier.height(22.dp))

                // Reviews header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "REVIEWS",
                        color = TextPrimary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "See All",
                        color = AccentRed,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.clickable { onSeeAllReviews() }
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Review cards
                reviews.forEach { review ->
                    ReviewCard(review = review)
                    Spacer(modifier = Modifier.height(12.dp))
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

// ─── Small Components ─────────────────────────────────────────────────────────

@Composable
private fun MetaDot() {
    Box(
        modifier = Modifier
            .size(3.dp)
            .clip(CircleShape)
            .background(TextSecondary)
    )
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        color = TextPrimary,
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 1.sp
    )
}

@Composable
private fun GenreChip(label: String) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(ChipBg)
            .padding(horizontal = 14.dp, vertical = 7.dp)
    ) {
        Text(label, color = TextPrimary, fontSize = 12.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun CastCard(member: CastMember) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(72.dp)
    ) {
        // Avatar placeholder — replace with AsyncImage
        Box(
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        listOf(Color(0xFF2C3E50), Color(0xFF1A252F))
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Person, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(30.dp))
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = member.name,
            color = TextPrimary,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = member.role,
            color = TextSecondary,
            fontSize = 10.sp,
            maxLines = 1
        )
    }
}

@Composable
private fun ReviewCard(review: Review) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(BgCard)
            .padding(14.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(BgCardLight),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(review.username, color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                Text(review.date, color = TextSecondary, fontSize = 10.sp)
            }
            // Star + rating
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                Icon(Icons.Default.Star, contentDescription = null, tint = StarColor, modifier = Modifier.size(13.dp))
                Text("${review.rating}", color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = review.text,
            color = TextSecondary,
            fontSize = 12.sp,
            lineHeight = 18.sp
        )
    }
}

// ─── Preview ──────────────────────────────────────────────────────────────────
@Preview(showBackground = true, backgroundColor = 0xFF0A0A0F, showSystemUi = true)
@Composable
fun MovieDetailPreview() {
    MaterialTheme {
        MovieDetailScreen()
    }
}