package com.droidmaster.moviereviewapp.features.home.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.droidmaster.moviereviewapp.core.network.utils.Resource
import com.droidmaster.moviereviewapp.features.home.HomeViewModel
import com.droidmaster.moviereviewapp.features.home.ui.components.MovieSection
import com.droidmaster.moviereviewapp.navigation.Routes
import com.droidmaster.moviereviewapp.ui.components.BottomNavBar
import com.droidmaster.moviereviewapp.ui.theme.*

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    navController: NavController,
    userName: String = "MARMINA"
) {
    val uiState = viewModel.uiState.collectAsState().value
    val heroMovie = (uiState.nowPlaying as? Resource.Success)?.data?.movieList?.firstOrNull()

    Scaffold(
        bottomBar = {
            BottomNavBar(navController = navController)
        },
        containerColor = BackgroundDark
    ) { paddingValues ->
        // To make the content visible behind the floating navbar, 
        // we DO NOT apply the bottom padding from paddingValues.
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundDark)
        ) {

            // ── Hero ──────────────────────────────────────────────────
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(480.dp)
                ) {
                    AsyncImage(
                        model = "https://image.tmdb.org/t/p/w780${heroMovie?.backdrop_path}",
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
                                        Color(0x55000000),
                                        Color(0xCC0A0A0F),
                                        BackgroundDark
                                    )
                                )
                            )
                    )

                    // Top bar
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 48.dp)
                            .align(Alignment.TopStart),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                "Welcome back",
                                fontSize = 12.sp,
                                color = TextSecondary,
                                letterSpacing = 1.sp
                            )
                            Text(
                                userName,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Black,
                                color = TextPrimary,
                                letterSpacing = 2.sp
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            IconButton(
                                onClick = { navController.navigate(Routes.SearchScreen) },
                                modifier = Modifier
                                    .size(38.dp)
                                    .background(Color(0x33FFFFFF), RoundedCornerShape(12.dp))
                            ) {
                                Icon(
                                    Icons.Default.Search,
                                    contentDescription = null,
                                    tint = TextPrimary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            IconButton(
                                onClick = {},
                                modifier = Modifier
                                    .size(38.dp)
                                    .background(Color(0x33FFFFFF), RoundedCornerShape(12.dp))
                            ) {
                                Icon(
                                    Icons.Default.Notifications,
                                    contentDescription = null,
                                    tint = TextPrimary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }

                    // Hero info
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(horizontal = 20.dp, vertical = 24.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = AccentRed,
                            modifier = Modifier.padding(bottom = 10.dp)
                        ) {
                            Text(
                                "FEATURED",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                letterSpacing = 2.sp,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(bottom = 6.dp)
                        ) {
                            Icon(
                                Icons.Default.Star,
                                contentDescription = null,
                                tint = StarGold,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                String.format("%.1f", heroMovie?.vote_average ?: 0f),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = StarGold
                            )
                        }
                        Text(
                            text = heroMovie?.title?.uppercase() ?: "",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Black,
                            color = TextPrimary,
                            letterSpacing = 1.sp,
                            lineHeight = 32.sp,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Text(
                            text = "${heroMovie?.release_date?.take(4) ?: ""}  •  ${
                                heroMovie?.original_language?.uppercase() ?: ""
                            }",
                            fontSize = 12.sp,
                            color = TextSecondary,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Button(
                                onClick = {
                                    heroMovie?.let {
                                        navController.navigate(
                                            Routes.MovieDetailsScreen(
                                                it.id
                                            )
                                        )
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = AccentRed),
                                shape = RoundedCornerShape(12.dp),
                                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp)
                            ) {
                                Icon(
                                    Icons.Default.PlayArrow,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text("View Details", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            }
                            OutlinedButton(
                                onClick = {},
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = TextPrimary),
                                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp),
                                border = BorderStroke(1.dp, Color(0x55FFFFFF))
                            ) {
                                Icon(
                                    Icons.Default.Bookmark,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text("Watchlist", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                            }
                        }
                    }
                }
            }

            // ── Sections ──────────────────────────────────────────────
            item {
                MovieSection("NOW PLAYING", uiState.nowPlaying) {
                    navController.navigate(Routes.MovieDetailsScreen(id = it.id))
                }
            }
            item {
                MovieSection("POPULAR", uiState.popular) {
                    navController.navigate(Routes.MovieDetailsScreen(id = it.id))
                }
            }
            item {
                MovieSection("TOP RATED", uiState.topRated) {
                    navController.navigate(Routes.MovieDetailsScreen(id = it.id))
                }
            }
            item {
                MovieSection("UPCOMING", uiState.upcoming) {
                    navController.navigate(Routes.MovieDetailsScreen(id = it.id))
                }
            }

            // Extra space at bottom to allow scrolling above the floating navbar
            item { Spacer(Modifier.height(100.dp)) }
        }
    }
}
