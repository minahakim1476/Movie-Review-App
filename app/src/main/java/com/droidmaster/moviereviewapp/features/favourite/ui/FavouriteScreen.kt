package com.droidmaster.moviereviewapp.features.favourite.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.droidmaster.moviereviewapp.ui.components.BottomNavBar
import com.droidmaster.moviereviewapp.ui.theme.BackgroundDark
import com.droidmaster.moviereviewapp.ui.theme.TextPrimary

@Composable
fun FavouriteScreen(navController: NavController, modifier: Modifier = Modifier) {
    Scaffold(
        bottomBar = {
            BottomNavBar(navController = navController)
        },
        containerColor = BackgroundDark
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(BackgroundDark),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Watchlist Screen", color = TextPrimary, fontSize = 20.sp)
        }
    }
}
