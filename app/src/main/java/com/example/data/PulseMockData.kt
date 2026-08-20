package com.example.data

import com.example.model.*

object PulseMockData {

    val currentUser = User(
        id = "u_me",
        username = "@alex_nexus",
        displayName = "Alex Vance",
        bio = "Full-Stack System Architect & Web3 Builder. Crafting decentralized real-time protocols.",
        status = UserStatus.ONLINE,
        customStatus = "⚡ Exploring Pulse Matrix v2.4",
        level = 14,
        xp = 3850,
        maxXp = 5000,
        sparks = 2450,
        badges = listOf("🚀 Early Adopter", "👑 VIP Tier 2", "🎙️ Stage Keynote", "💎 Gift Master"),
        activeAvatarFrame = "Cosmic Ring",
        avatarBgColor = 0xFF5865F2,
        hasPasskey = true,
        isVerified = true,
        giftsReceived = listOf(
            CollectibleGift("g1", "Cosmic Dragon", "Mythic aura of the deep celestial realm", 500, "Legendary", 0xFFF59E0B, "🐉", "dragon_breath", 2),
            CollectibleGift("g2", "Quantum Heart", "Pulsing with subatomic encryption", 250, "Epic", 0xFFEC4899, "💖", "heartbeat", 5),
            CollectibleGift("g3", "Crystal Star", "A brilliant diamond forged in cyberspace", 100, "Rare", 0xFF38BDF8, "⭐", "sparkle", 12)
        )
    )

    val friendUser1 = User(
        id = "u_1",
        username = "@elena_dev",
        displayName = "Elena Rostova",
        bio = "Distributed Systems Engineer @ NexusCore. Rust & Elixir enthusiast.",
        status = UserStatus.ONLINE,
        customStatus = "Coding WebRTC audio SFU 🎧",
        level = 21,
        xp = 7800,
        maxXp = 10000,
        sparks = 4120,
        badges = listOf("🛡️ Core Moderator", "⚡ Bug Bounty Hunter", "🚀 Early Adopter"),
        avatarBgColor = 0xFFEC4899
    )

    val friendUser2 = User(
        id = "u_2",
        username = "@marcus_cyber",
        displayName = "Marcus Thorne",
        bio = "E2EE Security Researcher & Cryptographer. Telegram MTProto & Matrix auditor.",
        status = UserStatus.STREAMING,
        customStatus = "Streaming: Auditing Zero-Knowledge Chat",
        level = 18,
        xp = 5600,
        maxXp = 8000,
        sparks = 1890,
        badges = listOf("🔒 Sentinel", "💎 Gift Master"),
        avatarBgColor = 0xFF10B981
    )

    val friendUser3 = User(
        id = "u_3",
        username = "@sophia_design",
        displayName = "Sophia Lin",
        bio = "Lead UI/UX Designer @ Pulse. Obsessed with Glassmorphism and Micro-interactions.",
        status = UserStatus.IDLE,
        customStatus = "Refining Design System v3.0 🎨",
        level = 16,
        xp = 4200,
        maxXp = 6000,
        sparks = 3200,
        badges = listOf("🎨 Design Lead", "👑 VIP"),
        avatarBgColor = 0xFF8B5CF6
    )

    val rolesList = listOf(
        Role("r_admin", "Admin", 0xFFEF4444, listOf("ADMINISTRATOR", "MANAGE_CHANNELS", "MANAGE_ROLES", "KICK_MEMBERS")),
        Role("r_mod", "Moderator", 0xFF3B82F6, listOf("MANAGE_MESSAGES", "MUTE_MEMBERS", "DEAFEN_MEMBERS")),
        Role("r_vip", "VIP Patron", 0xFFF59E0B, listOf("PRIORITY_SPEAKER", "CUSTOM_EMOJIS", "HD_STREAMING")),
        Role("r_builder", "Verified Builder", 0xFF10B981, listOf("CREATE_PUBLIC_THREADS", "STAGE_SPEAKER")),
        Role("r_member", "Community", 0xFF94A3B8, listOf("SEND_MESSAGES", "CONNECT_VOICE", "ADD_REACTIONS"))
    )

