package com.droidmaster.moviereviewapp.features.favourite.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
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
        // Ignored bottom paddingValues.calculateBottomPadding() to let content bleed behind floating navbar
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = paddingValues.calculateTopPadding())
                .background(BackgroundDark),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Text(text = "Watchlist Screen", color = TextPrimary, fontSize = 20.sp)
                // Spacer at bottom so content isn't permanently blocked by the floating navbar
                Spacer(modifier = Modifier.height(100.dp))
            }
        }
    }
}
