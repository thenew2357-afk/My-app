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
import androidx.compose.material.icons.outlined.*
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
import com.example.data.PulseMockData
import com.example.model.ChatItem
import com.example.model.UserStatus
import com.example.ui.theme.*

@Composable
fun ChatsScreen(
    chats: List<ChatItem>,
    onSelectChat: (String) -> Unit,
    onNewSecretChat: () -> Unit,
    onNewBroadcastChannel: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedFilter by remember { mutableStateOf("ALL") } // "ALL", "DMS", "CHANNELS", "SECRET"

    val filteredChats = remember(selectedFilter, chats) {
        when (selectedFilter) {
            "DMS" -> chats.filter { !it.isBroadcastChannel && !it.isSecretChat }
            "CHANNELS" -> chats.filter { it.isBroadcastChannel }
            "SECRET" -> chats.filter { it.isSecretChat }
            else -> chats
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = PulseDarkBg,
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNewSecretChat,
                containerColor = PulseLavender,
                contentColor = PulseLavenderDark,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.testTag("fab_new_chat")
            ) {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = "New Secret Chat"
                )
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Stories / Active Circles Bar
            item {
                Column(modifier = Modifier.padding(vertical = 12.dp)) {
                    Text(
                        text = "LIVE AUDIO & STORIES",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.2.sp,
                        color = PulseLavender,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        item {
                            // My Story / Broadcast prompt
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.clickable { onNewBroadcastChannel() }
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(58.dp)
                                        .clip(CircleShape)
                                        .background(PulseDarkElevated)
                                        .border(2.dp, PulseLavender, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = "Add Story",
                                        tint = PulseLavender
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "NEW POST",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = 0.5.sp,
                                    color = TextSecondary
                                )
                            }
                        }

                        items(listOf(PulseMockData.friendUser1, PulseMockData.friendUser2, PulseMockData.friendUser3)) { user ->
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.clickable { onSelectChat("chat_elena") }
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(58.dp)
                                        .clip(CircleShape)
                                        .background(
                                            Brush.sweepGradient(
                                                listOf(PulseLavender, PulsePinkAccent, PulseActiveContainer, PulseLavender)
                                            )
                                        )
                                        .padding(2.5.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .clip(CircleShape)
                                            .background(Color(user.avatarBgColor)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = user.displayName.take(1),
                                            fontWeight = FontWeight.Black,
                                            color = Color.White,
                                            fontSize = 18.sp
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = user.displayName.split(" ").first().uppercase(),
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }

            // Chat Filters Segmented Bar
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val filters = listOf(
                        "ALL" to "ALL CHATS",
                        "DMS" to "DIRECT",
                        "CHANNELS" to "BROADCASTS",
                        "SECRET" to "🔒 SECRET"
                    )
                    filters.forEach { (key, label) ->
                        val isSelected = selectedFilter == key
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = if (isSelected) PulseLavender else PulseDarkCard,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isSelected) PulseLavender else PulseBorderSubtle
                            ),
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .clickable { selectedFilter = key }
                                .testTag("filter_tab_$key")
                        ) {
                            Text(
                                text = label,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 0.5.sp,
                                color = if (isSelected) PulseLavenderDark else TextSecondary,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                            )
                        }
                    }
                }
            }

            // Chats List
            items(filteredChats, key = { it.id }) { chat ->
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelectChat(chat.id) }
                        .testTag("chat_row_${chat.id}"),
                    color = Color.Transparent
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Avatar
                        Box {
                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (chat.isBroadcastChannel) Brush.linearGradient(listOf(PulseLavender, PulseActiveContainer))
                                        else Brush.linearGradient(listOf(Color(chat.avatarColor), PulseDarkElevated))
                                    )
                                    .border(1.5.dp, PulseBorderSubtle, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                if (chat.isBroadcastChannel) {
                                    Icon(
                                        imageVector = Icons.Default.Campaign,
                                        contentDescription = "Channel",
                                        tint = PulseLavenderDark,
                                        modifier = Modifier.size(24.dp)
                                    )
                                } else if (chat.isSecretChat) {
                                    Icon(
                                        imageVector = Icons.Default.Lock,
                                        contentDescription = "Secret",
                                        tint = PulsePinkAccent,
                                        modifier = Modifier.size(22.dp)
                                    )
                                } else {
                                    Text(
                                        text = chat.name.take(1),
                                        fontWeight = FontWeight.Black,
                                        color = Color.White,
                                        fontSize = 18.sp
                                    )
                                }
                            }

                            if (!chat.isBroadcastChannel) {
                                val statusColor = when (chat.userStatus) {
                                    UserStatus.ONLINE -> StatusOnline
                                    UserStatus.STREAMING -> StatusStreaming
                                    UserStatus.IDLE -> StatusIdle
                                    UserStatus.DND -> StatusDnd
                                    UserStatus.OFFLINE -> StatusOffline
                                }
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.BottomEnd)
                                        .size(14.dp)
                                        .clip(CircleShape)
                                        .background(statusColor)
                                        .border(2.dp, PulseDarkBg, CircleShape)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        // Text Info
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.weight(1f, fill = false)
                                ) {
                                    if (chat.isPinned) {
                                        Icon(
                                            imageVector = Icons.Default.PushPin,
                                            contentDescription = "Pinned",
                                            tint = PulseLavender,
                                            modifier = Modifier.size(13.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                    }
                                    Text(
                                        text = chat.name,
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 15.sp,
                                        color = TextPrimary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }

                                Text(
                                    text = chat.timestamp,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (chat.unreadCount > 0) PulseLavender else TextMuted
                                )
                            }

                            Spacer(modifier = Modifier.height(3.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (chat.isBroadcastChannel) "${chat.subscriberCount} subscribers • ${chat.lastMessage}" else chat.lastMessage,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = TextSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )

                                if (chat.unreadCount > 0) {
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Box(
                                        modifier = Modifier
                                            .clip(CircleShape)
                                            .background(PulseLavender)
                                            .padding(horizontal = 8.dp, vertical = 2.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "${chat.unreadCount}",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Black,
                                            color = PulseLavenderDark
                                        )
                                    }
                                }
                            }
                        }
                    }
                    HorizontalDivider(
                        modifier = Modifier.padding(start = 78.dp, end = 16.dp),
                        thickness = 0.5.dp,
                        color = PulseBorderSubtle
                    )
                }
            }
        }
    }
}

