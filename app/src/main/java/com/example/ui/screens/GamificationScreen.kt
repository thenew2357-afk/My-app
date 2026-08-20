package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Achievement
import com.example.model.CollectibleGift
import com.example.model.User
import com.example.ui.theme.*
import com.example.viewmodel.ChatBubbleStyle

@Composable
fun GamificationScreen(
    currentUser: User,
    catalogGifts: List<CollectibleGift>,
    achievements: List<Achievement>,
    bubbleStyle: ChatBubbleStyle,
    dynamicBackdrop: String,
    onBuySparks: (Int) -> Unit,
    onSelectBubbleStyle: (ChatBubbleStyle) -> Unit,
    onSelectBackdrop: (String) -> Unit,
    onOpenSendGift: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedSection by remember { mutableStateOf("ECONOMY") } // "ECONOMY", "PROGRESSION", "CUSTOMIZE"

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(PulseDarkBg)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(4.dp))

            // Sub-nav Pills
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val sections = listOf(
                    "ECONOMY" to "🎁 GIFTS & SPARKS",
                    "PROGRESSION" to "🏆 XP & BADGES",
                    "CUSTOMIZE" to "🎨 STUDIO"
                )
                sections.forEach { (key, label) ->
                    val isSelected = selectedSection == key
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) PulseLavender else PulseDarkCard,
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (isSelected) PulseLavender else PulseBorderSubtle
                        ),
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .clickable { selectedSection = key }
                            .testTag("gamification_tab_$key")
                    ) {
                        Text(
                            text = label,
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

        if (selectedSection == "ECONOMY") {
            // Sparks Balance Card & Refill Packs
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = PulseDarkElevated,
                    border = androidx.compose.foundation.BorderStroke(1.5.dp, PulseLavender),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    listOf(PulseActiveContainer.copy(alpha = 0.4f), PulseDarkSurface)
                                )
                            )
                            .padding(20.dp)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = "SPARKS BALANCE",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Black,
                                        letterSpacing = 1.sp,
                                        color = PulseLavender
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.Star,
                                            contentDescription = "Sparks",
                                            tint = PulseLavender,
                                            modifier = Modifier.size(26.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = "${currentUser.sparks}",
                                            fontSize = 32.sp,
                                            fontWeight = FontWeight.Black,
                                            color = TextPrimary
                                        )
                                    }
                                }

                                Button(
                                    onClick = { onBuySparks(500) },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = PulseLavender,
                                        contentColor = PulseLavenderDark
                                    ),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.testTag("refill_sparks_btn")
                                ) {
                                    Text(
                                        text = "+500 SPARKS",
                                        fontWeight = FontWeight.Black,
                                        fontSize = 11.sp,
                                        letterSpacing = 0.5.sp
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "Use Sparks to send celebratory collectible 3D gifts in chats and voice lounges.",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                color = TextSecondary
                            )
                        }
                    }
                }
            }

            // Collectibles Catalog Title
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "DIGITAL GIFTS SHOWCASE (${catalogGifts.size})",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.2.sp,
                        color = PulseLavender
                    )
                    Text(
                        text = "TRADEABLE",
                        fontSize = 11.sp,
                        color = PulsePinkAccent,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 0.8.sp
                    )
                }
            }

            // Catalog Gifts Cards
            items(catalogGifts) { gift ->
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = PulseDarkSurface,
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(gift.rarityColor).copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(PulseDarkCard)
                                .border(1.dp, Color(gift.rarityColor), RoundedCornerShape(16.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = gift.iconEmoji, fontSize = 28.sp)
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = gift.name,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 15.sp,
                                    color = TextPrimary
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = Color(gift.rarityColor).copy(alpha = 0.2f)
                                ) {
                                    Text(
                                        text = gift.rarity.uppercase(),
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Black,
                                        letterSpacing = 0.6.sp,
                                        color = Color(gift.rarityColor),
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = gift.description,
                                fontSize = 12.sp,
                                color = TextSecondary
                            )
                        }

                        // Spark price & gift action
                        Column(horizontalAlignment = Alignment.End) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Star, contentDescription = null, tint = PulseLavender, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(
                                    text = "${gift.sparkPrice}",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 14.sp,
                                    color = PulseLavender
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Button(
                                onClick = onOpenSendGift,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = PulseLavender,
                                    contentColor = PulseLavenderDark
                                ),
                                shape = RoundedCornerShape(10.dp),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = "GIFT",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = 0.5.sp
                                )
                            }
                        }
                    }
                }
            }
        } else if (selectedSection == "PROGRESSION") {
            // Level & XP Progress Card
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = PulseDarkElevated,
                    border = androidx.compose.foundation.BorderStroke(1.5.dp, PulseLavender),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    listOf(PulseActiveContainer.copy(alpha = 0.35f), PulseDarkSurface)
                                )
                            )
                            .padding(20.dp)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = "CURRENT REPUTATION",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Black,
                                        letterSpacing = 1.sp,
                                        color = PulseLavender
                                    )
                                    Text(
                                        text = "LEVEL ${currentUser.level} PIONEER",
                                        fontSize = 22.sp,
                                        fontWeight = FontWeight.Black,
                                        letterSpacing = 0.5.sp,
                                        color = TextPrimary
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = PulseActiveContainer
                                ) {
                                    Text(
                                        text = "⚡ +25% BOOST",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Black,
                                        letterSpacing = 0.5.sp,
                                        color = PulseLavender,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            LinearProgressIndicator(
                                progress = { currentUser.xp.toFloat() / currentUser.maxXp.toFloat() },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(4.dp)),
                                color = PulseLavender,
                                trackColor = PulseDarkCard
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "${currentUser.xp} XP",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextSecondary
                                )
                                Text(
                                    text = "${currentUser.maxXp - currentUser.xp} XP TO LVL ${currentUser.level + 1}",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = 0.5.sp,
                                    color = PulsePinkAccent
                                )
                            }
                        }
                    }
                }
            }

            // Milestone Achievements List
            item {
                Text(
                    text = "MILESTONE ACHIEVEMENTS & TROPHIES",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.2.sp,
                    color = PulseLavender
                )
            }

            items(achievements) { ach ->
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = if (ach.isUnlocked) PulseDarkElevated else PulseDarkCard,
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (ach.isUnlocked) PulseLavender else PulseBorderSubtle
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = ach.iconEmoji, fontSize = 28.sp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = ach.title,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Black,
                                    color = TextPrimary
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                if (ach.isUnlocked) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = "Unlocked",
                                        tint = PulseLavender,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                            Text(text = ach.description, fontSize = 12.sp, color = TextSecondary)
                            Spacer(modifier = Modifier.height(6.dp))
                            LinearProgressIndicator(
                                progress = { ach.progress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(4.dp)
                                    .clip(RoundedCornerShape(2.dp)),
                                color = if (ach.isUnlocked) PulsePinkAccent else PulseLavender,
                                trackColor = PulseDarkBg
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = PulseDarkBg
                        ) {
                            Text(
                                text = "+${ach.xpReward} XP",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 0.5.sp,
                                color = PulseLavender,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        } else if (selectedSection == "CUSTOMIZE") {
            // Chat Bubble Theme Selector
            item {
                Text(
                    text = "CHAT BUBBLE STYLING",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.2.sp,
                    color = PulseLavender
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    val bubbleOptions = listOf(
                        ChatBubbleStyle.TELEGRAM_GLASS to "GLASS",
                        ChatBubbleStyle.DISCORD_COMPACT to "COMPACT",
                        ChatBubbleStyle.CYBER_NEON to "NEON"
                    )
                    bubbleOptions.forEach { (style, name) ->
                        val isSelected = bubbleStyle == style
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (isSelected) PulseLavender else PulseDarkCard,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isSelected) PulseLavender else PulseBorderSubtle
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { onSelectBubbleStyle(style) }
                                .testTag("bubble_style_$name")
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = if (isSelected) "✓ $name" else name,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = 0.8.sp,
                                    color = if (isSelected) PulseLavenderDark else TextPrimary,
                                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }

            // Dynamic Backdrops
            item {
                Text(
                    text = "DYNAMIC CHAT WALLPAPER & BACKDROP",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.2.sp,
                    color = PulseLavender
                )
            }

            item {
                val backdrops = listOf("Cyber Deep Space", "Aurora Velvet", "Electric Indigo", "Obsidian Glass")
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(backdrops) { bd ->
                        val isSelected = dynamicBackdrop == bd
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (isSelected) PulseActiveContainer else PulseDarkCard,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isSelected) PulseLavender else PulseBorderSubtle
                            ),
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { onSelectBackdrop(bd) }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (isSelected) "🌌 ${bd.uppercase()} (ACTIVE)" else "🌌 ${bd.uppercase()}",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = 0.5.sp,
                                    color = if (isSelected) PulseLavender else TextSecondary
                                )
                            }
                        }
                    }
                }
            }

            // Avatar Frames Studio
            item {
                Text(
                    text = "ANIMATED AVATAR FRAMES",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.2.sp,
                    color = PulseLavender
                )
            }

            item {
                val frames = listOf("Cosmic Ring", "Neon Cyan Pulse", "Golden VIP Aura", "Matrix Cyber Glitch")
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    frames.forEach { frame ->
                        val isCurrent = currentUser.activeAvatarFrame == frame
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (isCurrent) PulseDarkElevated else PulseDarkCard,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isCurrent) PulseLavender else PulseBorderSubtle
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text("✨", fontSize = 18.sp)
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = frame.uppercase(),
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Black,
                                        letterSpacing = 0.5.sp,
                                        color = TextPrimary
                                    )
                                }
                                if (isCurrent) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = PulseLavender
                                    ) {
                                        Text(
                                            text = "EQUIPPED",
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Black,
                                            letterSpacing = 0.5.sp,
                                            color = PulseLavenderDark,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

