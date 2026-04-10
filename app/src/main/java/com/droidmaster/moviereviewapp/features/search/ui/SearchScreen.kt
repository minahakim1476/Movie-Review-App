package com.droidmaster.moviereviewapp.features.search.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.droidmaster.moviereviewapp.data.dto.MovieDto
import com.droidmaster.moviereviewapp.features.search.SearchViewModel
import com.droidmaster.moviereviewapp.navigation.Routes
import com.droidmaster.moviereviewapp.ui.components.BottomNavBar
import com.droidmaster.moviereviewapp.ui.theme.*

// ─── Genre Data Model ─────────────────────────────────────────────────────────
data class GenreItem(
    val id: Int,
    val name: String,
    val label: String,          // Short tag shown above the name
    val imageUrl: String,       // Backdrop image from Unsplash
    val accentColor: Color      // Unique accent color per genre
)

// ─── Real TMDB genres mapped to beautiful visuals ────────────────────────────
private val genreList = listOf(
    GenreItem(
        id = 28, name = "Action", label = "ADRENALINE",
        imageUrl = "https://images.unsplash.com/photo-1509347528160-9a9e33742cdb?q=80&w=600&auto=format&fit=crop",
        accentColor = Color(0xFFE53935)
    ),
    GenreItem(
        id = 12, name = "Adventure", label = "EXPLORE",
        imageUrl = "https://images.unsplash.com/photo-1501854140801-50d01698950b?q=80&w=600&auto=format&fit=crop",
        accentColor = Color(0xFF43A047)
    ),
    GenreItem(
        id = 16, name = "Animation", label = "IMAGINATION",
        imageUrl = "https://images.unsplash.com/photo-1534330207526-8e81f10ec6fc?q=80&w=600&auto=format&fit=crop",
        accentColor = Color(0xFF8E24AA)
    ),
    GenreItem(
        id = 35, name = "Comedy", label = "LAUGH OUT LOUD",
        imageUrl = "https://images.unsplash.com/photo-1527224857830-43a7acc85260?q=80&w=600&auto=format&fit=crop",
        accentColor = Color(0xFFFDD835)
    ),
    GenreItem(
        id = 80, name = "Crime", label = "DARK STREETS",
        imageUrl = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?q=80&w=600&auto=format&fit=crop",
        accentColor = Color(0xFF546E7A)
    ),
    GenreItem(
        id = 99, name = "Documentary", label = "REAL WORLD",
        imageUrl = "https://images.unsplash.com/photo-1495020689067-958852a7765e?q=80&w=600&auto=format&fit=crop",
        accentColor = Color(0xFF00838F)
    ),
    GenreItem(
        id = 18, name = "Drama", label = "HUMAN STORIES",
        imageUrl = "https://images.unsplash.com/photo-1478720568477-152d9b164e26?q=80&w=600&auto=format&fit=crop",
        accentColor = Color(0xFF5E35B1)
    ),
    GenreItem(
        id = 10751, name = "Family", label = "TOGETHER",
        imageUrl = "https://images.unsplash.com/photo-1511895426328-dc8714191011?q=80&w=600&auto=format&fit=crop",
        accentColor = Color(0xFFFF7043)
    ),
    GenreItem(
        id = 14, name = "Fantasy", label = "OTHER WORLDS",
        imageUrl = "https://images.unsplash.com/photo-1518709766631-a6a7f45921c3?q=80&w=600&auto=format&fit=crop",
        accentColor = Color(0xFF1E88E5)
    ),
    GenreItem(
        id = 36, name = "History", label = "PAST LIVES",
        imageUrl = "https://images.unsplash.com/photo-1461360370896-922624d12aa1?q=80&w=600&auto=format&fit=crop",
        accentColor = Color(0xFF8D6E63)
    ),
    GenreItem(
        id = 27, name = "Horror", label = "FEAR THE DARK",
        imageUrl = "https://images.unsplash.com/photo-1509248961158-e54f6934749c?q=80&w=600&auto=format&fit=crop",
        accentColor = Color(0xFFBF360C)
    ),
    GenreItem(
        id = 10402, name = "Music", label = "FEEL THE BEAT",
        imageUrl = "https://images.unsplash.com/photo-1514320291840-2e0a9bf2a9ae?q=80&w=600&auto=format&fit=crop",
        accentColor = Color(0xFFE91E63)
    ),
    GenreItem(
        id = 9648, name = "Mystery", label = "UNRAVEL IT",
        imageUrl = "https://images.unsplash.com/photo-1519508234389-4a3cb1de1a39?q=80&w=600&auto=format&fit=crop",
        accentColor = Color(0xFF37474F)
    ),
    GenreItem(
        id = 10749, name = "Romance", label = "LOVE STORY",
        imageUrl = "https://images.unsplash.com/photo-1518979006264-2cd464ef6a24?q=80&w=600&auto=format&fit=crop",
        accentColor = Color(0xFFEC407A)
    ),
    GenreItem(
        id = 878, name = "Sci-Fi", label = "FUTURE & SPACE",
        imageUrl = "https://images.unsplash.com/photo-1446776811953-b23d57bd21aa?q=80&w=600&auto=format&fit=crop",
        accentColor = Color(0xFF00B0FF)
    ),
    GenreItem(
        id = 53, name = "Thriller", label = "EDGE OF SEAT",
        imageUrl = "https://images.unsplash.com/photo-1500462918059-b1a0cb512f1d?q=80&w=600&auto=format&fit=crop",
        accentColor = Color(0xFF6D4C41)
    ),
    GenreItem(
        id = 10752, name = "War", label = "SACRIFICE",
        imageUrl = "https://images.unsplash.com/photo-1580130379624-3a069adbffc5?q=80&w=600&auto=format&fit=crop",
        accentColor = Color(0xFF827717)
    ),
    GenreItem(
        id = 37, name = "Western", label = "WILD WEST",
        imageUrl = "https://images.unsplash.com/photo-1555881400-74d7acaacd8b?q=80&w=600&auto=format&fit=crop",
        accentColor = Color(0xFFBF8F00)
    ),
)

