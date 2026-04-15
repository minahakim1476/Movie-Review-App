package com.droidmaster.moviereviewapp.features.moviedetails.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.IntSize
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.droidmaster.moviereviewapp.ui.theme.BackgroundDark
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DisplayImages(
    imagePaths: List<String>,
    initialIndex: Int,
    navController: NavController
) {
    val pagerState = rememberPagerState(
        initialPage = initialIndex
    ) { imagePaths.size }

    // 👇 نستخدمه للتحكم في swipe
    var currentScale by remember { mutableFloatStateOf(1f) }

    BackHandler() {
        navController.popBackStack()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = BackgroundDark,
        topBar = {
            TopAppBar(
                title = {},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                ),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = null,
                            tint = Color.White
                        )
                    }
                }
            )
        }
    ) { paddingValues ->

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),

            // 👇 الحل الأساسي
            userScrollEnabled = currentScale == 1f

        ) { pageIndex ->

            ZoomableImage(
                imagePath = imagePaths[pageIndex],
                onScaleChange = { scale ->
                    currentScale = scale
                }
            )
        }
    }
}

@Composable
fun ZoomableImage(
    imagePath: String,
    onScaleChange: (Float) -> Unit
) {
    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }
    var size by remember { mutableStateOf(IntSize.Zero) }

    val scope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .clipToBounds()
            .onSizeChanged { size = it }
            .pointerInput(Unit) {
                awaitPointerEventScope {
                    while (true) {
                        val event = awaitPointerEvent()

                        // 👇 لو فيه أكتر من إصبع → نفعل الزوم
                        if (event.changes.size > 1) {
                            scope.launch {
                                detectTransformGestures { _, pan, zoom, _ ->

                                    val newScale = (scale * zoom).coerceIn(1f, 5f)

// 👇 لو قريب من 1 نخليه 1 بالظبط
                                    scale = if (newScale < 1.01f) 1f else newScale

                                    onScaleChange(scale)

                                    if (scale > 1f) {
                                        val extraWidth = (size.width * scale - size.width) / 2
                                        val extraHeight = (size.height * scale - size.height) / 2

                                        val x = (offset.x + pan.x).coerceIn(-extraWidth, extraWidth)
                                        val y = (offset.y + pan.y).coerceIn(-extraHeight, extraHeight)

                                        offset = Offset(x, y)
                                    } else {
                                        offset = Offset.Zero
                                    }
                                }
                            }

                        }
                    }
                }
            },
        contentAlignment = Alignment.Center
    ) {
        AsyncImage(
            model = "https://image.tmdb.org/t/p/original$imagePath",
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer(
                    scaleX = scale,
                    scaleY = scale,
                    translationX = offset.x,
                    translationY = offset.y
                )
        )
    }
}