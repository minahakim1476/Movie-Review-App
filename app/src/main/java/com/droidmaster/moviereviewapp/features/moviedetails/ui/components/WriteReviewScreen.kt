package com.droidmaster.moviereviewapp.features.moviedetails.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.*
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.droidmaster.moviereviewapp.core.network.utils.Resource
import com.droidmaster.moviereviewapp.features.auth.AuthState
import com.droidmaster.moviereviewapp.features.auth.AuthViewModel
import com.droidmaster.moviereviewapp.features.moviedetails.MovieDetailsViewModel
import com.droidmaster.moviereviewapp.navigation.Routes
import com.droidmaster.moviereviewapp.ui.theme.AccentRed
import com.droidmaster.moviereviewapp.ui.theme.BackgroundDark
import com.droidmaster.moviereviewapp.ui.theme.CardDark

private val StarActive    = Color(0xFFFFB300)
private val StarInactive  = Color(0xFF444444)
private val TextPrimary   = Color(0xFFFFFFFF)
private val TextSecondary = Color(0xFF9E9E9E)
private val LabelColor    = Color(0xFF808080)
private val BtnDisabled   = Color(0xFF1E1E26)
private val PosterGradient = Brush.linearGradient(listOf(Color(0xFF0D1B2A), Color(0xFF1A0A0A)))
private const val MAX_CHARS = 500

@Composable
fun WriteReviewScreen(
    movieId: Int,
    viewModel: MovieDetailsViewModel,
    authViewModel: AuthViewModel,
    navController: NavController
) {
    val uiState by viewModel.uiState.collectAsState()
    val movie = (uiState.movie as? Resource.Success)?.data

    // 1. Observe AuthState to check if user is logged in
    val authState by authViewModel.authState.collectAsState()
    val isLoggedIn = authState is AuthState.Success

    var selectedRating by remember { mutableStateOf(0) }
    var hoveredStar    by remember { mutableStateOf(0) }
    var reviewText     by remember { mutableStateOf("") }

    val canSubmit by remember {
        derivedStateOf { selectedRating > 0 && reviewText.isNotBlank() }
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
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = TextPrimary)
            }
            Text(
                text = "WRITE REVIEW",
                color = TextPrimary,
                fontSize = 19.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 2.sp,
                modifier = Modifier.padding(start = 4.dp)
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // ── Movie Card ────────────────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(CardDark)
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Poster Placeholder
                Box(
                    modifier = Modifier
                        .size(width = 52.dp, height = 68.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(PosterGradient),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Movie,
                        contentDescription = null,
                        tint = TextSecondary,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text(
                        text = movie?.title ?: "Loading...",
                        color = TextPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 0.5.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${movie?.release_date?.take(4) ?: ""} · ${movie?.runtime ?: 0}m",
                        color = TextSecondary,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "YOUR RATING",
                color = LabelColor,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.5.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            // ── 10 Star Rating Row ────────────────────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                (1..10).forEach { star ->
                    StarIcon(
                        star = star,
                        selectedRating = selectedRating,
                        hoveredStar = hoveredStar,
                        onStarClick = {
                            selectedRating = star
                            hoveredStar = 0
                        }
                    )
                }
            }

            if (selectedRating > 0) {
                val label = ratingLabel(selectedRating)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = label,
                    color = StarActive,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "YOUR REVIEW",
                color = LabelColor,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.5.sp
            )
            Spacer(modifier = Modifier.height(10.dp))

            // ── Review Text Field ─────────────────────────────────────────
            OutlinedTextField(
                value = reviewText,
                onValueChange = { if (it.length <= MAX_CHARS) reviewText = it },
                placeholder = {
                    Text(
                        "Share your thoughts about this movie...",
                        color = TextSecondary.copy(alpha = 0.5f),
                        fontSize = 13.sp
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 140.dp),
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor    = CardDark,
                    unfocusedContainerColor  = CardDark,
                    focusedBorderColor       = AccentRed,
                    unfocusedBorderColor     = Color.Transparent,
                    cursorColor              = AccentRed,
                    focusedTextColor         = TextPrimary,
                    unfocusedTextColor       = TextPrimary
                ),
                singleLine = false,
                minLines   = 5
            )

            Text(
                text = "${reviewText.length}/$MAX_CHARS",
                color = if (reviewText.length >= MAX_CHARS) AccentRed else TextSecondary,
                fontSize = 11.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp),
                textAlign = TextAlign.End
            )

            Spacer(modifier = Modifier.height(28.dp))
        }

        // ── Bottom Action Button ──────────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(BackgroundDark)
                .padding(horizontal = 20.dp, vertical = 16.dp)
                .navigationBarsPadding()
        ) {
            Button(
                onClick = {
                    if (isLoggedIn) {
                        // 2. Logic: If logged in, proceed with submission
                        // viewModel.submitReview(movieId, selectedRating, reviewText)
                        navController.popBackStack()
                    } else {
                        // 3. Logic: If NOT logged in, redirect to login
                        navController.navigate(Routes.LoginScreen)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                enabled = canSubmit, // Button stays disabled until user selects a star and types
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor         = AccentRed,
                    disabledContainerColor = BtnDisabled,
                    contentColor           = TextPrimary,
                    disabledContentColor   = TextSecondary
                ),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Text(
                    text = if (isLoggedIn) "Submit Review" else "Login to Submit",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun StarIcon(
    star: Int,
    selectedRating: Int,
    hoveredStar: Int,
    onStarClick: () -> Unit
) {
    val isActive = star <= (if (hoveredStar > 0) hoveredStar else selectedRating)
    val starColor by animateColorAsState(targetValue = if (isActive) StarActive else StarInactive)
    val scale by animateFloatAsState(targetValue = if (isActive) 1.2f else 1f, animationSpec = spring())
    val interactionSource = remember { MutableInteractionSource() }

    Icon(
        imageVector    = if (isActive) Icons.Filled.Star else Icons.Outlined.Star,
        contentDescription = "$star stars",
        tint           = starColor,
        modifier       = Modifier
            .size(28.dp)
            .scale(scale)
            .clickable(
                indication        = null,
                interactionSource = interactionSource
            ) { onStarClick() }
    )
}

private fun ratingLabel(rating: Int): String = when (rating) {
    1 -> "Appalling 🤮"
    2 -> "Horrible 🤢"
    3 -> "Very Bad 😠"
    4 -> "Bad 🙁"
    5 -> "Average 😐"
    6 -> "Fine 🙂"
    7 -> "Good 👍"
    8 -> "Very Good 😊"
    9 -> "Great 😍"
    10 -> "Masterpiece! 🏆"
    else -> ""
}