// ─── Screen ───────────────────────────────────────────────────────────────────
@Composable
fun SearchScreen(
    viewModel: SearchViewModel,
    navController: NavController
) {
    // Restored from ViewModel so the query survives back-navigation
    val persistedQuery by viewModel.searchQuery.collectAsState()
    var query by remember(persistedQuery) { mutableStateOf(persistedQuery) }
    val uiState by viewModel.uiState.collectAsState()
    val gridState = rememberLazyGridState()

    Scaffold(
        containerColor = BackgroundDark
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = paddingValues.calculateTopPadding())
                    .background(BackgroundDark)
            ) {
                // ── Search Bar ──────────────────────────────────────────────
                OutlinedTextField(
                    value = query,
                    onValueChange = {
                        query = it
                        viewModel.searchMovies(it)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    placeholder = { Text("Search movies...", color = TextSecondary) },
                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = null, tint = TextSecondary)
                    },
                    trailingIcon = {
                        if (query.isNotEmpty()){
                            IconButton(
                                onClick = {
                                    query = ""
                                    viewModel.searchMovies("")
                                }
                            ) {
                                Icon(Icons.Default.Close, contentDescription = null, tint = TextSecondary)
                            }
                        }
                    },
                    shape = RoundedCornerShape(14.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = CardDark,
                        unfocusedContainerColor = CardDark,
                        focusedBorderColor = AccentRed,
                        unfocusedBorderColor = Color.Transparent,
                        cursorColor = AccentRed,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    )
                )

                // ── Results or Genre Categories ────────────────────────────
                if (query.isEmpty()) {
                    GenreCategoryContent(
                        genres = genreList,
                        onGenreClick = { genre ->
                            navController.navigate(Routes.GenreMoviesScreen(genre.id, genre.name))
                        }
                    )
                } else {
                    // ── Search Results ──────────────────────────────────────
                    if (uiState.isLoading) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(color = AccentRed)
                        }
                    } else if (uiState.error != null) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text(text = "Error: ${uiState.error}", color = Color.Red)
                        }
                    } else if (uiState.movies.isEmpty()) {
                        EmptySearchState(false)
                    } else {
                        LazyVerticalGrid(
                            state = gridState,
                            columns = GridCells.Fixed(2),
                            contentPadding = PaddingValues(
                                start = 16.dp, end = 16.dp, top = 8.dp, bottom = 100.dp
                            ),
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            itemsIndexed(uiState.movies) { index, movie ->
                                if (index >= uiState.movies.size - 4 &&
                                    !uiState.isLoadingMore && !uiState.isEndReached
                                ) {
                                    LaunchedEffect(uiState.movies.size) {
                                        viewModel.loadNextPage()
                                    }
                                }
                                MovieSearchCard(movie = movie) {
                                    navController.navigate(Routes.MovieDetailsScreen(movie.id))
                                }
                            }

                            if (uiState.isLoadingMore) {
                                item(span = { GridItemSpan(2) }) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        CircularProgressIndicator(
                                            color = AccentRed,
                                            modifier = Modifier.size(32.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
            
            // Floating Bottom NavBar
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
            ) {
                BottomNavBar(navController = navController)
            }
        }
    }
}

// ─── Genre Category Grid ──────────────────────────────────────────────────────
@Composable
private fun GenreCategoryContent(
    genres: List<GenreItem>,
    onGenreClick: (GenreItem) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp)
        ) {
            Text(
                text = "BROWSE BY",
                color = TextSecondary,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )
            Text(
                text = "GENRE",
                color = TextPrimary,
                fontSize = 32.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = (-0.5).sp,
                lineHeight = 34.sp
            )
            Box(
                modifier = Modifier
                    .width(40.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(AccentRed)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(
                start = 16.dp, end = 16.dp, top = 4.dp, bottom = 100.dp
            ),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(genres) { genre ->
                GenreCard(genre = genre, onClick = { onGenreClick(genre) })
            }
        }
    }
}