    val serverList = listOf(
        Server(
            id = "srv_nexus",
            name = "Nexus Tech & Dev Hub",
            acronym = "NX",
            iconColor = 0xFF5865F2,
            description = "The premier developer ecosystem for high-concurrency systems, mobile apps, and distributed architecture.",
            memberCount = 42800,
            onlineCount = 8920,
            isVerified = true,
            roles = rolesList,
            members = listOf(currentUser, friendUser1, friendUser2, friendUser3),
            categories = listOf(
                ChannelCategory(
                    id = "cat_welcome",
                    name = "👋 WELCOME & RULES",
                    channels = listOf(
                        ServerChannel("c_announcements", "announcements", ChannelType.ANNOUNCEMENT, "Official community announcements and releases"),
                        ServerChannel("c_rules", "welcome-rules", ChannelType.TEXT, "Community conduct & guidelines")
                    )
                ),
                ChannelCategory(
                    id = "cat_general",
                    name = "💬 TEXT CHANNELS",
                    channels = listOf(
                        ServerChannel("c_general", "general-lounge", ChannelType.TEXT, "Main open discussion for all members"),
                        ServerChannel("c_architecture", "system-architecture", ChannelType.TEXT, "Discussions on gRPC, WebSockets, Kafka & Redis"),
                        ServerChannel("c_showcase", "project-showcase", ChannelType.FORUM, "Share your open-source projects and feedback")
                    )
                ),
                ChannelCategory(
                    id = "cat_voice",
                    name = "🔊 VOICE & STAGES",
                    channels = listOf(
                        ServerChannel("c_voice_lounge", "Developer Lounge 1", ChannelType.VOICE, "Casual dev voice room", activeVoiceUsers = listOf(friendUser1, friendUser3)),
                        ServerChannel("c_voice_deepwork", "Deep Work (Muted)", ChannelType.VOICE, "Silent study & coding room"),
                        ServerChannel("c_stage_keynote", "🎭 Global Tech Stage", ChannelType.STAGE, "Live weekly AMAs and architecture keynotes", activeVoiceUsers = listOf(currentUser, friendUser2))
                    )
                )
            )
        ),
        Server(
            id = "srv_crypto",
            name = "Decentralized Alpha",
            acronym = "DA",
            iconColor = 0xFF10B981,
            description = "Web3, Zero-Knowledge proofs, smart contract security & DeFi governance discussions.",
            memberCount = 28400,
            onlineCount = 4310,
            isVerified = true,
            categories = listOf(
                ChannelCategory(
                    id = "cat_c_gen",
                    name = "🚀 ALPHA SIGNALS",
                    channels = listOf(
                        ServerChannel("c_alpha_news", "crypto-feed", ChannelType.ANNOUNCEMENT, "Real-time on-chain alerts"),
                        ServerChannel("c_defi_chat", "defi-strategies", ChannelType.TEXT, "Yield farming & tokenomics")
                    )
                ),
                ChannelCategory(
                    id = "cat_c_voice",
                    name = "🎙️ TRADING FLOORS",
                    channels = listOf(
                        ServerChannel("c_trader_voice", "Market Live Lounge", ChannelType.VOICE, "Live chart analysis")
                    )
                )
            )
        ),
        Server(
            id = "srv_gaming",
            name = "CyberForge Gaming",
            acronym = "CF",
            iconColor = 0xFFF43F5E,
            description = "Competitive gaming scrims, indie game dev jams, and multiplayer matchmaking.",
            memberCount = 65000,
            onlineCount = 14200,
            isVerified = true,
            categories = listOf(
                ChannelCategory(
                    id = "cat_g_chat",
                    name = "🎮 ARENA",
                    channels = listOf(
                        ServerChannel("c_lfg", "looking-for-group", ChannelType.TEXT, "Find team members for ranked matches"),
                        ServerChannel("c_esports", "tournament-hub", ChannelType.TEXT, "Brackets and prize pool updates")
                    )
                ),
                ChannelCategory(
                    id = "cat_g_voice",
                    name = "🔊 SQUAD COMMS",
                    channels = listOf(
                        ServerChannel("c_squad1", "Squad Alpha 🎙️", ChannelType.VOICE, "Ranked comms only (Low latency)"),
                        ServerChannel("c_squad2", "Squad Bravo 🎙️", ChannelType.VOICE, "Casual comms")
                    )
                )
            )
        )
    )

