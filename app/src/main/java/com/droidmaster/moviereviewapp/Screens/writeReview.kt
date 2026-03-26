package com.droidmaster.moviereviewapp.Screens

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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*

// ─── Colors ───────────────────────────────────────────────────────────────────
private val BgDark        = Color(0xFF0A0A0F)
private val BgCard        = Color(0xFF141418)
private val BgField       = Color(0xFF141418)
private val AccentRed     = Color(0xFFE53935)
private val StarActive    = Color(0xFFFFB300)
private val StarInactive  = Color(0xFF2E2E3A)
private val TextPrimary   = Color(0xFFFFFFFF)
private val TextSecondary = Color(0xFF9E9E9E)
private val LabelColor    = Color(0xFF7A7A8A)
private val BtnDisabled   = Color(0xFF1E1E26)

// Hoisted to avoid repeated object allocation on every recomposition
private val PosterGradient = Brush.linearGradient(
    listOf(Color(0xFF0D1B2A), Color(0xFF1A0A0A))
)

private const val MAX_CHARS = 500

// ─── Screen ───────────────────────────────────────────────────────────────────
@Composable
fun WriteReviewScreen(
    movieTitle: String   = "MIDNIGHT DETECTIVE",
    movieYear: String    = "2024",
    movieRuntime: String = "2h 35m",
    onBack: () -> Unit   = {},
    onSubmit: (rating: Int, review: String) -> Unit = { _, _ -> }
) {
    var selectedRating by remember { mutableStateOf(0) }
    var hoveredStar    by remember { mutableStateOf(0) }
    var reviewText     by remember { mutableStateOf("") }

    // Only recomputes when selectedRating or reviewText actually change
    val canSubmit by remember {
        derivedStateOf { selectedRating > 0 && reviewText.isNotBlank() }
    }

    val charCount     = reviewText.length
    val charCountText = remember(charCount) { "$charCount/$MAX_CHARS" }
    val movieMeta     = remember(movieYear, movieRuntime) { "$movieYear · $movieRuntime" }

    // Stable lambda references to avoid recomposing callers
    val stableOnBack   = remember { onBack }
    val stableOnSubmit = remember { onSubmit }

    // Stable TextField colors — all inputs are top-level constants so this
    // object never triggers unnecessary recompositions
    val textFieldColors = OutlinedTextFieldDefaults.colors(
        focusedContainerColor    = BgField,
        unfocusedContainerColor  = BgField,
        focusedBorderColor       = AccentRed,
        unfocusedBorderColor     = Color.Transparent,
        cursorColor              = AccentRed,
        focusedTextColor         = TextPrimary,
        unfocusedTextColor       = TextPrimary
    )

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
                    .background(BgCard)
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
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
                        text = movieTitle,
                        color = TextPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 0.5.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = movieMeta,
                        color = TextSecondary,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // ── Star Rating ───────────────────────────────────────────────
            Text(
                text = "YOUR RATING",
                color = LabelColor,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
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

            // Only recomputes ratingLabel when selectedRating changes
            if (selectedRating > 0) {
                val label = remember(selectedRating) { ratingLabel(selectedRating) }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = label,
                    color = StarActive,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // ── Review Text ───────────────────────────────────────────────
            Text(
                text = "YOUR REVIEW",
                color = LabelColor,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(10.dp))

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
                colors = textFieldColors,
                singleLine = false,
                minLines   = 5
            )

            // Character counter
            Text(
                text = charCountText,
                color = if (charCount >= MAX_CHARS) AccentRed else TextSecondary,
                fontSize = 11.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp),
                textAlign = TextAlign.End
            )

            Spacer(modifier = Modifier.height(28.dp))
        }

        // ── Submit Button ─────────────────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(BgDark)
                .padding(horizontal = 20.dp, vertical = 16.dp)
                .navigationBarsPadding()
        ) {
            Button(
                onClick = { if (canSubmit) stableOnSubmit(selectedRating, reviewText) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                enabled = canSubmit,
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
                    text = "Submit Review",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

// ─── Star Icon ────────────────────────────────────────────────────────────────
@Composable
private fun StarIcon(
    star: Int,
    selectedRating: Int,
    hoveredStar: Int,
    onStarClick: () -> Unit
) {
    val isActive = star <= (if (hoveredStar > 0) hoveredStar else selectedRating)

    val starColor by animateColorAsState(
        targetValue    = if (isActive) StarActive else StarInactive,
        label          = "starColor"
    )
    val scale by animateFloatAsState(
        targetValue    = if (isActive) 1.2f else 1f,
        animationSpec  = spring(),
        label          = "starScale"
    )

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

// ─── Helpers ──────────────────────────────────────────────────────────────────
private fun ratingLabel(rating: Int): String = when (rating) {
    1, 2 -> "Terrible 😞"
    3, 4 -> "Below Average"
    5, 6 -> "Average 🙂"
    7, 8 -> "Good 👍"
    9    -> "Great! ⭐"
    10   -> "Masterpiece! 🏆"
    else -> ""
}

// ─── Preview ──────────────────────────────────────────────────────────────────
@Preview(showBackground = true, backgroundColor = 0xFF0A0A0F, showSystemUi = true)
@Composable
fun WriteReviewScreenPreview() {
    MaterialTheme {
        WriteReviewScreen()
    }
}