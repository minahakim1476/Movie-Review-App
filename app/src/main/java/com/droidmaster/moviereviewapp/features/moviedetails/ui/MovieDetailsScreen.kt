package com.droidmaster.moviereviewapp.features.moviedetails.ui

import android.content.Intent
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.droidmaster.moviereviewapp.core.network.utils.Resource
import com.droidmaster.moviereviewapp.features.auth.AuthState
import com.droidmaster.moviereviewapp.features.auth.AuthViewModel
import com.droidmaster.moviereviewapp.features.moviedetails.MovieDetailsViewModel
import com.droidmaster.moviereviewapp.features.moviedetails.ui.components.RecommendationCard
import com.droidmaster.moviereviewapp.features.moviedetails.ui.components.ReviewCard
import com.droidmaster.moviereviewapp.features.moviedetails.ui.components.SectionLabel
import com.droidmaster.moviereviewapp.features.watchlist.WatchlistViewModel
import com.droidmaster.moviereviewapp.navigation.Routes
import com.droidmaster.moviereviewapp.ui.theme.AccentRed
import com.droidmaster.moviereviewapp.ui.theme.BackgroundDark
import com.droidmaster.moviereviewapp.ui.theme.CardDark
import com.droidmaster.moviereviewapp.ui.theme.StarGold
import com.droidmaster.moviereviewapp.ui.theme.TextPrimary
import com.droidmaster.moviereviewapp.ui.theme.TextSecondary

// Maps TMDB genre IDs to human-readable names — same list used in SearchScreen
private val genreNames = mapOf(
    28 to "Action",
    12 to "Adventure",
    16 to "Animation",
    35 to "Comedy",
    80 to "Crime",
    99 to "Documentary",
    18 to "Drama",
    10751 to "Family",
    14 to "Fantasy",
    36 to "History",
    27 to "Horror",
    10402 to "Music",
    9648 to "Mystery",
    10749 to "Romance",
    878 to "Sci-Fi",
    10770 to "TV Movie",
    53 to "Thriller",
    10752 to "War",
    37 to "Western"
)

