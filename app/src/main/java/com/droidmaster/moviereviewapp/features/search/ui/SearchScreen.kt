package com.droidmaster.moviereviewapp.features.search.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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

@Composable
fun SearchScreen(
    viewModel: SearchViewModel,
    navController: NavController
) {
    var query by remember { mutableStateOf("") }
    val uiState by viewModel.uiState.collectAsState()
    val gridState = rememberLazyGridState()

    Scaffold(
        bottomBar = {
            BottomNavBar(navController = navController)
        },
        containerColor = BackgroundDark
    ) { paddingValues ->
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
                    .padding(16.dp),
                placeholder = { Text("Search movies...", color = TextSecondary) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = TextSecondary) },
                shape = RoundedCornerShape(12.dp),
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

            // ── Results or Categories ──────────────────────────────────
            if (query.isEmpty()) {
                CategoryContent()
            } else {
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
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 100.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        itemsIndexed(uiState.movies) { index, movie ->
                            // Pagination trigger
                            if (index >= uiState.movies.size - 4 && !uiState.isLoadingMore && !uiState.isEndReached) {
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
                                    CircularProgressIndicator(color = AccentRed, modifier = Modifier.size(32.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CategoryContent() {
    val categories = listOf(
        CategoryData("NOIR", "CINÉMATOGRAPHIQUE", "https://images.unsplash.com/photo-1536440136628-849c177e76a1?q=80&w=342&auto=format&fit=crop"),
        CategoryData("SCI-FI", "FUTURE & SPACE", "https://images.unsplash.com/photo-1614728263952-84ea256f9679?q=80&w=342&auto=format&fit=crop"),
        CategoryData("HORROR", "DARK ATMOSPHERE", "https://images.unsplash.com/photo-1626814026160-2237a95fc5a0?q=80&w=342&auto=format&fit=crop"),
        CategoryData("INDIE", "AUTEURS & ORIGINALS", "https://images.unsplash.com/photo-1485846234645-a62644f84728?q=80&w=342&auto=format&fit=crop"),
        CategoryData("CLASSICS", "GOLDEN AGE", "https://images.unsplash.com/photo-1517604931442-7e0c8ed2963c?q=80&w=342&auto=format&fit=crop"),
        CategoryData("ACTION", "ADRENALINE", "https://images.unsplash.com/photo-1536440136628-849c177e76a1?q=80&w=342&auto=format&fit=crop"),
        CategoryData("ROMANCE", "EMOTION", "https://images.unsplash.com/photo-1518133910546-b6c2fb7d79e3?q=80&w=342&auto=format&fit=crop"),
        CategoryData("DOCS", "REAL WORLD", "https://images.unsplash.com/photo-1551269901-5c5e14c25df7?q=80&w=342&auto=format&fit=crop"),
        CategoryData("ANIM", "IMAGINATION", "https://images.unsplash.com/photo-1550745165-9bc0b252726f?q=80&w=342&auto=format&fit=crop")
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "CHOOSE YOUR",
            color = Color.White,
            fontSize = 32.sp,
            fontWeight = FontWeight.Black,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
        Text(
            text = "NARRATIVE",
            color = Color(0xFFE9013A),
            fontSize = 32.sp,
            fontWeight = FontWeight.Black,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Dive into curated atmospheres and cinematic depths. Every genre is a door to a different world.",
            color = Color.White.copy(alpha = 0.6f),
            fontSize = 14.sp,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
        Spacer(modifier = Modifier.height(32.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 100.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(categories) { category ->
                CategoryCard(category)
            }
        }
    }
}

@Composable
fun CategoryCard(category: CategoryData) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clip(RoundedCornerShape(24.dp))
            .clickable { /* Handle Category Click */ }
    ) {
        AsyncImage(
            model = category.imageUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        // Dark Overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f))
                    )
                )
        )
        // Content
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        ) {
            Text(
                text = category.subtitle,
                color = Color(0xFFE9013A),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
            Text(
                text = category.name,
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Black
            )
        }
    }
}

data class CategoryData(val name: String, val subtitle: String, val imageUrl: String)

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
            text = movie.title,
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
