package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import com.example.model.ChannelType
import com.example.model.Server
import com.example.model.ServerChannel
import com.example.ui.theme.*

@Composable
fun ServersScreen(
    servers: List<Server>,
    selectedServerId: String,
    selectedChannelId: String,
    onSelectServer: (String) -> Unit,
    onSelectChannel: (ServerChannel) -> Unit,
    onExploreClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val currentServer = servers.find { it.id == selectedServerId } ?: servers.first()

    Row(modifier = modifier.fillMaxSize()) {
        // Left Vertical Server Rail (Discord Style)
        Column(
            modifier = Modifier
                .width(76.dp)
                .fillMaxHeight()
                .background(PulseDarkBg)
                .padding(vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Home / Direct Messages icon
            Surface(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onSelectServer(servers.first().id) }
                    .testTag("server_rail_home"),
                shape = RoundedCornerShape(16.dp),
                color = PulseLavender
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.AllInclusive,
                        contentDescription = "Pulse Nexus",
                        tint = PulseLavenderDark,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }

            HorizontalDivider(
                modifier = Modifier
                    .width(36.dp)
                    .padding(vertical = 4.dp),
                thickness = 2.dp,
                color = PulseBorderSubtle
            )

            // Server Icons
            servers.forEach { server ->
                val isSelected = server.id == selectedServerId
                val shape = if (isSelected) RoundedCornerShape(16.dp) else CircleShape

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Active Pill indicator on the edge
                    Box(
                        modifier = Modifier
                            .width(4.dp)
                            .height(if (isSelected) 36.dp else 0.dp)
                            .clip(RoundedCornerShape(topEnd = 4.dp, bottomEnd = 4.dp))
                            .background(if (isSelected) PulseLavender else Color.Transparent)
                    )

                    Spacer(modifier = Modifier.width(4.dp))

                    Surface(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(shape)
                            .clickable { onSelectServer(server.id) }
                            .testTag("server_icon_${server.id}"),
                        shape = shape,
                        color = Color(server.iconColor),
                        border = if (isSelected) androidx.compose.foundation.BorderStroke(2.5.dp, PulseLavender) else null
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = server.acronym,
                                fontWeight = FontWeight.Black,
                                color = Color.White,
                                fontSize = 16.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Add / Explore New Server Button
            Surface(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .clickable { onExploreClick() }
                    .testTag("server_rail_explore"),
                shape = CircleShape,
                color = PulseDarkCard,
                border = androidx.compose.foundation.BorderStroke(1.5.dp, PulseLavender)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Explore,
                        contentDescription = "Explore",
                        tint = PulseLavender,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }

        // Right Pane: Server Header & Categorized Channel Tree
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .background(PulseDarkSurface)
        ) {
            // Server Header Banner & Info
            Surface(
                color = PulseDarkElevated,
                modifier = Modifier.fillMaxWidth(),
                tonalElevation = 2.dp
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = currentServer.name,
                                fontWeight = FontWeight.Black,
                                fontSize = 18.sp,
                                letterSpacing = 0.25.sp,
                                color = TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            if (currentServer.isVerified) {
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.Default.Verified,
                                    contentDescription = "Verified Server",
                                    tint = PulseLavender,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "Server Settings",
                            tint = TextSecondary
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${currentServer.memberCount} MEMBERS • ${currentServer.onlineCount} ONLINE",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 0.8.sp,
                        color = PulsePinkAccent
                    )
                }
            }

            // Channel Category Tree
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(currentServer.categories, key = { it.id }) { category ->
                    Column {
                        // Category Title Header
                        Text(
                            text = category.name.uppercase(),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 1.sp,
                            color = PulseLavender,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                        )

                        // Channels in Category
                        category.channels.forEach { channel ->
                            val isSelected = channel.id == selectedChannelId
                            val isVoiceOrStage = channel.type == ChannelType.VOICE || channel.type == ChannelType.STAGE

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (isSelected) PulseActiveContainer else Color.Transparent,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable { onSelectChannel(channel) }
                                    .testTag("channel_item_${channel.id}")
                            ) {
                                Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        // Channel Type Icon
                                        val icon = when (channel.type) {
                                            ChannelType.TEXT -> Icons.Default.Tag
                                            ChannelType.VOICE -> Icons.Default.VolumeUp
                                            ChannelType.ANNOUNCEMENT -> Icons.Default.Campaign
                                            ChannelType.FORUM -> Icons.Default.Forum
                                            ChannelType.STAGE -> Icons.Default.TheaterComedy
                                            ChannelType.SECRET_ENCRYPTED -> Icons.Default.Lock
                                        }

                                        val iconTint = when (channel.type) {
                                            ChannelType.VOICE -> PulsePinkAccent
                                            ChannelType.STAGE -> PulseLavender
                                            ChannelType.ANNOUNCEMENT -> PulseLavender
                                            else -> if (isSelected) PulseLavender else TextSecondary
                                        }

                                        Icon(
                                            imageVector = icon,
                                            contentDescription = null,
                                            tint = iconTint,
                                            modifier = Modifier.size(18.dp)
                                        )

                                        Spacer(modifier = Modifier.width(10.dp))

                                        Text(
                                            text = channel.name,
                                            fontSize = 14.sp,
                                            fontWeight = if (isSelected) FontWeight.Black else FontWeight.Bold,
                                            color = if (isSelected) TextPrimary else TextSecondary,
                                            modifier = Modifier.weight(1f),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )

                                        if (isVoiceOrStage && channel.activeVoiceUsers.isNotEmpty()) {
                                            Surface(
                                                shape = RoundedCornerShape(12.dp),
                                                color = PulseLavender.copy(alpha = 0.2f),
                                                border = androidx.compose.foundation.BorderStroke(1.dp, PulseLavender)
                                            ) {
                                                Text(
                                                    text = "${channel.activeVoiceUsers.size} LIVE",
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Black,
                                                    letterSpacing = 0.5.sp,
                                                    color = PulseLavender,
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                                )
                                            }
                                        }
                                    }

                                    // Render active voice participants inside the channel tree
                                    if (channel.activeVoiceUsers.isNotEmpty()) {
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Column(
                                            modifier = Modifier.padding(start = 28.dp),
                                            verticalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            channel.activeVoiceUsers.forEach { user ->
                                                Row(verticalAlignment = Alignment.CenterVertically) {
                                                    Box(
                                                        modifier = Modifier
                                                            .size(18.dp)
                                                            .clip(CircleShape)
                                                            .background(Color(user.avatarBgColor)),
                                                        contentAlignment = Alignment.Center
                                                    ) {
                                                        Text(
                                                            text = user.displayName.take(1),
                                                            fontSize = 9.sp,
                                                            fontWeight = FontWeight.Black,
                                                            color = Color.White
                                                        )
                                                    }
                                                    Spacer(modifier = Modifier.width(8.dp))
                                                    Text(
                                                        text = user.displayName,
                                                        fontSize = 12.sp,
                                                        fontWeight = FontWeight.SemiBold,
                                                        color = TextSecondary
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

