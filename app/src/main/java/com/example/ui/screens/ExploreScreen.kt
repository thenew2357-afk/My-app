package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.SearchFilter
import com.example.model.Server
import com.example.ui.theme.*

@Composable
fun ExploreScreen(
    servers: List<Server>,
    searchFilter: SearchFilter,
    onSearchChange: (String) -> Unit,
    onCategoryFilter: (String) -> Unit,
    onJoinServer: (Server) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTopic by remember { mutableStateOf("ALL") }

    val trendingTopics = listOf("ALL", "💻 TECH & AI", "⚡ CRYPTO", "🎮 GAMING", "🎧 MUSIC", "🎨 DESIGN")

    val filteredServers = remember(searchFilter.query, selectedTopic, servers) {
        servers.filter { server ->
            val matchQuery = searchFilter.query.isBlank() ||
                    server.name.contains(searchFilter.query, ignoreCase = true) ||
                    server.description.contains(searchFilter.query, ignoreCase = true)

            val matchTopic = when (selectedTopic) {
                "💻 TECH & AI" -> server.name.contains("Nexus", ignoreCase = true) || server.description.contains("developer", ignoreCase = true)
                "⚡ CRYPTO" -> server.name.contains("Decentralized", ignoreCase = true) || server.description.contains("Web3", ignoreCase = true)
                "🎮 GAMING" -> server.name.contains("CyberForge", ignoreCase = true) || server.description.contains("gaming", ignoreCase = true)
                else -> true
            }
            matchQuery && matchTopic
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(PulseDarkBg)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(6.dp))

            // Search Bar
            OutlinedTextField(
                value = searchFilter.query,
                onValueChange = onSearchChange,
                placeholder = {
                    Text("Search servers, @handles, broadcast channels...", fontSize = 13.sp, color = TextMuted)
                },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = "Search", tint = PulseLavender)
                },
                trailingIcon = {
                    if (searchFilter.query.isNotBlank()) {
                        IconButton(onClick = { onSearchChange("") }) {
                            Icon(Icons.Default.Close, contentDescription = "Clear", tint = TextSecondary)
                        }
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = PulseLavender,
                    unfocusedBorderColor = PulseBorderSubtle,
                    focusedContainerColor = PulseDarkCard,
                    unfocusedContainerColor = PulseDarkCard,
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary
                ),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("explore_search_input")
            )
        }

        // Category Filter Chips
        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 4.dp)
            ) {
                items(trendingTopics) { topic ->
                    val isSelected = selectedTopic == topic
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) PulseLavender else PulseDarkElevated,
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (isSelected) PulseLavender else PulseBorderSubtle
                        ),
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .clickable { selectedTopic = topic }
                    ) {
                        Text(
                            text = topic,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 0.6.sp,
                            color = if (isSelected) PulseLavenderDark else TextSecondary,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }

        // Hero Discovery Banner
        item {
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = PulseDarkElevated,
                border = androidx.compose.foundation.BorderStroke(1.dp, PulseBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                listOf(PulseActiveContainer.copy(alpha = 0.5f), PulseDarkContainer, PulseDarkSurface)
                            )
                        )
                        .padding(20.dp)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🌐", fontSize = 24.sp)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "GLOBAL MATRIX",
                                fontWeight = FontWeight.Black,
                                fontSize = 18.sp,
                                letterSpacing = 1.sp,
                                color = TextPrimary
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Discover high-concurrency developer hubs, real-time crypto alphas, and decentralized broadcast channels verified on-chain.",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextSecondary,
                            lineHeight = 18.sp
                        )
                    }
                }
            }
        }

        // Section Title: Featured Community Hubs
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "FEATURED HUBS (${filteredServers.size})",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.2.sp,
                    color = PulseLavender
                )
                Text(
                    text = "TOP VERIFIED",
                    fontSize = 11.sp,
                    color = PulsePinkAccent,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 0.8.sp
                )
            }
        }

        // Server Cards List
        items(filteredServers, key = { it.id }) { server ->
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = PulseDarkSurface,
                border = androidx.compose.foundation.BorderStroke(1.dp, PulseBorderSubtle),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        // Server Icon
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color(server.iconColor)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = server.acronym,
                                fontWeight = FontWeight.Black,
                                color = Color.White,
                                fontSize = 17.sp
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = server.name,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 16.sp,
                                    color = TextPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                if (server.isVerified) {
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = "Verified",
                                        tint = PulseLavender,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                            Text(
                                text = "${server.memberCount} MEMBERS • ${server.onlineCount} ONLINE",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 0.5.sp,
                                color = PulsePinkAccent
                            )
                        }

                        // Join / Enter Button
                        Button(
                            onClick = { onJoinServer(server) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = PulseLavender,
                                contentColor = PulseLavenderDark
                            ),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                            modifier = Modifier.testTag("join_server_${server.id}")
                        ) {
                            Text(
                                text = "JOIN",
                                fontWeight = FontWeight.Black,
                                fontSize = 11.sp,
                                letterSpacing = 0.5.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = server.description,
                        fontSize = 13.sp,
                        color = TextSecondary,
                        lineHeight = 17.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Channel preview tags
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        server.categories.firstOrNull()?.channels?.take(3)?.forEach { channel ->
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = PulseDarkCard,
                                border = androidx.compose.foundation.BorderStroke(1.dp, PulseBorderSubtle)
                            ) {
                                Text(
                                    text = "#${channel.name.uppercase()}",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 0.5.sp,
                                    color = TextSecondary,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

