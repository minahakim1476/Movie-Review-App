package com.droidmaster.moviereviewapp.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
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

    val items = listOf(
        BottomNavItem("Home", "https://storage.googleapis.com/tagjs-prod.appspot.com/v1/DIsoRqs6MD/osoaukjr_expires_30_days.png", Routes.HomeScreen::class, Routes.HomeScreen),
        BottomNavItem("Explore", "https://storage.googleapis.com/tagjs-prod.appspot.com/v1/DIsoRqs6MD/ide62nzn_expires_30_days.png", Routes.SearchScreen::class, Routes.SearchScreen),
        BottomNavItem("Watchlist", "https://storage.googleapis.com/tagjs-prod.appspot.com/v1/DIsoRqs6MD/x9a6ghh9_expires_30_days.png", Routes.FavouriteScreen::class, Routes.FavouriteScreen),
        BottomNavItem("Profile", "https://storage.googleapis.com/tagjs-prod.appspot.com/v1/DIsoRqs6MD/yvmvvc9h_expires_30_days.png", Routes.ProfileScreen::class, Routes.ProfileScreen)
    )

    // Floating wrapper: Transparent container, allows background content to show through
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(bottom = 16.dp), // Height from the bottom edge
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier
                .fillMaxWidth(0.9f) // Pill width
                .height(64.dp)
                .shadow(
                    elevation = 0.dp, // Removed shadow for complete transparency
                    shape = RoundedCornerShape(32.dp)
                )
                .clip(RoundedCornerShape(32.dp))
                .background(
                    color = Color(0x991A1A1A) // Glass effect: semi-transparent (~60% alpha)
                )
                .border(
                    width = 1.dp,
                    color = Color.White.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(32.dp)
                )
                .padding(horizontal = 8.dp)
        ) {
            items.forEach { item ->
                // You already correctly calculate if this tab is active right here:
                val isSelected = currentDestination?.hierarchy?.any { it.hasRoute(item.routeClass) } == true

                NavBarItem(
                    item = item,
                    isSelected = isSelected,
                    onClick = {
                        // FIX: Just check if it's NOT selected!
                        if (!isSelected) {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun NavBarItem(
    item: BottomNavItem,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    
    // Smooth selection animations
    val animatedScale by animateFloatAsState(
        targetValue = if (isSelected) 1.15f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow)
    )
    
    val iconAlpha by animateFloatAsState(if (isSelected) 1f else 0.5f)
    val selectionColor by animateColorAsState(if (isSelected) Color(0xFFE9013A) else Color.White.copy(alpha = 0.6f))

    // Subtle highlight for selected item
    val highlightAlpha by animateFloatAsState(if (isSelected) 0.12f else 0f)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFFE9013A).copy(alpha = highlightAlpha))
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 14.dp, vertical = 6.dp)
            .scale(animatedScale)
    ) {
        AsyncImage(
            model = item.iconUrl,
            contentDescription = item.title,
            contentScale = ContentScale.Fit,
            colorFilter = ColorFilter.tint(selectionColor),
            modifier = Modifier
                .size(if (item.title == "Home" || item.title == "Profile") 18.dp else 22.dp)
                .graphicsLayer(alpha = iconAlpha)
        )
        
        Text(
            text = item.title,
            color = selectionColor,
            fontSize = 9.sp,
            fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Medium,
            modifier = Modifier.padding(top = 2.dp),
            maxLines = 1
        )
    }
}

data class BottomNavItem(
    val title: String,
    val iconUrl: String,
    val routeClass: KClass<*>,
    val route: Any
)
