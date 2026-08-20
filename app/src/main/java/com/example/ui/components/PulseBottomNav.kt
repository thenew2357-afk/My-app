package com.example.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import com.example.viewmodel.MainNavigationTab

@Composable
fun PulseBottomNav(
    currentTab: MainNavigationTab,
    onTabSelected: (MainNavigationTab) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(
        modifier = modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.navigationBars),
        containerColor = PulseDarkSurface,
        tonalElevation = 8.dp
    ) {
        // 1. Direct Chats (Telegram style)
        NavigationBarItem(
            selected = currentTab == MainNavigationTab.CHATS,
            onClick = { onTabSelected(MainNavigationTab.CHATS) },
            icon = {
                Icon(
                    imageVector = if (currentTab == MainNavigationTab.CHATS) Icons.Filled.ChatBubble else Icons.Outlined.ChatBubbleOutline,
                    contentDescription = "Chats"
                )
            },
            label = {
                Text(
                    text = "CHATS",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 0.5.sp
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = PulseLavenderDark,
                selectedTextColor = PulseLavender,
                indicatorColor = PulseLavender,
                unselectedIconColor = TextSecondary,
                unselectedTextColor = TextSecondary
            ),
            modifier = Modifier.testTag("nav_item_chats")
        )

        // 2. Community Servers (Discord style)
        NavigationBarItem(
            selected = currentTab == MainNavigationTab.SERVERS,
            onClick = { onTabSelected(MainNavigationTab.SERVERS) },
            icon = {
                Icon(
                    imageVector = if (currentTab == MainNavigationTab.SERVERS) Icons.Filled.Dns else Icons.Outlined.Dns,
                    contentDescription = "Servers"
                )
            },
            label = {
                Text(
                    text = "HUBS",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 0.5.sp
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = PulseLavenderDark,
                selectedTextColor = PulseLavender,
                indicatorColor = PulseLavender,
                unselectedIconColor = TextSecondary,
                unselectedTextColor = TextSecondary
            ),
            modifier = Modifier.testTag("nav_item_servers")
        )

        // 3. Discover & Global Search
        NavigationBarItem(
            selected = currentTab == MainNavigationTab.EXPLORE,
            onClick = { onTabSelected(MainNavigationTab.EXPLORE) },
            icon = {
                Icon(
                    imageVector = if (currentTab == MainNavigationTab.EXPLORE) Icons.Filled.Explore else Icons.Outlined.Explore,
                    contentDescription = "Explore"
                )
            },
            label = {
                Text(
                    text = "EXPLORE",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 0.5.sp
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = PulseLavenderDark,
                selectedTextColor = PulseLavender,
                indicatorColor = PulseLavender,
                unselectedIconColor = TextSecondary,
                unselectedTextColor = TextSecondary
            ),
            modifier = Modifier.testTag("nav_item_explore")
        )

        // 4. Perks, Economy, XP Leveling
        NavigationBarItem(
            selected = currentTab == MainNavigationTab.PERKS_SHOP,
            onClick = { onTabSelected(MainNavigationTab.PERKS_SHOP) },
            icon = {
                Icon(
                    imageVector = if (currentTab == MainNavigationTab.PERKS_SHOP) Icons.Filled.Stars else Icons.Outlined.Stars,
                    contentDescription = "Perks & Gifts"
                )
            },
            label = {
                Text(
                    text = "PERKS",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 0.5.sp
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = PulseLavenderDark,
                selectedTextColor = PulseLavender,
                indicatorColor = PulseLavender,
                unselectedIconColor = TextSecondary,
                unselectedTextColor = TextSecondary
            ),
            modifier = Modifier.testTag("nav_item_perks")
        )

        // 5. PRD & Tech Spec Viewer
        NavigationBarItem(
            selected = currentTab == MainNavigationTab.PRD_SPEC,
            onClick = { onTabSelected(MainNavigationTab.PRD_SPEC) },
            icon = {
                Icon(
                    imageVector = if (currentTab == MainNavigationTab.PRD_SPEC) Icons.Filled.Article else Icons.Outlined.Article,
                    contentDescription = "PRD Spec"
                )
            },
            label = {
                Text(
                    text = "SPEC",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 0.5.sp
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = PulseLavenderDark,
                selectedTextColor = PulseLavender,
                indicatorColor = PulseLavender,
                unselectedIconColor = TextSecondary,
                unselectedTextColor = TextSecondary
            ),
            modifier = Modifier.testTag("nav_item_prd")
        )
    }
}