@Composable
fun MovieDetailsScreen(
    movieId: Int,
    viewModel: MovieDetailsViewModel,
    watchlistViewModel: WatchlistViewModel,
    authViewModel: AuthViewModel,
    navController: NavController
) {
    val uiState = viewModel.uiState.collectAsState().value
    val authState by authViewModel.authState.collectAsState()
    val isLoggedIn = authState is AuthState.Success
    val watchlistIds by watchlistViewModel.watchlistIds.collectAsState()
    val isWishlisted = watchlistIds.contains(movieId)
    val context = LocalContext.current
    var backButtonEnabled by remember { mutableStateOf(true) }

    LaunchedEffect(movieId) { viewModel.loadMovie(movieId) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
    ) {

        // ── Hero + Poster ─────────────────────────────────────────
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(420.dp)
            ) {
                val backdropPath = (uiState.images as? Resource.Success)?.data?.firstOrNull()?.file_path
                AsyncImage(
                    model = "https://image.tmdb.org/t/p/w780$backdropPath",
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0x44000000),
                                    Color(0xBB0A0A0F),
                                    BackgroundDark
                                )
                            )
                        )
                )

                // Top bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 48.dp)
                        .align(Alignment.TopStart),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                            backButtonEnabled = false
                        },
                        modifier = Modifier
                            .size(38.dp)
                            .background(Color(0x44000000), CircleShape),
                        enabled = backButtonEnabled
                    ) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null, tint = TextPrimary)
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        IconButton(
                            onClick = {
                                val movie = (uiState.movie as? Resource.Success)?.data
                                movie?.let {
                                    val sendIntent = Intent().apply {
                                        action = Intent.ACTION_SEND
                                        putExtra(
                                            Intent.EXTRA_TEXT,
                                            "Check out this movie: ${it.title}\nhttps://www.themoviedb.org/movie/${it.id}"
                                        )
                                        type = "text/plain"
                                    }
                                    context.startActivity(Intent.createChooser(sendIntent, null))
                                }
                            },
                            modifier = Modifier
                                .size(38.dp)
                                .background(Color(0x44000000), CircleShape)
                        ) {
                            Icon(Icons.Default.Share, contentDescription = null, tint = TextPrimary)
                        }
                    }
                }

                // Poster + title at bottom of hero
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(horizontal = 20.dp, vertical = 20.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    val posterPath = (uiState.movie as? Resource.Success)?.data?.poster_path
                    AsyncImage(
                        model = "https://image.tmdb.org/t/p/w342$posterPath",
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .width(95.dp)
                            .height(140.dp)
                            .clip(RoundedCornerShape(12.dp))
                    )
                    Spacer(Modifier.width(16.dp))
                    val movie = (uiState.movie as? Resource.Success)?.data
                    val displayTitle = if (movie?.original_language.equals("ar")) movie?.original_title else movie?.title
                    Column(modifier = Modifier.padding(bottom = 4.dp)) {
                        Text(
                            text = displayTitle?.uppercase() ?: "",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Black,
                            color = TextPrimary,
                            lineHeight = 26.sp,
                            letterSpacing = 0.5.sp
                        )
                        Spacer(Modifier.height(8.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.Star,
                                    contentDescription = null,
                                    tint = StarGold,
                                    modifier = Modifier.size(13.dp)
                                )
                                Spacer(Modifier.width(3.dp))
                                Text(
                                    text = String.format("%.1f", movie?.vote_average ?: 0.0),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = StarGold
                                )
                            }
                            Text(
                                text = movie?.release_date?.take(4) ?: "",
                                fontSize = 12.sp,
                                color = TextSecondary
                            )
                            Surface(shape = RoundedCornerShape(4.dp), color = AccentRed) {
                                Text(
                                    text = movie?.original_language?.uppercase() ?: "",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // ── Rate Now + Watchlist ──────────────────────────────────
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = {
                        val movie = (uiState.movie as? Resource.Success)?.data
                        val intent = Intent(Intent.ACTION_VIEW, "https://www.youtube.com/results?search_query=${movie?.title} Trailer".toUri())
                        context.startActivity(intent)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AccentRed),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Watch Trailer", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
                IconButton(
                    onClick = {
                        val movie = (uiState.movie as? Resource.Success)?.data
                        movie?.let {
                            watchlistViewModel.toggleWatchlist(it, isLoggedIn) {
                                navController.navigate(Routes.LoginScreen)
                            }
                        }
                    },
                    modifier = Modifier
                        .size(48.dp)
                        .background(CardDark, RoundedCornerShape(14.dp))
                ) {
                    Icon(
                        imageVector = if (isWishlisted) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = null,
                        tint = if (isWishlisted) AccentRed else TextPrimary
                    )
                }
            }
        }

        // ── Genre chips — clicking navigates to genre movies screen ─
        item {
            val movie = (uiState.movie as? Resource.Success)?.data
            if (!movie?.genres.isNullOrEmpty()) {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    modifier = Modifier.padding(vertical = 8.dp)
                ) {
                    items(movie!!.genres) { genre ->
                        val displayName = genreNames[genre.id] ?: genre.name
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = CardDark,
                            modifier = Modifier.clickable {
                                navController.navigate(
                                    Routes.GenreMoviesScreen(
                                        genreId = genre.id,
                                        genreName = displayName
                                    )
                                )
                            }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = displayName,
                                    fontSize = 12.sp,
                                    color = TextPrimary,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
        }

        // ── Synopsis ──────────────────────────────────────────────
        item {
            val movie = (uiState.movie as? Resource.Success)?.data
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
                SectionLabel("SYNOPSIS")
                Spacer(Modifier.height(8.dp))
                Text(
                    text = movie?.overview ?: "",
                    fontSize = 14.sp,
                    color = TextSecondary,
                    lineHeight = 22.sp
                )
            }
        }

        // ── Images ────────────────────────────────────────────────
        item {
            val imgs = (uiState.images as? Resource.Success)?.data
            if (!imgs.isNullOrEmpty()) {
                Column(modifier = Modifier.padding(vertical = 8.dp)) {
                    SectionLabel("IMAGES", modifier = Modifier.padding(horizontal = 20.dp))
                    Spacer(Modifier.height(10.dp))
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        contentPadding = PaddingValues(horizontal = 20.dp)
                    ) {
                        items(imgs.take(8)) { backdrop ->
                            AsyncImage(
                                model = "https://image.tmdb.org/t/p/w500${backdrop.file_path}",
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .width(220.dp)
                                    .height(124.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable(
                                        onClick = { navController.navigate(Routes.DisplayImages(imgs.map { it.file_path } , imgs.indexOf(backdrop)))}
                                    )
                            )
                        }
                    }
                }
            }
        }

        // ── Recommendations ───────────────────────────────────────
        val recs = (uiState.recommendations as? Resource.Success)?.data?.results?.filter {
            !it.adult &&
                    it.original_language != "ja" &&
                    it.original_language != "ko" &&
                    it.original_language != "es" &&
                    it.original_language != "cn"
        }
        if (!recs.isNullOrEmpty()) {
            item {
                Column(modifier = Modifier.padding(vertical = 8.dp)) {
                    SectionLabel("MORE LIKE THIS", modifier = Modifier.padding(horizontal = 20.dp))
                    Spacer(Modifier.height(10.dp))
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(horizontal = 20.dp)
                    ) {
                        items(recs) { rec ->
                            RecommendationCard(rec) {
                                navController.navigate(Routes.MovieDetailsScreen(id = it))
                            }
                        }
                    }
                }
            }
        }

        // ── Reviews ───────────────────────────────────────────────
        val reviews = (uiState.reviews as? Resource.Success)?.data?.results
        if (!reviews.isNullOrEmpty()) {
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    SectionLabel("REVIEWS")
                    Text(
                        text = "See All",
                        fontSize = 12.sp,
                        color = AccentRed,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.clickable {
                            navController.navigate(Routes.ReviewsScreen(movieId))
                        }
                    )
                }
            }
            items(reviews.take(3)) { review ->
                ReviewCard(review)
            }
        }

        item { Spacer(Modifier.height(80.dp)) }
    }
}