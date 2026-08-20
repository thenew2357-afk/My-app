package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.VoiceSessionState
import com.example.ui.theme.*

@Composable
fun VoiceLoungeOverlay(
    voiceSession: VoiceSessionState,
    onToggleMute: () -> Unit,
    onToggleDeafen: () -> Unit,
    onToggleRaiseHand: () -> Unit,
    onDisconnect: () -> Unit,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = voiceSession.isConnected,
        enter = slideInVertically(initialOffsetY = { it }),
        exit = slideOutVertically(targetOffsetY = { it }),
        modifier = modifier
    ) {
        val infiniteTransition = rememberInfiniteTransition(label = "pulse_audio")
        val pulseBorderAlpha by infiniteTransition.animateFloat(
            initialValue = 0.4f,
            targetValue = 1.0f,
            animationSpec = infiniteRepeatable(
                animation = tween(800, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "pulse_alpha"
        )

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 6.dp),
            shape = RoundedCornerShape(22.dp),
            color = PulseDarkElevated,
            border = androidx.compose.foundation.BorderStroke(
                1.5.dp,
                if (voiceSession.isStage) PulsePinkAccent else PulseLavender.copy(alpha = pulseBorderAlpha)
            ),
            tonalElevation = 8.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp)
            ) {
                // Header Row: Channel Info & Ping
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(PulseLavender)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = if (voiceSession.isStage) "🎭 STAGE: " else "🔊 VOICE: ",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 11.sp,
                                    letterSpacing = 0.5.sp,
                                    color = if (voiceSession.isStage) PulsePinkAccent else PulseLavender
                                )
                                Text(
                                    text = voiceSession.channelName.uppercase(),
                                    fontWeight = FontWeight.Black,
                                    fontSize = 14.sp,
                                    color = TextPrimary
                                )
                            }
                            Text(
                                text = "${voiceSession.serverName.uppercase()} • ${voiceSession.pingMs}MS RTC EDGE",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextSecondary
                            )
                        }
                    }

                    // Disconnect Call Button
                    IconButton(
                        onClick = onDisconnect,
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(PulsePinkAccent)
                            .testTag("voice_disconnect_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.CallEnd,
                            contentDescription = "Disconnect Voice",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Active Speakers Avatars Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    voiceSession.participants.take(4).forEach { participant ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .clip(CircleShape)
                                    .background(Color(participant.user.avatarBgColor))
                                    .border(
                                        width = if (participant.isSpeaking) 2.5.dp else 1.dp,
                                        color = if (participant.isSpeaking) PulseLavender else Color.Transparent,
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = participant.user.displayName.take(1),
                                    fontWeight = FontWeight.Black,
                                    color = Color.White,
                                    fontSize = 15.sp
                                )

                                if (participant.isMuted) {
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.BottomEnd)
                                            .size(14.dp)
                                            .clip(CircleShape)
                                            .background(PulsePinkAccent),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.MicOff,
                                            contentDescription = "Muted",
                                            tint = Color.White,
                                            modifier = Modifier.size(9.dp)
                                        )
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = participant.user.displayName.split(" ").first().uppercase(),
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextSecondary,
                                maxLines = 1
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Voice Control Action Bar (Mute, Deafen, Raise Hand, Screen Share)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Mute Button
                    FilledTonalIconButton(
                        onClick = onToggleMute,
                        colors = IconButtonDefaults.filledTonalIconButtonColors(
                            containerColor = if (voiceSession.isMuted) PulsePinkAccent.copy(alpha = 0.2f) else PulseDarkCard
                        ),
                        modifier = Modifier.testTag("voice_mute_btn")
                    ) {
                        Icon(
                            imageVector = if (voiceSession.isMuted) Icons.Default.MicOff else Icons.Default.Mic,
                            contentDescription = "Mute",
                            tint = if (voiceSession.isMuted) PulsePinkAccent else TextPrimary
                        )
                    }

                    // Deafen Button
                    FilledTonalIconButton(
                        onClick = onToggleDeafen,
                        colors = IconButtonDefaults.filledTonalIconButtonColors(
                            containerColor = if (voiceSession.isDeafened) PulsePinkAccent.copy(alpha = 0.2f) else PulseDarkCard
                        ),
                        modifier = Modifier.testTag("voice_deafen_btn")
                    ) {
                        Icon(
                            imageVector = if (voiceSession.isDeafened) Icons.Default.HeadsetOff else Icons.Default.Headset,
                            contentDescription = "Deafen",
                            tint = if (voiceSession.isDeafened) PulsePinkAccent else TextPrimary
                        )
                    }

                    // Stage Raise Hand button (if stage channel)
                    if (voiceSession.isStage) {
                        FilledTonalIconButton(
                            onClick = onToggleRaiseHand,
                            colors = IconButtonDefaults.filledTonalIconButtonColors(
                                containerColor = if (voiceSession.handRaised) PulseLavender.copy(alpha = 0.2f) else PulseDarkCard
                            ),
                            modifier = Modifier.testTag("voice_raise_hand_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Default.FrontHand,
                                contentDescription = "Raise Hand",
                                tint = if (voiceSession.handRaised) PulseLavender else TextPrimary
                            )
                        }
                    }
                }
            }
        }
    }
}