    val chatList = listOf(
        ChatItem(
            id = "chat_elena",
            name = "Elena Rostova",
            handle = "@elena_dev",
            lastMessage = "The gRPC stream latency dropped to 14ms! Take a look at the telemetry dashboard 📊",
            timestamp = "10:42 AM",
            unreadCount = 2,
            isPinned = true,
            userStatus = UserStatus.ONLINE,
            avatarColor = 0xFFEC4899
        ),
        ChatItem(
            id = "chat_tech_radar",
            name = "⚡ Pulse Official Broadcast",
            handle = "@pulse_official",
            lastMessage = "📢 Release v2.4: Stage Channels with 10k listeners & Collectible Gift Showcase now live!",
            timestamp = "09:15 AM",
            unreadCount = 0,
            isPinned = true,
            isBroadcastChannel = true,
            subscriberCount = 142800,
            avatarColor = 0xFF29B6F6
        ),
        ChatItem(
            id = "chat_marcus_secret",
            name = "🔒 Marcus Thorne (Secret Chat)",
            handle = "@marcus_cyber",
            lastMessage = "📸 [Self-destruct photo: 30s remaining]",
            timestamp = "Yesterday",
            unreadCount = 0,
            isSecretChat = true,
            userStatus = UserStatus.STREAMING,
            avatarColor = 0xFF10B981
        ),
        ChatItem(
            id = "chat_sophia",
            name = "Sophia Lin",
            handle = "@sophia_design",
            lastMessage = "Sent a voice note (0:48)",
            timestamp = "Yesterday",
            unreadCount = 0,
            userStatus = UserStatus.IDLE,
            avatarColor = 0xFF8B5CF6
        ),
        ChatItem(
            id = "chat_ai_insider",
            name = "🤖 AI Architect Weekly",
            handle = "@ai_architect",
            lastMessage = "Deep dive: Hybrid vector search algorithms and real-time clustering for 100M active messages.",
            timestamp = "Aug 18",
            unreadCount = 0,
            isBroadcastChannel = true,
            subscriberCount = 89400,
            avatarColor = 0xFFF59E0B
        )
    )

    val initialMessagesForElena = listOf(
        Message(
            id = "m1",
            sender = friendUser1,
            text = "Hey Alex! How's the real-time server architecture document coming along?",
            timestamp = "10:30 AM",
            isMe = false,
            reactions = listOf(MessageReaction("👍", 3, true), MessageReaction("🔥", 5, false))
        ),
        Message(
            id = "m2",
            sender = currentUser,
            text = "Almost done! I've unified the Telegram instant broadcast channels with Discord's hierarchical RBAC servers and WebRTC audio SFUs.",
            timestamp = "10:34 AM",
            isMe = true,
            reactions = listOf(MessageReaction("🚀", 4, false), MessageReaction("💯", 2, true))
        ),
        Message(
            id = "m3",
            sender = friendUser1,
            text = "That's huge. Did you also specify the collectible gifts economy and XP leveling progression?",
            timestamp = "10:36 AM",
            isMe = false
        ),
        Message(
            id = "m4",
            sender = currentUser,
            text = "Yes! Users earn XP from messages and voice durations, level up, unlock badges, and can send animated Sparks gifts with celebratory particle effects.",
            timestamp = "10:38 AM",
            isMe = true,
            giftAttached = CollectibleGift("g1", "Cosmic Dragon", "Mythic aura of the celestial realm", 500, "Legendary", 0xFFF59E0B, "🐉", "dragon_breath")
        ),
        Message(
            id = "m5",
            sender = friendUser1,
            text = "The gRPC stream latency dropped to 14ms! Take a look at the telemetry dashboard 📊",
            timestamp = "10:42 AM",
            isMe = false,
            fileAttachment = FileAttachment("telemetry_benchmarks_v2.4.pdf", "4.8 MB", "PDF")
        )
    )

