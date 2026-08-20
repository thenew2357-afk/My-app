package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.PulseMockData
import com.example.model.User
import com.example.ui.components.*
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.PulseDarkBg
import com.example.viewmodel.MainNavigationTab
import com.example.viewmodel.PulseViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                PulseApp()
            }
        }
    }
}

@Composable
fun PulseApp(
    viewModel: PulseViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Active open chat item if any
    val activeChat = remember(uiState.selectedChatId, uiState.chats) {
        uiState.chats.find { it.id == uiState.selectedChatId }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PulseDarkBg)
    ) {
        if (activeChat != null) {
            // Chat Detail View
            ChatDetailScreen(
                chat = activeChat,
                messages = uiState.messages[activeChat.id] ?: emptyList(),
                bubbleStyle = uiState.bubbleStyle,
                onBack = { viewModel.selectChat(null) },
                onSendMessage = { text -> viewModel.sendMessage(activeChat.id, text, isSecret = activeChat.isSecretChat) },
                onSendVoiceNote = { viewModel.sendVoiceNote(activeChat.id) },
                onOpenGiftModal = { viewModel.openGiftModal(PulseMockData.friendUser1) },
                onAddReaction = { msgId, emoji -> viewModel.addReaction(activeChat.id, msgId, emoji) },
                onInspectUser = { user -> viewModel.inspectUser(user) }
            )
        } else {
            // Main App Navigation Shell
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = PulseDarkBg,
                topBar = {
                    PulseTopBar(
                        currentTab = uiState.currentTab,
                        currentUser = uiState.currentUser,
                        onSearchClick = { viewModel.setTab(MainNavigationTab.EXPLORE) },
                        onSparksClick = { viewModel.setTab(MainNavigationTab.PERKS_SHOP) },
                        onProfileClick = { viewModel.inspectUser(uiState.currentUser) }
                    )
                },
                bottomBar = {
                    PulseBottomNav(
                        currentTab = uiState.currentTab,
                        onTabSelected = { tab -> viewModel.setTab(tab) }
                    )
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    when (uiState.currentTab) {
                        MainNavigationTab.CHATS -> {
                            ChatsScreen(
                                chats = uiState.chats,
                                onSelectChat = { chatId -> viewModel.selectChat(chatId) },
                                onNewSecretChat = { viewModel.selectChat("chat_marcus_secret") },
                                onNewBroadcastChannel = { viewModel.selectChat("chat_tech_radar") }
                            )
                        }
                        MainNavigationTab.SERVERS -> {
                            ServersScreen(
                                servers = uiState.servers,
                                selectedServerId = uiState.selectedServerId,
                                selectedChannelId = uiState.selectedChannelId,
                                onSelectServer = { srvId -> viewModel.selectServer(srvId) },
                                onSelectChannel = { channel -> viewModel.selectChannel(channel) },
                                onExploreClick = { viewModel.setTab(MainNavigationTab.EXPLORE) }
                            )
                        }
                        MainNavigationTab.EXPLORE -> {
                            ExploreScreen(
                                servers = uiState.servers,
                                searchFilter = uiState.searchFilter,
                                onSearchChange = { q -> viewModel.updateSearchQuery(q) },
                                onCategoryFilter = { cat -> viewModel.setSearchCategory(cat) },
                                onJoinServer = { srv ->
                                    viewModel.selectServer(srv.id)
                                    viewModel.setTab(MainNavigationTab.SERVERS)
                                }
                            )
                        }
                        MainNavigationTab.PERKS_SHOP -> {
                            GamificationScreen(
                                currentUser = uiState.currentUser,
                                catalogGifts = uiState.catalogGifts,
                                achievements = uiState.achievements,
                                bubbleStyle = uiState.bubbleStyle,
                                dynamicBackdrop = uiState.dynamicBackdrop,
                                onBuySparks = { amount -> viewModel.buySparks(amount) },
                                onSelectBubbleStyle = { style -> viewModel.setBubbleStyle(style) },
                                onSelectBackdrop = { bd -> viewModel.setDynamicBackdrop(bd) },
                                onOpenSendGift = { viewModel.openGiftModal(PulseMockData.friendUser1) }
                            )
                        }
                        MainNavigationTab.PRD_SPEC -> {
                            PrdSpecScreen()
                        }
                    }

                    // Floating Voice Lounge & Stage Bar (if connected)
                    VoiceLoungeOverlay(
                        voiceSession = uiState.voiceSession,
                        onToggleMute = { viewModel.toggleMute() },
                        onToggleDeafen = { viewModel.toggleDeafen() },
                        onToggleRaiseHand = { viewModel.toggleRaiseHand() },
                        onDisconnect = { viewModel.disconnectVoice() },
                        modifier = Modifier.align(Alignment.BottomCenter)
                    )
                }
            }
        }

        // Modals & Bottom Sheets
        GiftModal(
            isOpen = uiState.isGiftModalOpen,
            recipient = uiState.giftRecipient,
            userSparks = uiState.currentUser.sparks,
            catalog = uiState.catalogGifts,
            onSendGift = { gift, user -> viewModel.sendGift(gift, user) },
            onDismiss = { viewModel.closeGiftModal() }
        )

        UserProfileSheet(
            user = uiState.inspectedUser,
            onSendGift = { user ->
                viewModel.inspectUser(null)
                viewModel.openGiftModal(user)
            },
            onStartDm = { user ->
                viewModel.inspectUser(null)
                viewModel.selectChat("chat_elena")
            },
            onDismiss = { viewModel.inspectUser(null) }
        )

        // Celebratory Gift Banner Overlay
        AnimatedVisibility(
            visible = uiState.activeCelebrationGift != null,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.align(Alignment.Center)
        ) {
            uiState.activeCelebrationGift?.let { gift ->
                Surface(
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(20.dp),
                    color = com.example.ui.theme.PulseDarkElevated,
                    border = androidx.compose.foundation.BorderStroke(2.dp, Color(gift.rarityColor)),
                    tonalElevation = 16.dp,
                    modifier = Modifier.padding(32.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = gift.iconEmoji, fontSize = 56.sp)
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "Gift Sent: ${gift.name}!",
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                            fontSize = 18.sp,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "+120 XP Awarded to your profile ✨",
                            fontSize = 13.sp,
                            color = com.example.ui.theme.PulseGold,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }
}
