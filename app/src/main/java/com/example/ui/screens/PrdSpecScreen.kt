package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PulseMockData
import com.example.model.PrdSection
import com.example.ui.theme.*

@Composable
fun PrdSpecScreen(
    modifier: Modifier = Modifier
) {
    var expandedSectionId by remember { mutableStateOf("prd_exec") }
    var apiTestResult by remember { mutableStateOf<String?>(null) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(PulseDarkBg)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Header
        item {
            Spacer(modifier = Modifier.height(4.dp))
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = PulseDarkElevated,
                border = androidx.compose.foundation.BorderStroke(1.dp, PulseBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                listOf(PulseActiveContainer.copy(alpha = 0.5f), PulseDarkContainer, PulseDarkSurface)
                            )
                        )
                        .padding(20.dp)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("📑", fontSize = 26.sp)
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "HYBRID ARCHITECTURE PRD",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 17.sp,
                                    letterSpacing = 0.5.sp,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "TELEGRAM SPEED × DISCORD POWER • V2.4 SPEC",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = 0.8.sp,
                                    color = PulsePinkAccent
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Comprehensive Technical Specifications, System Topology, Polyglot Database Schemas, and Actionable API Contracts.",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextSecondary,
                            lineHeight = 17.sp
                        )
                    }
                }
            }
        }

        // PRD Sections List
        items(PulseMockData.prdSections, key = { it.id }) { section ->
            val isExpanded = expandedSectionId == section.id

            Surface(
                shape = RoundedCornerShape(18.dp),
                color = if (isExpanded) PulseDarkSurface else PulseDarkCard,
                border = androidx.compose.foundation.BorderStroke(
                    width = if (isExpanded) 1.5.dp else 1.dp,
                    color = if (isExpanded) PulseLavender else PulseBorderSubtle
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .clickable {
                        expandedSectionId = if (isExpanded) "" else section.id
                    }
                    .testTag("prd_section_${section.id}")
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(text = section.icon, fontSize = 22.sp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = section.title,
                                fontWeight = FontWeight.Black,
                                fontSize = 15.sp,
                                color = TextPrimary
                            )
                            Text(
                                text = section.subtitle.uppercase(),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.5.sp,
                                color = PulseLavender,
                                maxLines = 1
                            )
                        }
                        Icon(
                            imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                            contentDescription = "Toggle Section",
                            tint = if (isExpanded) PulseLavender else TextSecondary
                        )
                    }

                    AnimatedVisibility(visible = isExpanded) {
                        Column(modifier = Modifier.padding(top = 14.dp)) {
                            HorizontalDivider(
                                thickness = 1.dp,
                                color = PulseBorderSubtle,
                                modifier = Modifier.padding(bottom = 12.dp)
                            )

                            // Main Description
                            Text(
                                text = section.content,
                                fontSize = 13.sp,
                                color = TextSecondary,
                                lineHeight = 18.sp
                            )

                            // Bullets
                            if (section.bullets.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(12.dp))
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    section.bullets.forEach { bullet ->
                                        Row(modifier = Modifier.fillMaxWidth()) {
                                            Text("• ", color = PulseLavender, fontWeight = FontWeight.Black, fontSize = 14.sp)
                                            Text(
                                                text = bullet,
                                                fontSize = 12.sp,
                                                color = TextPrimary,
                                                lineHeight = 17.sp
                                            )
                                        }
                                    }
                                }
                            }

                            // Code Snippet block
                            if (section.codeSnippet.isNotBlank()) {
                                Spacer(modifier = Modifier.height(14.dp))
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = PulseDarkElevated,
                                    border = androidx.compose.foundation.BorderStroke(1.dp, PulseBorderSubtle),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .padding(14.dp)
                                            .horizontalScroll(rememberScrollState())
                                    ) {
                                        Text(
                                            text = section.codeSnippet,
                                            fontFamily = FontFamily.Monospace,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = PulseLavender,
                                            lineHeight = 16.sp
                                        )
                                    }
                                }
                            }

                            // Interactive Endpoint Test Trigger if in API section
                            if (section.id == "prd_api") {
                                Spacer(modifier = Modifier.height(14.dp))
                                Button(
                                    onClick = {
                                        apiTestResult = "✓ 200 OK: POST /v1/gamification/gifts/send (Latency: 18ms, Edge Node: us-east-1)"
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = PulseLavender,
                                        contentColor = PulseLavenderDark
                                    ),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.testTag("test_api_btn")
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = "TEST GIFT API SIMULATION",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Black,
                                            letterSpacing = 0.5.sp
                                        )
                                    }
                                }

                                apiTestResult?.let { res ->
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = PulseLavender.copy(alpha = 0.15f),
                                        border = androidx.compose.foundation.BorderStroke(1.dp, PulseLavender)
                                    ) {
                                        Text(
                                            text = res,
                                            fontSize = 11.sp,
                                            color = PulseLavender,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                        )
                                    }
                                }
                            }

                            // Tech Stack Chips
                            if (section.techStackTags.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(14.dp))
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    items(section.techStackTags) { tag ->
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = PulseDarkElevated,
                                            border = androidx.compose.foundation.BorderStroke(1.dp, PulseBorderSubtle)
                                        ) {
                                            Text(
                                                text = tag.uppercase(),
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Black,
                                                letterSpacing = 0.5.sp,
                                                color = PulsePinkAccent,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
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

        item {
            Spacer(modifier = Modifier.height(28.dp))
        }
    }
}