    val catalogGifts = listOf(
        CollectibleGift("g1", "Cosmic Dragon", "Mythic celestial dragon with animated aura", 500, "Legendary", 0xFFF59E0B, "🐉", "dragon_breath"),
        CollectibleGift("g2", "Quantum Heart", "Subatomic pulsating holographic heart", 250, "Epic", 0xFFEC4899, "💖", "heartbeat"),
        CollectibleGift("g3", "Crystal Star", "Flawless diamond star with neon flares", 100, "Rare", 0xFF38BDF8, "⭐", "sparkle"),
        CollectibleGift("g4", "Cyber Crown", "Crown of the digital empire with pixel gems", 350, "Epic", 0xFFA855F7, "👑", "crown_glow"),
        CollectibleGift("g5", "Hyper Rocket", "Propelled with neon plasma exhaust", 150, "Rare", 0xFF10B981, "🚀", "rocket_blast"),
        CollectibleGift("g6", "Coffee Nitro", "Boosted with 500mg cyber caffeine", 50, "Common", 0xFFEAB308, "☕", "steam_cup")
    )

    val achievementsList = listOf(
        Achievement(
            id = "ach_early",
            title = "Pioneer Explorer",
            description = "Joined Pulse during the Genesis Alpha phase",
            iconEmoji = "🚀",
            xpReward = 500,
            progress = 1.0f,
            progressLabel = "Unlocked",
            isUnlocked = true
        ),
        Achievement(
            id = "ach_gift",
            title = "Gift Master",
            description = "Sent 10+ collectible digital gifts to community members",
            iconEmoji = "💎",
            xpReward = 750,
            progress = 0.8f,
            progressLabel = "8 / 10 Sent",
            isUnlocked = false
        ),
        Achievement(
            id = "ach_voice",
            title = "Voice Virtuoso",
            description = "Spent 50+ hours active in high-fidelity voice lounges & stages",
            iconEmoji = "🎙️",
            xpReward = 1000,
            progress = 0.65f,
            progressLabel = "32.5 / 50 hrs",
            isUnlocked = false
        ),
        Achievement(
            id = "ach_sentinel",
            title = "Encryption Sentinel",
            description = "Created an end-to-end encrypted secret chat with self-destruct timers",
            iconEmoji = "🔒",
            xpReward = 400,
            progress = 1.0f,
            progressLabel = "Unlocked",
            isUnlocked = true
        ),
        Achievement(
            id = "ach_broadcaster",
            title = "Channel Broadcaster",
            description = "Reach 10,000+ subscribers on a public broadcast channel",
            iconEmoji = "📢",
            xpReward = 1500,
            progress = 0.42f,
            progressLabel = "4,200 / 10,000",
            isUnlocked = false
        )
    )