// ─── Genre Card ───────────────────────────────────────────────────────────────
@Composable
private fun GenreCard(genre: GenreItem, onClick: () -> Unit) {
    var pressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.96f else 1f,
        animationSpec = tween(100),
        label = "scale"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp)
            .scale(scale)
            .clip(RoundedCornerShape(16.dp))
            .clickable {
                pressed = true
                onClick()
            }
    ) {
        // Background image
        AsyncImage(
            model = genre.imageUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Gradient overlay — darkens from bottom, tinted with accent color
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.15f),
                            genre.accentColor.copy(alpha = 0.55f),
                            Color.Black.copy(alpha = 0.82f)
                        )
                    )
                )
        )

        // Left accent stripe
        Box(
            modifier = Modifier
                .width(4.dp)
                .fillMaxHeight()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            genre.accentColor.copy(alpha = 0f),
                            genre.accentColor,
                            genre.accentColor.copy(alpha = 0.6f)
                        )
                    )
                )
        )

        // Text content
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 12.dp, bottom = 12.dp, end = 8.dp)
        ) {
            // Small label tag
            Surface(
                shape = RoundedCornerShape(4.dp),
                color = genre.accentColor.copy(alpha = 0.9f),
                modifier = Modifier.padding(bottom = 4.dp)
            ) {
                Text(
                    text = genre.label,
                    color = Color.White,
                    fontSize = 8.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.sp,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }

            Text(
                text = genre.name,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 0.5.sp
            )
        }
    }
}

// ─── Movie Search Card (unchanged) ───────────────────────────────────────────
@Composable
fun MovieSearchCard(movie: MovieDto, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        AsyncImage(
            model = "https://image.tmdb.org/t/p/w342${movie.poster_path}",
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(CardDark)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = movie.original_title,
            color = TextPrimary,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
        Text(
            text = if (movie.release_date.length >= 4) movie.release_date.take(4) else movie.release_date,
            color = TextSecondary,
            fontSize = 12.sp
        )
    }
}

// ─── Empty State ──────────────────────────────────────────────────────────────
@Composable
fun EmptySearchState(isInitial: Boolean) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                Icons.Default.Search,
                contentDescription = null,
                tint = TextSecondary.copy(alpha = 0.3f),
                modifier = Modifier.size(80.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = if (isInitial) "Search for your favorite movies" else "No movies found",
                color = TextSecondary,
                fontSize = 16.sp
            )
        }
    }
}

// Keep backward-compat for CategoryData if referenced elsewhere
data class CategoryData(val name: String, val subtitle: String, val imageUrl: String)