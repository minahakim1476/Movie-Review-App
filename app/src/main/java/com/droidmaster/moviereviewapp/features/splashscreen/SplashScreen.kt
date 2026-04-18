package com.droidmaster.moviereviewapp.features.splashscreen

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import com.droidmaster.moviereviewapp.R

@Composable
fun SplashScreen(
    onNavigateToNext: () -> Unit
) {
    var startAnimation by remember { mutableStateOf(false) }
    var ringExitAnimation by remember { mutableStateOf(false) }
    var logoExitAnimation by remember { mutableStateOf(false) }

    // --- Logo alpha: fades in on enter, fades out on exit ---
    val logoAlpha by animateFloatAsState(
        targetValue = when {
            logoExitAnimation -> 0f
            startAnimation -> 1f
            else -> 0f
        },
        animationSpec = tween(
            durationMillis = if (logoExitAnimation) 420 else 900,
            easing = FastOutSlowInEasing
        ),
        label = "logoAlpha"
    )

    // --- Logo scale: springs in from small, scales up slightly on exit ---
    val logoScale by animateFloatAsState(
        targetValue = when {
            logoExitAnimation -> 1.15f
            startAnimation -> 1f
            else -> 0.75f
        },
        animationSpec = if (logoExitAnimation) {
            tween(420, easing = FastOutSlowInEasing)
        } else {
            spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessMedium
            )
        },
        label = "logoScale"
    )

    // --- Rings + glow: fade in after logo appears, fade out BEFORE logo exits ---
    val ringAlpha by animateFloatAsState(
        targetValue = if (startAnimation && !ringExitAnimation) 1f else 0f,
        animationSpec = tween(
            durationMillis = if (ringExitAnimation) 300 else 700,
            delayMillis = if (!ringExitAnimation && !logoExitAnimation) 400 else 0,
            easing = FastOutSlowInEasing
        ),
        label = "ringAlpha"
    )

    val glowAlpha by animateFloatAsState(
        targetValue = if (startAnimation && !ringExitAnimation) 1f else 0f,
        animationSpec = tween(
            durationMillis = if (ringExitAnimation) 300 else 500,
            delayMillis = if (!ringExitAnimation && !logoExitAnimation) 400 else 0,
            easing = FastOutSlowInEasing
        ),
        label = "glowAlpha"
    )

    // --- Infinite: breathing pulse + two expanding rings ---
    val infiniteTransition = rememberInfiniteTransition(label = "infinite")

    val breatheScale by infiniteTransition.animateFloat(
        initialValue = 0.97f,
        targetValue = 1.02f,
        animationSpec = infiniteRepeatable(
            animation = tween(1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "breathe"
    )

    val outerRingScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.55f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, easing = LinearOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "outerRingScale"
    )

    val outerRingAlpha by infiniteTransition.animateFloat(
        initialValue = 0.45f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, easing = FastOutLinearInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "outerRingAlpha"
    )

    val innerRingScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.35f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, delayMillis = 600, easing = LinearOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "innerRingScale"
    )

    val innerRingAlpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, delayMillis = 600, easing = FastOutLinearInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "innerRingAlpha"
    )

    // --- Sequenced launch effect ---
    LaunchedEffect(true) {
        startAnimation = true
        delay(2400)
        ringExitAnimation = true   // rings + glow fade out over 300ms
        delay(320)                 // slight overlap before logo starts fading
        logoExitAnimation = true   // logo scales up + fades out over 420ms
        delay(440)
        onNavigateToNext()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D0D0D)),
        contentAlignment = Alignment.Center
    ) {

        // --- Outer expanding ring ---
        Box(
            modifier = Modifier
                .size(200.dp)
                .scale(outerRingScale)
                .alpha(outerRingAlpha * ringAlpha)
                .shadow(
                    elevation = 30.dp,
                    shape = CircleShape,
                    ambientColor = Color(0xFFE8003A).copy(alpha = 0.8f),
                    spotColor = Color(0xFFE8003A).copy(alpha = 0.8f)
                )
        )

        // --- Inner expanding ring ---
        Box(
            modifier = Modifier
                .size(200.dp)
                .scale(innerRingScale)
                .alpha(innerRingAlpha * ringAlpha)
                .shadow(
                    elevation = 20.dp,
                    shape = CircleShape,
                    ambientColor = Color(0xFFE8003A).copy(alpha = 0.6f),
                    spotColor = Color(0xFFE8003A).copy(alpha = 0.6f)
                )
        )

        // --- Logo container: glow shadow + circular background ---
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(200.dp)
                .scale(breatheScale)
                .shadow(
                    elevation = (28f * glowAlpha).dp,
                    shape = CircleShape,
                    ambientColor = Color(0xFFE8003A),
                    spotColor = Color(0xFFE8003A)
                )
                .background(Color(0xFF1A1A1A), shape = CircleShape)
        ) {
            Image(
                painter = painterResource(id = R.drawable.movie_review_icon),
                contentDescription = "App Logo",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(200.dp)
                    .scale(logoScale)
                    .alpha(logoAlpha)
                    .clip(CircleShape)
            )
        }
    }
}