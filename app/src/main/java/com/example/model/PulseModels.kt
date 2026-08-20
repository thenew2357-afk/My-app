package com.example.model

import androidx.compose.ui.graphics.Color

// User Status
enum class UserStatus {
    ONLINE, IDLE, DND, OFFLINE, STREAMING
}

// User Profile
data class User(
    val id: String,
    val username: String, // e.g. @alex_nexus
    val displayName: String,
    val avatarUrl: String = "",
    val avatarBgColor: Long = 0xFF5865F2,
    val bannerUrl: String = "",
    val bio: String = "",
    val status: UserStatus = UserStatus.ONLINE,
    val customStatus: String = "Building the future ⚡",
    val roles: List<Role> = emptyList(),
    val level: Int = 14,
    val xp: Int = 3450,
    val maxXp: Int = 5000,
    val sparks: Int = 1250, // In-app currency
    val badges: List<String> = listOf("🚀 Early Adopter", "👑 VIP", "🎙️ Audio Pro", "💎 Gift Master"),
    val giftsReceived: List<CollectibleGift> = emptyList(),
    val isVerified: Boolean = false,
    val hasPasskey: Boolean = true,
    val activeAvatarFrame: String = "Neon Pulse Ring"
)

// RBAC Roles
data class Role(
    val id: String,
    val name: String,
    val color: Long,
    val permissions: List<String> = emptyList(),
    val isHoisted: Boolean = true
)

// Channel Types (Telegram Channels vs Discord Text/Voice/Stage/Forum)
enum class ChannelType {
    TEXT,
    VOICE,
    ANNOUNCEMENT,
    FORUM,
    STAGE,
    SECRET_ENCRYPTED
}

// Chat Item (Can be DM, Telegram Broadcast Channel, or Group)
data class ChatItem(
    val id: String,
    val name: String,
    val handle: String = "",
    val lastMessage: String,
    val timestamp: String,
    val unreadCount: Int = 0,
    val isSecretChat: Boolean = false,
    val isBroadcastChannel: Boolean = false,
    val isPinned: Boolean = false,
    val subscriberCount: Int = 0,
    val userStatus: UserStatus = UserStatus.ONLINE,
    val avatarColor: Long = 0xFF29B6F6,
    val channelType: ChannelType = ChannelType.TEXT,
    val isMuted: Boolean = false
)

// Server / Community Hub (Discord Style)
data class Server(
    val id: String,
    val name: String,
    val acronym: String,
    val iconColor: Long,
    val bannerRes: Int? = null,
    val description: String,
    val memberCount: Int,
    val onlineCount: Int,
    val isVerified: Boolean = false,
    val categories: List<ChannelCategory> = emptyList(),
    val roles: List<Role> = emptyList(),
    val members: List<User> = emptyList()
)

data class ChannelCategory(
    val id: String,
    val name: String,
    val channels: List<ServerChannel>
)

data class ServerChannel(
    val id: String,
    val name: String,
    val type: ChannelType,
    val topic: String = "",
    val isLocked: Boolean = false,
    val activeVoiceUsers: List<User> = emptyList()
)

// Message Model with rich features
data class Message(
    val id: String,
    val sender: User,
    val text: String,
    val timestamp: String,
    val isMe: Boolean = false,
    val reactions: List<MessageReaction> = emptyList(),
    val voiceNote: VoiceNoteData? = null,
    val giftAttached: CollectibleGift? = null,
    val fileAttachment: FileAttachment? = null,
    val isEncrypted: Boolean = false,
    val destructTimerSeconds: Int? = null,
    val forwardCount: Int = 0,
    val viewCount: Int = 0,
    val replyToMessageId: String? = null,
    val replyToText: String? = null
)

data class MessageReaction(
    val emoji: String,
    val count: Int,
    val userReacted: Boolean = false
)

data class VoiceNoteData(
    val durationSeconds: Int,
    val waveAmplitudes: List<Float>,
    val audioUrl: String = ""
)

data class FileAttachment(
    val fileName: String,
    val fileSizeFormatted: String,
    val fileType: String // "ZIP", "PDF", "AUDIO", "IMAGE"
)

// Gamification: Collectible Gifts & Economy
data class CollectibleGift(
    val id: String,
    val name: String,
    val description: String,
    val sparkPrice: Int,
    val rarity: String, // "Legendary", "Epic", "Rare", "Common"
    val rarityColor: Long,
    val iconEmoji: String,
    val animationType: String,
    val count: Int = 1
)

// Milestone Achievement
data class Achievement(
    val id: String,
    val title: String,
    val description: String,
    val iconEmoji: String,
    val xpReward: Int,
    val progress: Float, // 0.0 to 1.0
    val progressLabel: String,
    val isUnlocked: Boolean
)

// Active Voice / Stage Lounge State
data class VoiceSessionState(
    val isConnected: Boolean = false,
    val channelName: String = "",
    val serverName: String = "",
    val isMuted: Boolean = false,
    val isDeafened: Boolean = false,
    val isStage: Boolean = false,
    val handRaised: Boolean = false,
    val pingMs: Int = 24,
    val participants: List<VoiceParticipant> = emptyList()
)

data class VoiceParticipant(
    val user: User,
    val isSpeaking: Boolean = false,
    val isMuted: Boolean = false,
    val isStageSpeaker: Boolean = false
)

// Search filters
data class SearchFilter(
    val query: String = "",
    val category: String = "ALL", // "ALL", "SERVERS", "CHANNELS", "USERS", "MESSAGES"
    val mediaType: String = "ANY", // "ANY", "MEDIA", "FILES", "LINKS", "VOICE"
    val dateRange: String = "ALL_TIME"
)

// PRD & Technical Spec Models
data class PrdSection(
    val id: String,
    val title: String,
    val icon: String,
    val subtitle: String,
    val content: String,
    val codeSnippet: String = "",
    val bullets: List<String> = emptyList(),
    val techStackTags: List<String> = emptyList()
)