    val prdSections = listOf(
        PrdSection(
            id = "prd_exec",
            title = "1. Executive Summary & Vision",
            icon = "🎯",
            subtitle = "The Fusion of Telegram's Lightning Speed & Discord's Community Power",
            content = "Pulse is an omnichannel next-generation messaging platform engineered to bridge the gap between high-speed 1-on-1 direct communications (Telegram) and structured community-scale collaboration (Discord). By uniting lightweight ephemeral secret chats, broadcast channels, hierarchical server trees with Role-Based Access Control (RBAC), and low-latency WebRTC SFU voice stages under a single unified identity, Pulse eliminates app switching for modern digital natives, developers, and global communities.",
            bullets = listOf(
                "Unified Identity: One @handle across private DMs, public channels, and 100k+ member servers.",
                "Sub-50ms Global Latency: Distributed edge relays utilizing gRPC and WebSockets.",
                "Hybrid Privacy Model: Optional client-side Signal Protocol E2EE alongside globally indexed cloud channels.",
                "Native Creator Economy: Collectible virtual gifts, peer-to-peer micro-tips, and tiered community subscriptions."
            ),
            techStackTags = listOf("Kotlin", "Jetpack Compose", "gRPC", "WebSockets", "WebRTC SFU", "Redis Cluster", "Cassandra", "PostgreSQL")
        ),
        PrdSection(
            id = "prd_arch",
            title = "2. System Architecture & Topology",
            icon = "🏛️",
            subtitle = "Distributed Microservices, Gateway Mesh & Low-Latency Media Pipelines",
            content = "The platform is built on an event-driven microservices architecture partitioned into three distinct layers: Gateway & Session Tier, Real-Time Message Fabric, and State Persistence & Media SFU clusters.",
            bullets = listOf(
                "Client Transport: Envoy Proxy load balancers handling HTTP/3 (QUIC) and WebSocket fallbacks.",
                "Real-Time Gateway: Go/Elixir stateful session managers with connection pooling and heartbeat tracking.",
                "Message Bus: Apache Kafka partitions keyed by ChannelID/ServerID feeding Redis Pub/Sub for sub-millisecond local fanout.",
                "Media Tier: Selective Forwarding Units (SFUs) using Mediasoup / LiveKit clusters dynamically provisioned at nearest edge."
            ),
            codeSnippet = """// High-Level Infrastructure Topology:
Clients (Android / iOS / Web)
       │ (QUIC / gRPC / WSS)
   ┌───▼──────────────────────────┐
   │ Envoy API Gateway & Mesh     │
   └───┬──────────────┬───────────┘
       │              │
 ┌─────▼──────┐ ┌─────▼──────────┐ ┌────────────────┐
 │ Auth & RBAC│ │ Session Router │ │ WebRTC SFU Mesh│
 └─────┬──────┘ └─────┬──────────┘ └────────────────┘
       │              │
 ┌─────▼──────────────▼──────────┐
 │ Kafka Event Bus & Redis Cache │
 └─────┬──────────────┬──────────┘
       │              │
 ┌─────▼──────┐ ┌─────▼──────────┐
 │ PostgreSQL │ │ ScyllaDB/NoSQL │ (Cloud Message Store)
 └────────────┘ └────────────────┘""",
            techStackTags = listOf("Envoy Proxy", "Kafka", "Redis Enterprise", "Mediasoup SFU", "ScyllaDB")
        ),
        PrdSection(
            id = "prd_db",
            title = "3. Database Schema & Data Models",
            icon = "🗄️",
            subtitle = "Relational User/RBAC Graph & High-Throughput Time-Series Message Store",
            content = "We employ a polyglot persistence model: PostgreSQL for transactional identity, RBAC permission bitmasks, and server hierarchies; and ScyllaDB (distributed wide-column Cassandra dialect) for linear message streaming up to billions of rows.",
            bullets = listOf(
                "users (id UUID PK, username VARCHAR(32) UNIQUE, password_hash, public_key_ed25519, sparks_balance BIGINT, xp_points INT, created_at TIMESTAMPTZ)",
                "servers (id UUID PK, name VARCHAR(100), owner_id UUID FK, icon_hash, settings JSONB, member_count INT)",
                "channels (id UUID PK, server_id UUID NULL FK, parent_category_id UUID NULL, type ENUM, name VARCHAR(100), bitmask_permissions BIGINT)",
                "messages (channel_id UUID, bucket_id INT, message_id UUID, sender_id UUID, content TEXT, media_payload JSONB, reply_to_id UUID, reactions JSONB, PRIMARY KEY ((channel_id, bucket_id), message_id)) WITH CLUSTERING ORDER BY (message_id DESC)",
                "gifts_ledger (id UUID PK, sender_id UUID FK, recipient_id UUID FK, gift_type VARCHAR(32), spark_value INT, message_id UUID, created_at TIMESTAMPTZ)"
            ),
            codeSnippet = """-- Core Schema DDL Snippet:
CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    username VARCHAR(32) UNIQUE NOT NULL,
    display_name VARCHAR(64) NOT NULL,
    phone_e164 VARCHAR(20) UNIQUE,
    email VARCHAR(255) UNIQUE,
    sparks_balance BIGINT DEFAULT 0 CHECK (sparks_balance >= 0),
    xp_level INT DEFAULT 1,
    xp_points BIGINT DEFAULT 0,
    created_at TIMESTAMPTZ DEFAULT NOW()
);

CREATE TABLE server_roles (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    server_id UUID REFERENCES servers(id) ON DELETE CASCADE,
    name VARCHAR(50) NOT NULL,
    color_hex VARCHAR(7) DEFAULT '#94A3B8',
    permission_bitmask BIGINT NOT NULL DEFAULT 0,
    position INT NOT NULL
);""",
            techStackTags = listOf("PostgreSQL 16", "ScyllaDB", "JSONB", "Partition Keys")
        ),
        PrdSection(
            id = "prd_api",
            title = "4. Actionable API Specifications",
            icon = "⚡",
            subtitle = "REST / gRPC Endpoints for Auth, Global Search, and Gamification",
            content = "Production-grade contract endpoints for client-server interaction with strict JWT/mTLS authentication headers and rate-limiting.",
            bullets = listOf(
                "POST /v1/auth/register-or-login (Supports Phone OTP, Passkeys WebAuthn, OAuth)",
                "GET /v1/search/global (Elasticsearch-powered faceted search across channels, servers, handles)",
                "POST /v1/gamification/gifts/send (Transacts Sparks from sender, mints collectible badge, broadcasts WebSocket particle event)",
                "GET /v1/gamification/leaderboard (Activity-based XP ranking per server and globally)"
            ),
            codeSnippet = """// 1. Send Collectible Gift Request:
POST /v1/gamification/gifts/send
Authorization: Bearer <jwt_token>
Content-Type: application/json

{
  "recipient_id": "u_84bc9165",
  "gift_id": "g1_cosmic_dragon",
  "channel_id": "c_general",
  "message": "Epic performance in the keynote today! 🐉",
  "is_anonymous": false
}

// Response 200 OK:
{
  "transaction_id": "tx_99812401",
  "sparks_spent": 500,
  "remaining_balance": 1950,
  "xp_awarded": 150,
  "animation_payload": {
    "type": "dragon_breath",
    "rarity": "Legendary",
    "color": "#F59E0B"
  }
}""",
            techStackTags = listOf("OpenAPI 3.1", "JSON Schema", "JWT", "gRPC proto3")
        ),
        PrdSection(
            id = "prd_security",
            title = "5. Security, E2EE & Anti-Spam",
            icon = "🛡️",
            subtitle = "Double Ratchet Algorithm, Web3 Verification & Distributed Rate Limiting",
            content = "Pulse implements a defense-in-depth security model: Signal Protocol (Double Ratchet + Curve25519) for Secret Chats, zero-knowledge phone verification, and Token Bucket IP/User rate limiting backed by Redis.",
            bullets = listOf(
                "Secret Chats: Ephemeral keys stored in Android KeyStore / Secure Enclave; messages never touch persistent disk unencrypted.",
                "Spam Detection: Real-time sentiment & repetition entropy heuristics with automatic shadow-banning for malicious bots.",
                "Role Bitmasks: O(1) bitwise permission validation on every gateway packet.",
                "Biometric & Passkey Lock: Local app lock via BiometricPrompt and FIDO2 Passkeys."
            ),
            techStackTags = listOf("Signal Protocol", "Curve25519", "FIDO2 / WebAuthn", "Cloudflare Turnstile")
        )
    )
}
