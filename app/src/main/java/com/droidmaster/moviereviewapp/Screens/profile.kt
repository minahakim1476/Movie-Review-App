package com.droidmaster.moviereviewapp.Screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*

// ─── Colors ───────────────────────────────────────────────────────────────────
private val BgDark        = Color(0xFF0A0A0F)
private val BgCard        = Color(0xFF141418)
private val AccentRed     = Color(0xFFE53935)
private val TextPrimary   = Color(0xFFFFFFFF)
private val TextSecondary = Color(0xFF9E9E9E)
private val NavBg         = Color(0xFF101014)
private val DividerColor  = Color(0xFF1E1E26)

// Hoisted to avoid Brush allocation on every recomposition
private val AvatarRingGradient = Brush.sweepGradient(
    listOf(AccentRed, Color(0xFF880000), AccentRed)
)

// Hoisted stable nav items list — defined once, never recreated
private val NavItems = listOf(
    Icons.Outlined.Home           to "HOME",
    Icons.Outlined.GridView       to "EXPLORE",
    Icons.Outlined.FavoriteBorder to "WATCHLIST",
    Icons.Outlined.Person         to "PROFILE"
)

// Hoisted stable NavigationBarItem colors — all inputs are top-level constants
private val NavItemColors @Composable get() = NavigationBarItemDefaults.colors(
    selectedIconColor   = AccentRed,
    selectedTextColor   = AccentRed,
    unselectedIconColor = TextSecondary,
    unselectedTextColor = TextSecondary,
    indicatorColor      = Color.Transparent
)

// ─── Screen ───────────────────────────────────────────────────────────────────
@Composable
fun ProfileScreen(
    onSettings: () -> Unit     = {},
    onEditProfile: () -> Unit  = {},
    onWatchHistory: () -> Unit = {},
    onSettingsMenu: () -> Unit = {},
    onNavSelect: (Int) -> Unit = {}
) {
    var selectedNav by remember { mutableStateOf(3) }

    // Stable lambda references — prevents recomposition of consumers
    val stableOnSettings     = remember { onSettings }
    val stableOnEditProfile  = remember { onEditProfile }
    val stableOnWatchHistory = remember { onWatchHistory }
    val stableOnSettingsMenu = remember { onSettingsMenu }

    // Stable combined nav callback — avoids lambda allocation each recomposition
    val stableOnNavSelect = remember<(Int) -> Unit> {
        { index ->
            selectedNav = index
            onNavSelect(index)
        }
    }

    Scaffold(
        containerColor = BgDark,
        bottomBar = {
            ProfileBottomNavBar(
                selected = selectedNav,
                onSelect = stableOnNavSelect
            )
        }
    ) { innerPadding ->
        // Avoid recalculating bottom padding on every recomposition
        val bottomPadding = remember(innerPadding) {
            innerPadding.calculateBottomPadding()
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = bottomPadding)
                .verticalScroll(rememberScrollState())
                .background(BgDark)
        ) {
            // ── Top Bar ───────────────────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "PROFILE",
                    color = TextPrimary,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 2.sp,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = stableOnSettings) {
                    Icon(
                        imageVector = Icons.Outlined.Settings,
                        contentDescription = "Settings",
                        tint = TextPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ── Avatar + Info ─────────────────────────────────────────────
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(96.dp)
                        .clip(CircleShape)
                        .background(AvatarRingGradient) // uses hoisted constant
                        .padding(3.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape)
                            .background(Color(0xFF1A1A20)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Avatar",
                            tint = TextSecondary,
                            modifier = Modifier.size(48.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "ALEX MORGAN",
                    color = TextPrimary,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.5.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "alex.morgan@email.com",
                    color = TextSecondary,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.CalendarToday,
                        contentDescription = null,
                        tint = TextSecondary,
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = "Member since June 2023",
                        color = TextSecondary,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // ── Stats Cards ───────────────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                StatCard(
                    icon     = Icons.Outlined.FavoriteBorder,
                    iconTint = AccentRed,
                    count    = "12",
                    label    = "Watchlist",
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    icon     = Icons.Outlined.ChatBubbleOutline,
                    iconTint = AccentRed,
                    count    = "8",
                    label    = "Reviews",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // ── Menu Items ────────────────────────────────────────────────
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                MenuRow(label = "Edit Profile",  onClick = stableOnEditProfile)
                MenuRow(label = "Watch History", onClick = stableOnWatchHistory)
                MenuRow(label = "Settings",      onClick = stableOnSettingsMenu)
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

// ─── Stat Card ────────────────────────────────────────────────────────────────
@Composable
private fun StatCard(
    icon: ImageVector,
    iconTint: Color,
    count: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(BgCard)
            .padding(vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = iconTint,
            modifier = Modifier.size(22.dp)
        )
        Text(
            text = count,
            color = TextPrimary,
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold
        )
        Text(
            text = label,
            color = TextSecondary,
            fontSize = 12.sp
        )
    }
}

// ─── Menu Row ─────────────────────────────────────────────────────────────────
@Composable
private fun MenuRow(label: String, onClick: () -> Unit) {
    // Stable click lambda — prevents recomposition when parent recomposes
    val stableOnClick = remember { onClick }

    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(BgCard)
                .clickable { stableOnClick() }
                .padding(horizontal = 18.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                color = TextPrimary,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f)
            )
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = TextSecondary,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
    }
}

// ─── Bottom Navigation ────────────────────────────────────────────────────────
@Composable
private fun ProfileBottomNavBar(selected: Int, onSelect: (Int) -> Unit) {
    val navItemColors = NavItemColors

    NavigationBar(
        containerColor = NavBg,
        tonalElevation = 0.dp
    ) {
        // Uses hoisted NavItems list — no allocation on recomposition
        NavItems.forEachIndexed { index, (icon, label) ->
            val isSelected = selected == index

            // Per-item stable click lambda
            val onItemClick = remember(index) { { onSelect(index) } }

            NavigationBarItem(
                selected = isSelected,
                onClick  = onItemClick,
                icon = {
                    Icon(
                        imageVector = if (isSelected && index == 3)
                            Icons.Filled.Person else icon,
                        contentDescription = label,
                        modifier = Modifier.size(22.dp)
                    )
                },
                label = {
                    Text(
                        label,
                        fontSize = 9.sp,
                        letterSpacing = 0.5.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                colors = navItemColors
            )
        }
    }
}

// ─── Preview ──────────────────────────────────────────────────────────────────
@Preview(showBackground = true, backgroundColor = 0xFF0A0A0F, showSystemUi = true)
@Composable
fun ProfileScreenPreview() {
    MaterialTheme {
        ProfileScreen()
    }
}