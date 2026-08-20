package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.PulseMockData
import com.example.model.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class MainNavigationTab {
    CHATS,       // Telegram style DMs & Broadcast Channels
    SERVERS,     // Discord style Community Servers & Categories
    EXPLORE,     // Discovery directory & Global Search
    PERKS_SHOP,  // Gamification, Leveling, XP, Gifts & Sparks
    PRD_SPEC     // Interactive PRD, Architecture & Technical Specs
}

enum class ChatBubbleStyle {
    TELEGRAM_GLASS,
    DISCORD_COMPACT,
    CYBER_NEON
}

data class PulseUiState(
    val currentTab: MainNavigationTab = MainNavigationTab.CHATS,
    val currentUser: User = PulseMockData.currentUser,
    val chats: List<ChatItem> = PulseMockData.chatList,
    val selectedChatId: String? = null,
    val messages: Map<String, List<Message>> = mapOf("chat_elena" to PulseMockData.initialMessagesForElena),
    
    // Servers & Channels
    val servers: List<Server> = PulseMockData.serverList,
    val selectedServerId: String = PulseMockData.serverList.first().id,
    val selectedChannelId: String = "c_general",
    
    // Voice Lounge & Stages
    val voiceSession: VoiceSessionState = VoiceSessionState(),
    
    // Discovery & Search
    val searchFilter: SearchFilter = SearchFilter(),
    val isSearching: Boolean = false,
    
    // Gamification & Shop
    val catalogGifts: List<CollectibleGift> = PulseMockData.catalogGifts,
    val achievements: List<Achievement> = PulseMockData.achievementsList,
    val activeCelebrationGift: CollectibleGift? = null,
    
    // Customization
    val bubbleStyle: ChatBubbleStyle = ChatBubbleStyle.TELEGRAM_GLASS,
    val dynamicBackdrop: String = "Cyber Deep Space",
    
    // Inspect User Modal
    val inspectedUser: User? = null,
    val isGiftModalOpen: Boolean = false,
    val giftRecipient: User? = null
)

class PulseViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(PulseUiState())
    val uiState: StateFlow<PulseUiState> = _uiState.asStateFlow()

    fun setTab(tab: MainNavigationTab) {
        _uiState.update { it.copy(currentTab = tab) }
    }

    fun selectChat(chatId: String?) {
        _uiState.update { it.copy(selectedChatId = chatId) }
    }

    fun selectServer(serverId: String) {
        val server = _uiState.value.servers.find { it.id == serverId }
        val defaultChannel = server?.categories?.firstOrNull()?.channels?.firstOrNull()?.id ?: "c_general"
        _uiState.update {
            it.copy(
                selectedServerId = serverId,
                selectedChannelId = defaultChannel
            )
        }
    }

    fun selectChannel(channel: ServerChannel) {
        if (channel.type == ChannelType.VOICE || channel.type == ChannelType.STAGE) {
            connectVoice(channel)
        } else {
            _uiState.update { it.copy(selectedChannelId = channel.id) }
        }
    }

    fun connectVoice(channel: ServerChannel) {
        val currentServer = _uiState.value.servers.find { it.id == _uiState.value.selectedServerId }
        val participants = listOf(
            VoiceParticipant(user = _uiState.value.currentUser, isSpeaking = false, isMuted = false, isStageSpeaker = true),
            VoiceParticipant(user = PulseMockData.friendUser1, isSpeaking = true, isMuted = false, isStageSpeaker = true),
            VoiceParticipant(user = PulseMockData.friendUser2, isSpeaking = false, isMuted = false, isStageSpeaker = false),
            VoiceParticipant(user = PulseMockData.friendUser3, isSpeaking = false, isMuted = true, isStageSpeaker = false)
        )

        _uiState.update {
            it.copy(
                voiceSession = VoiceSessionState(
                    isConnected = true,
                    channelName = channel.name,
                    serverName = currentServer?.name ?: "Pulse Space",
                    isStage = channel.type == ChannelType.STAGE,
                    participants = participants
                )
            )
        }
        addXp(30)
    }

    fun disconnectVoice() {
        _uiState.update {
            it.copy(voiceSession = VoiceSessionState(isConnected = false))
        }
    }

    fun toggleMute() {
        _uiState.update {
            it.copy(
                voiceSession = it.voiceSession.copy(isMuted = !it.voiceSession.isMuted)
            )
        }
    }

    fun toggleDeafen() {
        _uiState.update {
            it.copy(
                voiceSession = it.voiceSession.copy(
                    isDeafened = !it.voiceSession.isDeafened,
                    isMuted = if (!it.voiceSession.isDeafened) true else it.voiceSession.isMuted
                )
            )
        }
    }

    fun toggleRaiseHand() {
        _uiState.update {
            it.copy(
                voiceSession = it.voiceSession.copy(handRaised = !it.voiceSession.handRaised)
            )
        }
    }

    fun sendMessage(chatId: String, text: String, isSecret: Boolean = false) {
        if (text.isBlank()) return
        val newMsg = Message(
            id = "m_${System.currentTimeMillis()}",
            sender = _uiState.value.currentUser,
            text = text.trim(),
            timestamp = "Just now",
            isMe = true,
            isEncrypted = isSecret,
            destructTimerSeconds = if (isSecret) 60 else null
        )

        val currentList = _uiState.value.messages[chatId] ?: emptyList()
        val updatedMap = _uiState.value.messages.toMutableMap()
        updatedMap[chatId] = currentList + newMsg

        _uiState.update {
            it.copy(messages = updatedMap)
        }

        // Award XP for social activity
        addXp(25)

        // Mock echo reply after 1.2 seconds for realistic messaging experience
        if (!isSecret) {
            viewModelScope.launch {
                delay(1200)
                val reply = Message(
                    id = "m_${System.currentTimeMillis()}",
                    sender = PulseMockData.friendUser1,
                    text = "Acknowledged! Synchronizing packet over distributed edge node 🚀",
                    timestamp = "Just now",
                    isMe = false,
                    reactions = listOf(MessageReaction("⚡", 1, false))
                )
                val refreshed = _uiState.value.messages[chatId] ?: emptyList()
                val newMap = _uiState.value.messages.toMutableMap()
                newMap[chatId] = refreshed + reply
                _uiState.update { it.copy(messages = newMap) }
            }
        }
    }

    fun sendVoiceNote(chatId: String, durationSec: Int = 12) {
        val voiceMsg = Message(
            id = "m_${System.currentTimeMillis()}",
            sender = _uiState.value.currentUser,
            text = "Voice Message",
            timestamp = "Just now",
            isMe = true,
            voiceNote = VoiceNoteData(
                durationSeconds = durationSec,
                waveAmplitudes = listOf(0.2f, 0.5f, 0.8f, 0.4f, 0.9f, 0.7f, 0.3f, 0.6f, 0.85f, 0.45f, 0.95f, 0.3f, 0.7f)
            )
        )
        val currentList = _uiState.value.messages[chatId] ?: emptyList()
        val updatedMap = _uiState.value.messages.toMutableMap()
        updatedMap[chatId] = currentList + voiceMsg
        _uiState.update { it.copy(messages = updatedMap) }
        addXp(40)
    }

    fun addReaction(chatId: String, messageId: String, emoji: String) {
        val list = _uiState.value.messages[chatId] ?: return
        val updated = list.map { msg ->
            if (msg.id == messageId) {
                val existing = msg.reactions.find { it.emoji == emoji }
                val newReactions = if (existing != null) {
                    msg.reactions.map {
                        if (it.emoji == emoji) it.copy(count = if (it.userReacted) it.count - 1 else it.count + 1, userReacted = !it.userReacted)
                        else it
                    }.filter { it.count > 0 }
                } else {
                    msg.reactions + MessageReaction(emoji, 1, true)
                }
                msg.copy(reactions = newReactions)
            } else msg
        }
        val map = _uiState.value.messages.toMutableMap()
        map[chatId] = updated
        _uiState.update { it.copy(messages = map) }
    }

    fun openGiftModal(recipient: User? = null) {
        _uiState.update {
            it.copy(
                isGiftModalOpen = true,
                giftRecipient = recipient ?: PulseMockData.friendUser1
            )
        }
    }

    fun closeGiftModal() {
        _uiState.update { it.copy(isGiftModalOpen = false, giftRecipient = null) }
    }

    fun sendGift(gift: CollectibleGift, recipient: User) {
        val currentSparks = _uiState.value.currentUser.sparks
        if (currentSparks < gift.sparkPrice) return

        val newBalance = currentSparks - gift.sparkPrice
        val updatedUser = _uiState.value.currentUser.copy(sparks = newBalance)

        // Drop gift into active chat if open
        val activeChatId = _uiState.value.selectedChatId ?: "chat_elena"
        val giftMsg = Message(
            id = "m_gift_${System.currentTimeMillis()}",
            sender = _uiState.value.currentUser,
            text = "Sent a collectible gift: ${gift.name} ${gift.iconEmoji}",
            timestamp = "Just now",
            isMe = true,
            giftAttached = gift
        )

        val currentList = _uiState.value.messages[activeChatId] ?: emptyList()
        val map = _uiState.value.messages.toMutableMap()
        map[activeChatId] = currentList + giftMsg

        _uiState.update {
            it.copy(
                currentUser = updatedUser,
                messages = map,
                isGiftModalOpen = false,
                activeCelebrationGift = gift
            )
        }

        addXp(120)

        // Reset celebration animation after 3 seconds
        viewModelScope.launch {
            delay(3000)
            _uiState.update { it.copy(activeCelebrationGift = null) }
        }
    }

    fun buySparks(amount: Int) {
        val updated = _uiState.value.currentUser.copy(
            sparks = _uiState.value.currentUser.sparks + amount
        )
        _uiState.update { it.copy(currentUser = updated) }
    }

    fun addXp(points: Int) {
        val user = _uiState.value.currentUser
        var newXp = user.xp + points
        var newLevel = user.level
        var newMax = user.maxXp

        if (newXp >= newMax) {
            newLevel += 1
            newXp -= newMax
            newMax = (newMax * 1.25f).toInt()
        }

        val updatedUser = user.copy(xp = newXp, level = newLevel, maxXp = newMax)
        _uiState.update { it.copy(currentUser = updatedUser) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update {
            it.copy(
                searchFilter = it.searchFilter.copy(query = query),
                isSearching = query.isNotBlank()
            )
        }
    }

    fun setSearchCategory(category: String) {
        _uiState.update {
            it.copy(searchFilter = it.searchFilter.copy(category = category))
        }
    }

    fun setBubbleStyle(style: ChatBubbleStyle) {
        _uiState.update { it.copy(bubbleStyle = style) }
    }

    fun setDynamicBackdrop(backdrop: String) {
        _uiState.update { it.copy(dynamicBackdrop = backdrop) }
    }

    fun inspectUser(user: User?) {
        _uiState.update { it.copy(inspectedUser = user) }
    }
}
