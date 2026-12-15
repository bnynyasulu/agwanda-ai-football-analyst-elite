package com.agwanda.analyst

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val AgwandaBlack = Color(0xFF101014)
private val AgwandaPanel = Color(0xFF1B1B22)
private val AgwandaRed = Color(0xFFE53935)
private val AgwandaMuted = Color(0xFFB8B8C2)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AgwandaApp() }
    }
}

@Composable
fun AgwandaApp() {
    MaterialTheme(colorScheme = darkColorScheme(
        primary = AgwandaRed, background = AgwandaBlack,
        surface = AgwandaPanel, onBackground = Color.White, onSurface = Color.White
    )) {
        Surface(Modifier.fillMaxSize(), color = AgwandaBlack) {
            LazyColumn(
                Modifier.fillMaxSize().padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Text("AGWANDA", color = AgwandaRed, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                    Text("AI FOOTBALL ANALYST ELITE", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.ExtraBold)
                    Text("THINK DEEPER. ANALYSE SMARTER. DECIDE WITH EVIDENCE.", color = AgwandaMuted, fontSize = 10.sp)
                }
                item { StatusCard() }
                item { InfoCard("SIX INTELLIGENCE DIVISIONS", "Scientific • Tactical • Market\nLive • Research • Risk") }
                item { InfoCard("SPECIALIST SYSTEMS", "Draw Intelligence\nDraw Trap Detector\nFavourite Trap Detector\nUnderdog Intelligence\nSmart Ticket Optimiser") }
                item { InfoCard("FOOTBALL DATA", "Worldwide fixtures and live feeds will appear after Phase 2 provider integration.") }
                item { InfoCard("DECISION POLICY", "APPROVE • WATCH • REJECT • NO BET\nNo guaranteed outcomes. Every decision requires evidence.") }
            }
        }
    }
}

@Composable
private fun StatusCard() {
    Card(colors = CardDefaults.cardColors(containerColor = AgwandaPanel), shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(9.dp).background(AgwandaRed, RoundedCornerShape(50)))
                Spacer(Modifier.width(8.dp))
                Text("PHASE 1 FOUNDATION", color = AgwandaRed, fontWeight = FontWeight.Bold)
            }
            Text("Project shell initialized", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Text("Live football data: not connected", color = AgwandaMuted, fontSize = 13.sp)
            Text("Prediction engine: not enabled", color = AgwandaMuted, fontSize = 13.sp)
        }
    }
}

@Composable
private fun InfoCard(title: String, body: String) {
    Card(colors = CardDefaults.cardColors(containerColor = AgwandaPanel), shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, color = AgwandaRed, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Text(body, color = Color.White, fontSize = 14.sp, lineHeight = 21.sp)
        }
    }
}
