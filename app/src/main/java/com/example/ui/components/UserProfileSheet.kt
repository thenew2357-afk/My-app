package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.User
import com.example.model.UserStatus
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserProfileSheet(
    user: User?,
    onSendGift: (User) -> Unit,
    onStartDm: (User) -> Unit,
    onDismiss: () -> Unit
) {
    if (user == null) return

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = PulseDarkSurface,
        scrimColor = Color.Black.copy(alpha = 0.75f),
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 36.dp)
        ) {
            // User Header Banner Box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(
                        Brush.horizontalGradient(
                            listOf(Color(user.avatarBgColor), PulseActiveContainer, PulseDarkElevated)
                        )
                    )
            )

            // Overlapping Avatar & Status
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .offset(y = (-30).dp)
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(Color(user.avatarBgColor))
                            .border(3.dp, PulseDarkSurface, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = user.displayName.take(1),
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                            fontSize = 28.sp
                        )
                    }

                    // Online indicator badge
                    val statusColor = when (user.status) {
                        UserStatus.ONLINE -> PulseLavender
                        UserStatus.STREAMING -> PulsePinkAccent
                        UserStatus.IDLE -> StatusIdle
                        UserStatus.DND -> StatusDnd
                        UserStatus.OFFLINE -> StatusOffline
                    }
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(18.dp)
                            .clip(CircleShape)
                            .background(statusColor)
                            .border(2.dp, PulseDarkSurface, CircleShape)
                    )
                }

                // Action Buttons (Send Gift, DM)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { onSendGift(user) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PulseDarkElevated,
                            contentColor = PulseLavender
                        ),
                        border = androidx.compose.foundation.BorderStroke(1.dp, PulseBorderSubtle),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier.testTag("profile_gift_btn")
                    ) {
                        Text("🎁 GIFT", fontSize = 11.sp, fontWeight = FontWeight.Black, letterSpacing = 0.5.sp)
                    }

                    Button(
                        onClick = { onStartDm(user) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PulseLavender,
                            contentColor = PulseLavenderDark
                        ),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier.testTag("profile_dm_btn")
                    ) {
                        Text("💬 MESSAGE", fontSize = 11.sp, fontWeight = FontWeight.Black, letterSpacing = 0.5.sp)
                    }
                }
            }

            // User Names & Custom Status
            Column(modifier = Modifier.offset(y = (-16).dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = user.displayName,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black,
                        color = TextPrimary
                    )
                    if (user.isVerified) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Verified",
                            tint = PulseLavender,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Text(
                    text = user.username,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = PulseLavender
                )

                if (user.customStatus.isNotBlank()) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = PulseDarkCard,
                        border = androidx.compose.foundation.BorderStroke(1.dp, PulseBorderSubtle)
                    ) {
                        Text(
                            text = user.customStatus,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextPrimary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }

                if (user.bio.isNotBlank()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = user.bio,
                        fontSize = 12.sp,
                        color = TextSecondary,
                        lineHeight = 17.sp
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // XP & Level Bar
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = PulseDarkElevated,
                    border = androidx.compose.foundation.BorderStroke(1.dp, PulseBorderSubtle),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "LEVEL ${user.level} PIONEER",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 0.5.sp,
                                color = PulsePinkAccent
                            )
                            Text(
                                text = "${user.xp} / ${user.maxXp} XP",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextSecondary
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { user.xp.toFloat() / user.maxXp.toFloat() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = PulseLavender,
                            trackColor = PulseDarkCard
                        )
                    }
                }

                // Badges Row
                if (user.badges.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "BADGES & REPUTATION",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 0.8.sp,
                        color = TextMuted
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(user.badges) { badge ->
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = PulseDarkCard,
                                border = androidx.compose.foundation.BorderStroke(1.dp, PulseBorderSubtle)
                            ) {
                                Text(
                                    text = badge.uppercase(),
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = 0.5.sp,
                                    color = TextPrimary,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }

                // Collectible Gifts Showcase
                if (user.giftsReceived.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "COLLECTIBLE GIFTS DISPLAY CASE (${user.giftsReceived.size})",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 0.8.sp,
                        color = TextMuted
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(user.giftsReceived) { gift ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = PulseDarkElevated,
                                border = androidx.compose.foundation.BorderStroke(1.dp, PulseLavender.copy(alpha = 0.5f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(text = gift.iconEmoji, fontSize = 20.sp)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Column {
                                        Text(text = gift.name, fontSize = 11.sp, fontWeight = FontWeight.Black, color = TextPrimary)
                                        Text(text = "x${gift.count}", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = PulseLavender)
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

