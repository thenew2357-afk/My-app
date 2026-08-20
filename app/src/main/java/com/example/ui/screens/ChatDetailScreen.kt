package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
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
import com.example.model.ChatItem
import com.example.model.Message
import com.example.model.User
import com.example.ui.theme.*
import com.example.viewmodel.ChatBubbleStyle
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatDetailScreen(
    chat: ChatItem,
    messages: List<Message>,
    bubbleStyle: ChatBubbleStyle,
    onBack: () -> Unit,
    onSendMessage: (String) -> Unit,
    onSendVoiceNote: () -> Unit,
    onOpenGiftModal: () -> Unit,
    onAddReaction: (String, String) -> Unit,
    onInspectUser: (User) -> Unit,
    modifier: Modifier = Modifier
) {
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = PulseDarkBg,
        topBar = {
            Surface(
                color = PulseDarkSurface,
                tonalElevation = 4.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 8.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("chat_detail_back_btn")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = TextPrimary
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(Color(chat.avatarColor)),
                        contentAlignment = Alignment.Center
                    ) {
                        if (chat.isSecretChat) {
                            Icon(Icons.Default.Lock, contentDescription = null, tint = PulseLavender, modifier = Modifier.size(18.dp))
                        } else {
                            Text(
                                text = chat.name.take(1),
                                fontWeight = FontWeight.Black,
                                color = Color.White,
                                fontSize = 16.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = chat.name,
                                fontWeight = FontWeight.Black,
                                fontSize = 16.sp,
                                color = TextPrimary
                            )
                            if (chat.isSecretChat) {
                                Spacer(modifier = Modifier.width(6.dp))
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = PulseLavender.copy(alpha = 0.2f)
                                ) {
                                    Text(
                                        text = "E2EE",
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Black,
                                        letterSpacing = 0.5.sp,
                                        color = PulseLavender,
                                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                                    )
                                }
                            }
                        }
                        Text(
                            text = if (chat.isSecretChat) "Self-destruct timer: 60s" else if (chat.isBroadcastChannel) "${chat.subscriberCount} SUBSCRIBERS" else "ONLINE • SUB-20MS LATENCY",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp,
                            color = if (chat.isSecretChat) PulsePinkAccent else PulseLavender
                        )
                    }

                    // Send gift icon action
                    IconButton(
                        onClick = onOpenGiftModal,
                        modifier = Modifier.testTag("chat_detail_gift_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.CardGiftcard,
                            contentDescription = "Send Gift",
                            tint = PulseLavender
                        )
                    }
                }
            }
        },
        bottomBar = {
            Surface(
                color = PulseDarkSurface,
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding(),
                tonalElevation = 6.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Send Gift shortcut button
                    IconButton(
                        onClick = onOpenGiftModal,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Text("🎁", fontSize = 20.sp)
                    }

                    // Input Text Field
                    OutlinedTextField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        placeholder = {
                            Text(
                                text = if (chat.isSecretChat) "Send encrypted message..." else "Write a message...",
                                fontSize = 14.sp,
                                color = TextMuted
                            )
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PulseLavender,
                            unfocusedBorderColor = PulseBorderSubtle,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary,
                            focusedContainerColor = PulseDarkCard,
                            unfocusedContainerColor = PulseDarkCard
                        ),
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 46.dp)
                            .testTag("chat_input_field"),
                        maxLines = 4
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    if (inputText.isNotBlank()) {
                        // Send Text Button
                        IconButton(
                            onClick = {
                                onSendMessage(inputText)
                                inputText = ""
                            },
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(PulseLavender)
                                .testTag("chat_send_btn")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Send,
                                contentDescription = "Send",
                                tint = PulseLavenderDark,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    } else {
                        // Voice Note Record Button
                        IconButton(
                            onClick = onSendVoiceNote,
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(PulseDarkCard)
                                .border(1.5.dp, PulseLavender, CircleShape)
                                .testTag("chat_voice_note_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Mic,
                                contentDescription = "Record Voice Note",
                                tint = PulseLavender,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        }
    ) { padding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 14.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // E2EE Info banner if secret chat
            if (chat.isSecretChat) {
                item {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = PulseDarkElevated,
                        border = androidx.compose.foundation.BorderStroke(1.dp, PulseLavender.copy(alpha = 0.5f)),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "🔒 END-TO-END ENCRYPTED SESSION",
                                fontWeight = FontWeight.Black,
                                letterSpacing = 0.8.sp,
                                fontSize = 12.sp,
                                color = PulseLavender
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "Keys generated on-device via Signal Protocol. Ephemeral self-destruct active.",
                                fontSize = 11.sp,
                                color = TextSecondary,
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }
                    }
                }
            }

            items(messages, key = { it.id }) { msg ->
                val isMe = msg.isMe
                val bubbleCorner = when (bubbleStyle) {
                    ChatBubbleStyle.TELEGRAM_GLASS -> RoundedCornerShape(
                        topStart = 18.dp,
                        topEnd = 18.dp,
                        bottomStart = if (isMe) 18.dp else 4.dp,
                        bottomEnd = if (isMe) 4.dp else 18.dp
                    )
                    ChatBubbleStyle.DISCORD_COMPACT -> RoundedCornerShape(10.dp)
                    ChatBubbleStyle.CYBER_NEON -> RoundedCornerShape(20.dp)
                }

                val bubbleBg = when {
                    isMe -> PulseActiveContainer
                    msg.isEncrypted -> PulseDarkCard
                    else -> PulseDarkElevated
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (isMe) Arrangement.End else Arrangement.Start
                ) {
                    if (!isMe) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(Color(msg.sender.avatarBgColor))
                                .clickable { onInspectUser(msg.sender) },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = msg.sender.displayName.take(1),
                                color = Color.White,
                                fontWeight = FontWeight.Black,
                                fontSize = 13.sp
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                    }

                    Column(
                        horizontalAlignment = if (isMe) Alignment.End else Alignment.Start,
                        modifier = Modifier.widthIn(max = 280.dp)
                    ) {
                        Surface(
                            shape = bubbleCorner,
                            color = bubbleBg,
                            border = if (isMe) {
                                androidx.compose.foundation.BorderStroke(1.dp, PulseLavender.copy(alpha = 0.4f))
                            } else if (msg.isEncrypted) {
                                androidx.compose.foundation.BorderStroke(1.dp, PulseLavender.copy(alpha = 0.6f))
                            } else {
                                androidx.compose.foundation.BorderStroke(1.dp, PulseBorderSubtle)
                            }
                        ) {
                            Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)) {
                                if (!isMe) {
                                    Text(
                                        text = msg.sender.displayName,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Black,
                                        color = PulseLavender
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                }

                                // Collectible Gift Display in Message
                                msg.giftAttached?.let { gift ->
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = PulseDarkBg.copy(alpha = 0.5f),
                                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(gift.rarityColor)),
                                        modifier = Modifier.fillMaxWidth().padding(bottom = 6.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(8.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(gift.iconEmoji, fontSize = 28.sp)
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Column {
                                                Text(gift.name, fontSize = 12.sp, fontWeight = FontWeight.Black, color = TextPrimary)
                                                Text("Collectible Gift • ${gift.rarity.uppercase()}", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(gift.rarityColor))
                                            }
                                        }
                                    }
                                }

                                // Voice Note Waveform Player
                                msg.voiceNote?.let { vn ->
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(vertical = 4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.PlayArrow,
                                            contentDescription = "Play Voice Note",
                                            tint = if (isMe) PulseLavender else Color.White,
                                            modifier = Modifier.size(24.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Row(
                                            modifier = Modifier.weight(1f),
                                            horizontalArrangement = Arrangement.spacedBy(3.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            vn.waveAmplitudes.forEach { amp ->
                                                Box(
                                                    modifier = Modifier
                                                        .width(3.dp)
                                                        .height((amp * 28).dp.coerceAtLeast(6.dp))
                                                        .clip(RoundedCornerShape(1.5.dp))
                                                        .background(if (isMe) PulseLavender.copy(alpha = 0.9f) else Color.White.copy(alpha = 0.85f))
                                                )
                                            }
                                        }
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = "0:${vn.durationSeconds}",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = TextPrimary
                                        )
                                    }
                                }

                                // File Attachment Display
                                msg.fileAttachment?.let { file ->
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = PulseDarkBg.copy(alpha = 0.4f),
                                        modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(8.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.InsertDriveFile,
                                                contentDescription = "File",
                                                tint = PulseLavender,
                                                modifier = Modifier.size(22.dp)
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Column {
                                                Text(file.fileName, fontSize = 11.sp, fontWeight = FontWeight.Black, color = TextPrimary)
                                                Text(file.fileSizeFormatted, fontSize = 9.sp, color = TextSecondary)
                                            }
                                        }
                                    }
                                }

                                // Standard Text
                                if (msg.text.isNotBlank() && msg.voiceNote == null) {
                                    Text(
                                        text = msg.text,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = TextPrimary
                                    )
                                }

                                Spacer(modifier = Modifier.height(2.dp))

                                // Timestamp & Encrypted Tag
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.End,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    if (msg.destructTimerSeconds != null) {
                                        Icon(
                                            imageVector = Icons.Default.Timer,
                                            contentDescription = "Destruct Timer",
                                            tint = PulsePinkAccent,
                                            modifier = Modifier.size(11.dp)
                                        )
                                        Spacer(modifier = Modifier.width(2.dp))
                                    }
                                    Text(
                                        text = msg.timestamp,
                                        fontSize = 10.sp,
                                        color = TextSecondary
                                    )
                                }
                            }
                        }

                        // Reactions Bar
                        if (msg.reactions.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(3.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                modifier = Modifier.padding(horizontal = 4.dp)
                            ) {
                                msg.reactions.forEach { reaction ->
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = if (reaction.userReacted) PulseActiveContainer else PulseDarkCard,
                                        border = androidx.compose.foundation.BorderStroke(
                                            1.dp,
                                            if (reaction.userReacted) PulseLavender else PulseBorderSubtle
                                        ),
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(12.dp))
                                            .clickable { onAddReaction(msg.id, reaction.emoji) }
                                    ) {
                                        Text(
                                            text = "${reaction.emoji} ${reaction.count}",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (reaction.userReacted) PulseLavender else TextPrimary,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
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

