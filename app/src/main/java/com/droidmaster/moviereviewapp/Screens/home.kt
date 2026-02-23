package com.droidmaster.moviereviewapp.Screens


import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*

// ─── Colors ───────────────────────────────────────────────────────────────────
private val BgDark        = Color(0xFF0A0A0F)
private val BgCard        = Color(0xFF141418)
private val BgCardLight   = Color(0xFF1C1C23)
private val AccentRed     = Color(0xFFE53935)
private val AccentRedDark = Color(0xFFC62828)
private val TextPrimary   = Color(0xFFFFFFFF)
private val TextSecondary = Color(0xFF9E9E9E)
private val BadgeColor    = Color(0xFFFFB300)
private val NavBg         = Color(0xFF101014)

// ─── Data Models ──────────────────────────────────────────────────────────────
data class Movie(
    val title: String,
    val genre: String,
    val year: String,
    val rating: Float,
    val badge: String? = null,
    val progress: Float? = null  // 0f–1f for "continue watching"
)

// ─── Sample Data ──────────────────────────────────────────────────────────────
private val trendingMovies = listOf(
    Movie("Crimson Horizon", "Action", "2024", 8.7f, badge = "TRENDING"),
    Movie("Midnight Detective", "Thriller", "2024", 9.1f, badge = "4K"),
    Movie("The Phantom Run", "Sci-Fi", "2024", 7.9f, badge = "IMAX"),
    Movie("Solar Rift", "Drama", "2023", 8.2f),
)

private val continueWatching = listOf(
    Movie("Deep Abyss", "Horror", "2024", 7.5f, progress = 0.48f),
    Movie("Neon Velocity", "Action", "2023", 8.1f, progress = 0.72f),
)

private val categories = listOf("Action", "Thriller", "Sci-Fi", "Drama", "Horror")

// ─── Main Screen ─────────────────────────────────────────────────────────────
@Composable
fun CineVaultHomeScreen(
    onPlayClick: () -> Unit = {},
    onWatchlistClick: () -> Unit = {},
    onSeeAllTrending: () -> Unit = {},
    onSeeAllCategories: () -> Unit = {}
) {
    var selectedNav by remember { mutableStateOf(0) }

    Scaffold(
        containerColor = BgDark,
        bottomBar = { BottomNavBar(selected = selectedNav, onSelect = { selectedNav = it }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = innerPadding.calculateBottomPadding())
                .verticalScroll(rememberScrollState())
                .background(BgDark)
        ) {
            // ── Top Bar ───────────────────────────────────────────────────
            TopBar()

            // ── Hero Banner ───────────────────────────────────────────────
            HeroBanner(onPlayClick = onPlayClick, onWatchlistClick = onWatchlistClick)

            Spacer(modifier = Modifier.height(24.dp))

            // ── Trending Now ──────────────────────────────────────────────
            SectionHeader(title = "TRENDING NOW", onSeeAll = onSeeAllTrending)
            Spacer(modifier = Modifier.height(12.dp))
            TrendingRow(movies = trendingMovies)

            Spacer(modifier = Modifier.height(24.dp))

            // ── Continue Watching ─────────────────────────────────────────
            SectionHeader(title = "CONTINUE WATCHING")
            Spacer(modifier = Modifier.height(12.dp))
            ContinueWatchingRow(movies = continueWatching)

            Spacer(modifier = Modifier.height(24.dp))

            // ── Categories ────────────────────────────────────────────────
            SectionHeader(title = "CATEGORIES", onSeeAll = onSeeAllCategories)
            Spacer(modifier = Modifier.height(12.dp))
            CategoriesRow(categories = categories)

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

// ─── Top Bar ──────────────────────────────────────────────────────────────────
@Composable
private fun TopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Welcome back",
                color = TextSecondary,
                fontSize = 11.sp,
                letterSpacing = 0.5.sp
            )
            Text(
                text = "CINEVAULT",
                color = TextPrimary,
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 2.sp
            )
        }
        IconButton(onClick = {}) {
            Icon(Icons.Default.Search, contentDescription = "Search", tint = TextPrimary)
        }
        Box {
            IconButton(onClick = {}) {
                Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = TextPrimary)
            }
            // Notification dot
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(AccentRed, CircleShape)
                    .align(Alignment.TopEnd)
                    .offset(x = (-8).dp, y = 8.dp)
            )
        }
    }
}

