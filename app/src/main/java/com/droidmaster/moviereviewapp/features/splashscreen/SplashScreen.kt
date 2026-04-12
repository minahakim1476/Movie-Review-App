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
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import com.droidmaster.moviereviewapp.R

@Composable
fun SplashScreen(
    onNavigateToNext: () -> Unit
) {

    var startAnimation by remember { mutableStateOf(false) }

    // Fade
    val alphaAnim = animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(1200),
        label = ""
    )

    // Pulse Animation (تكبير وتصغير مستمر)
    val infiniteTransition = rememberInfiniteTransition(label = "")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(800),
            repeatMode = RepeatMode.Reverse
        ),
        label = ""
    )

    LaunchedEffect(true) {
        startAnimation = true
        delay(2200)
        onNavigateToNext()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D0D0D)),
        contentAlignment = Alignment.Center
    ) {

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(200.dp)

                .shadow(
                    elevation = 25.dp,
                    shape = CircleShape,
                    ambientColor = Color(0xFFE8003A),
                    spotColor = Color(0xFFE8003A)
                )
        ) {

            Image(
                painter = painterResource(id = R.drawable.cinebrainlogo1),
                contentDescription = "App Logo",
                modifier = Modifier
                    .size(180.dp)
                    .alpha(alphaAnim.value)
                    .scale(pulseScale)
                    .background(Color.Transparent, shape = CircleShape)
            )
        }
    }
}