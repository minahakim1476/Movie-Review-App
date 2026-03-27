package com.droidmaster.moviereviewapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import coil3.compose.AsyncImage
import com.droidmaster.moviereviewapp.navigation.Routes
import kotlin.reflect.KClass

@Composable
fun BottomNavBar(navController: NavController) {
    val navBackStackEntry = navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry.value?.destination

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .padding(horizontal = 19.dp)
            .border(
                width = 1.dp,
                color = Color(0x0DFFFFFF),
                shape = RoundedCornerShape(9999.dp)
            )
            .clip(shape = RoundedCornerShape(9999.dp))
            .fillMaxWidth()
            .background(
                color = Color(0xCC3D0516),
                shape = RoundedCornerShape(9999.dp)
            )
            .shadow(
                elevation = 40.dp,
                spotColor = Color(0x4D000000),
            )
            .padding(13.dp)
    ) {
        val items = listOf(
            BottomNavItem("Home", "https://storage.googleapis.com/tagjs-prod.appspot.com/v1/DIsoRqs6MD/osoaukjr_expires_30_days.png", Routes.HomeScreen::class, Routes.HomeScreen),
            BottomNavItem("Explore", "https://storage.googleapis.com/tagjs-prod.appspot.com/v1/DIsoRqs6MD/ide62nzn_expires_30_days.png", Routes.SearchScreen::class, Routes.SearchScreen),
            BottomNavItem("Watchlist", "https://storage.googleapis.com/tagjs-prod.appspot.com/v1/DIsoRqs6MD/x9a6ghh9_expires_30_days.png", Routes.FavouriteScreen::class, Routes.FavouriteScreen),
            BottomNavItem("Profile", "https://storage.googleapis.com/tagjs-prod.appspot.com/v1/DIsoRqs6MD/yvmvvc9h_expires_30_days.png", Routes.ProfileScreen::class, Routes.ProfileScreen)
        )

        items.forEach { item ->
            val isSelected = currentDestination?.hierarchy?.any { it.hasRoute(item.routeClass) } == true
            
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clip(shape = RoundedCornerShape(16.dp))
                    .weight(1f)
                    .then(
                        if (isSelected) {
                            Modifier.background(
                                color = Color(0x33E9013A),
                                shape = RoundedCornerShape(16.dp)
                            )
                        } else Modifier
                    )
                    .clickable {
                        navController.navigate(item.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                    .padding(vertical = 8.dp)
            ) {
                AsyncImage(
                    model = item.iconUrl,
                    contentDescription = item.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .padding(bottom = 3.dp)
                        .width(if (item.title == "Home" || item.title == "Profile") 16.dp else 20.dp)
                        .height(if (item.title == "Home") 18.dp else if (item.title == "Profile") 16.dp else 20.dp)
                )
                Text(
                    text = item.title,
                    color = if (isSelected) Color(0xFFE9013A) else Color(0xFFFFFFFF),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
    }
}

data class BottomNavItem(
    val title: String,
    val iconUrl: String,
    val routeClass: KClass<*>,
    val route: Any
)