// ─── Hero Banner ─────────────────────────────────────────────────────────────
@Composable
private fun HeroBanner(onPlayClick: () -> Unit, onWatchlistClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(260.dp)
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFF1A0A0A), Color(0xFF0D1A2E), Color(0xFF1A1A0A))
                )
            )
    ) {
        // Simulated cinematic gradient overlay — replace Box with AsyncImage in real usage
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0x00000000), Color(0xDD000000)),
                        startY = 80f
                    )
                )
        )

        // Featured badge + rating
        Row(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .background(AccentRed)
                    .padding(horizontal = 8.dp, vertical = 3.dp)
            ) {
                Text("FEATURED", color = TextPrimary, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            }
            Icon(Icons.Default.Star, contentDescription = null, tint = BadgeColor, modifier = Modifier.size(14.dp))
            Text("9.1", color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
        }

        // Bottom content
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        ) {
            Text(
                text = "MIDNIGHT DETECTIVE",
                color = TextPrimary,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 0.5.sp
            )
            Text(
                text = "Thriller  •  Mystery  •  2h 33m",
                color = TextSecondary,
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = onPlayClick,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AccentRed),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Play Now", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                }
                OutlinedButton(
                    onClick = onWatchlistClick,
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, Color(0xFF444444)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = TextPrimary),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Watchlist", fontSize = 13.sp)
                }
            }
        }
    }
}

// ─── Section Header ───────────────────────────────────────────────────────────
@Composable
private fun SectionHeader(title: String, onSeeAll: (() -> Unit)? = null) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            color = TextPrimary,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp,
            modifier = Modifier.weight(1f)
        )
        if (onSeeAll != null) {
            Text(
                text = "See All",
                color = AccentRed,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable { onSeeAll() }
            )
        }
    }
}

// ─── Trending Row ─────────────────────────────────────────────────────────────
@Composable
private fun TrendingRow(movies: List<Movie>) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        items(movies) { movie ->
            TrendingCard(movie = movie)
        }
    }
}

@Composable
private fun TrendingCard(movie: Movie) {
    Column(modifier = Modifier.width(120.dp)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(
                    Brush.linearGradient(
                        listOf(Color(0xFF1A1A2E), Color(0xFF16213E), Color(0xFF0F3460))
                    )
                )
        ) {
            // Poster placeholder — replace with AsyncImage(model = movie.posterUrl, ...)
            movie.badge?.let { badge ->
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(6.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(AccentRed)
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(badge, color = TextPrimary, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(movie.title, color = TextPrimary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
            Icon(Icons.Default.Star, contentDescription = null, tint = BadgeColor, modifier = Modifier.size(10.dp))
            Text("${movie.rating}", color = TextSecondary, fontSize = 10.sp)
            Text("• ${movie.year}", color = TextSecondary, fontSize = 10.sp)
        }
    }
}

// ─── Continue Watching Row ────────────────────────────────────────────────────
@Composable
private fun ContinueWatchingRow(movies: List<Movie>) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        items(movies) { movie ->
            ContinueWatchingCard(movie = movie)
        }
    }
}

@Composable
private fun ContinueWatchingCard(movie: Movie) {
    Column(modifier = Modifier.width(160.dp)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(95.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(
                    Brush.linearGradient(listOf(Color(0xFF1A2A1A), Color(0xFF0D1A0D)))
                ),
            contentAlignment = Alignment.Center
        ) {
            // Play button
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(AccentRed.copy(alpha = 0.9f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.PlayArrow, contentDescription = "Play", tint = TextPrimary, modifier = Modifier.size(20.dp))
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(movie.title, color = TextPrimary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(4.dp))
        // Progress bar
        movie.progress?.let { progress ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(Color(0xFF2C2C2C))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progress)
                        .fillMaxHeight()
                        .background(AccentRed)
                )
            }
            Spacer(modifier = Modifier.height(3.dp))
            Text("${(progress * 100).toInt()}% watched", color = TextSecondary, fontSize = 10.sp)
        }
    }
}

// ─── Categories Row ───────────────────────────────────────────────────────────
@Composable
private fun CategoriesRow(categories: List<String>) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        items(categories) { category ->
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(BgCardLight)
                    .clickable {}
                    .padding(horizontal = 18.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(category, color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Medium)
            }
        }
    }
}

// ─── Bottom Navigation ────────────────────────────────────────────────────────
@Composable
private fun BottomNavBar(selected: Int, onSelect: (Int) -> Unit) {
    val items = listOf(
        Icons.Default.Home        to "Home",
        Icons.Default.GridView    to "Explore",
        Icons.Default.FavoriteBorder to "Watchlist",
        Icons.Default.Person      to "Profile"
    )

    NavigationBar(
        containerColor = NavBg,
        tonalElevation = 0.dp
    ) {
        items.forEachIndexed { index, (icon, label) ->
            NavigationBarItem(
                selected = selected == index,
                onClick  = { onSelect(index) },
                icon = {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        modifier = Modifier.size(22.dp)
                    )
                },
                label = {
                    Text(label, fontSize = 10.sp, letterSpacing = 0.3.sp)
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor   = AccentRed,
                    selectedTextColor   = AccentRed,
                    unselectedIconColor = TextSecondary,
                    unselectedTextColor = TextSecondary,
                    indicatorColor      = Color.Transparent
                )
            )
        }
    }
}

// ─── Preview ──────────────────────────────────────────────────────────────────
@Preview(showBackground = true, backgroundColor = 0xFF0A0A0F, showSystemUi = true)
@Composable
fun CineVaultHomePreview() {
    MaterialTheme {
        CineVaultHomeScreen()
    }
}