package com.droidmaster.moviereviewapp.features.home.ui

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.droidmaster.moviereviewapp.core.network.utils.Resource
import com.droidmaster.moviereviewapp.features.auth.AuthViewModel
import com.droidmaster.moviereviewapp.features.home.HomeViewModel
import com.droidmaster.moviereviewapp.features.home.ui.components.MovieSection
import com.droidmaster.moviereviewapp.navigation.Routes
import com.droidmaster.moviereviewapp.ui.components.BottomNavBar
import com.droidmaster.moviereviewapp.ui.theme.AccentRed
import com.droidmaster.moviereviewapp.ui.theme.BackgroundDark
import com.droidmaster.moviereviewapp.ui.theme.CardDark
import com.droidmaster.moviereviewapp.ui.theme.StarGold
import com.droidmaster.moviereviewapp.ui.theme.TextPrimary
import com.droidmaster.moviereviewapp.ui.theme.TextSecondary
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    navController: NavController,
    authViewModel: AuthViewModel,
) {
    val uiState = viewModel.uiState.collectAsState().value
    val heroMovie = (uiState.nowPlaying as? Resource.Success)?.data?.movieList?.firstOrNull()
    val context = LocalContext.current
    val view = LocalView.current
    val userName = authViewModel.currentUser?.displayName ?: "CineVault User"

    var isRefreshing by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    var showExitDialog by remember { mutableStateOf(false) }

    // ── Draw the hero image behind the status bar ─────────────────────────────
    SideEffect {
        val window = (context as Activity).window
        WindowCompat.setDecorFitsSystemWindows(window, false)
        window.statusBarColor = Color.Transparent.toArgb()
        WindowInsetsControllerCompat(window, view).isAppearanceLightStatusBars = false
    }

    BackHandler { showExitDialog = true }

    if (showExitDialog) {
        AlertDialog(
            onDismissRequest = { showExitDialog = false },
            title = {
                Text("Exit App", color = TextPrimary, fontWeight = FontWeight.Bold)
            },
            text = {
                Text("Are you sure you want to exit the app?", color = TextSecondary)
            },
            confirmButton = {
                TextButton(onClick = { (context as? Activity)?.finish() }) {
                    Text("Yes", color = AccentRed, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showExitDialog = false }) {
                    Text("No", color = TextPrimary)
                }
            },
            containerColor = CardDark,
            shape = RoundedCornerShape(16.dp)
        )
    }

    Scaffold(
        containerColor = BackgroundDark,
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { _ ->
        Box(modifier = Modifier.fillMaxSize()) {
            PullToRefreshBox(
                isRefreshing = isRefreshing,
                onRefresh = {
                    scope.launch {
                        isRefreshing = true
                        viewModel.fetchAllSections()
                        isRefreshing = false
                    }
                },
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.TopCenter
            ) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(BackgroundDark)
                ) {

                    // ── Hero ─────────────────────────────────────────────────
                    item {
                        // wrapContentHeight so the hero grows naturally with the title
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .wrapContentHeight()
                        ) {
                            // Backdrop — fixed visual height behind the content
                            AsyncImage(
                                model = "https://image.tmdb.org/t/p/w780${heroMovie?.backdrop_path}",
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(520.dp)
                            )

                            // Gradient scrim — same fixed height as the image
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(520.dp)
                                    .background(
                                        Brush.verticalGradient(
                                            colorStops = arrayOf(
                                                0.0f to Color(0x22000000),
                                                0.55f to Color(0xAA0A0A0F),
                                                1.0f to BackgroundDark
                                            )
                                        )
                                    )
                            )

                            // All hero content in one column — top bar + hero info
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .wrapContentHeight()
                            ) {
                                // Top bar
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .statusBarsPadding()
                                        .padding(horizontal = 20.dp, vertical = 16.dp),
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
                                            if (userName.length > 15) "${userName.take(15)}…" else userName,
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Black,
                                            color = TextPrimary,
                                            letterSpacing = 2.sp
                                        )
                                    }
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
                                }

                                // Push hero info down to roughly where the image ends
                                Spacer(Modifier.height(260.dp))

                                // Hero info — sits on top of the gradient, title never truncates
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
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
                                            modifier = Modifier.padding(
                                                horizontal = 10.dp,
                                                vertical = 4.dp
                                            )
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

                                    // Full title — no maxLines, no fixed height, wraps freely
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
                                    Button(
                                        onClick = {
                                            heroMovie?.let {
                                                navController.navigate(
                                                    Routes.MovieDetailsScreen(it.id)
                                                )
                                            }
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = AccentRed),
                                        shape = RoundedCornerShape(12.dp),
                                        contentPadding = PaddingValues(
                                            horizontal = 20.dp,
                                            vertical = 10.dp
                                        )
                                    ) {
                                        Icon(
                                            Icons.Default.PlayArrow,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(Modifier.width(6.dp))
                                        Text(
                                            "View Details",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // ── Sections ─────────────────────────────────────────────
                    item {
                        MovieSection(
                            title = "NOW PLAYING",
                            resource = uiState.nowPlaying,
                            onSeeAllClick = { navController.navigate(Routes.SeeMoreScreen("NOW PLAYING")) },
                            onMovieClick = { navController.navigate(Routes.MovieDetailsScreen(id = it.id)) }
                        )
                    }
                    item {
                        MovieSection(
                            title = "POPULAR",
                            resource = uiState.popular,
                            onSeeAllClick = { navController.navigate(Routes.SeeMoreScreen("POPULAR")) },
                            onMovieClick = { navController.navigate(Routes.MovieDetailsScreen(id = it.id)) }
                        )
                    }
                    item {
                        MovieSection(
                            title = "TOP RATED",
                            resource = uiState.topRated,
                            onSeeAllClick = { navController.navigate(Routes.SeeMoreScreen("TOP RATED")) },
                            onMovieClick = { navController.navigate(Routes.MovieDetailsScreen(id = it.id)) }
                        )
                    }
                    item {
                        MovieSection(
                            title = "UPCOMING",
                            resource = uiState.upcoming,
                            onSeeAllClick = { navController.navigate(Routes.SeeMoreScreen("UPCOMING")) },
                            onMovieClick = { navController.navigate(Routes.MovieDetailsScreen(id = it.id)) }
                        )
                    }

                    item { Spacer(Modifier.height(110.dp)) }
                }
            }

            // Floating bottom nav bar
            Box(modifier = Modifier.align(Alignment.BottomCenter)) {
                BottomNavBar(navController = navController)
            }
        }
    }
}