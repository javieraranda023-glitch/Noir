package com.noir.music

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private val NoirBg = Color(0xFF0B0A0F)
private val NoirSurface = Color(0xFF15131D)
private val NoirPurple = Color(0xFF8B5CF6)
private val NoirText = Color(0xFFF5F3FF)
private val NoirMuted = Color(0xFFA19BB5)

data class Track(val title: String, val artist: String, val duration: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = NoirPurple,
                    background = NoirBg,
                    surface = NoirSurface,
                    onBackground = NoirText,
                    onSurface = NoirText
                )
            ) {
                NoirApp()
            }
        }
    }
}

@Composable
fun NoirApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    val sampleTracks = remember {
        listOf(
            Track("Midnight Signal", "NOIR Studio", "3:12"),
            Track("Violet Echo", "Pulse Lab", "2:54"),
            Track("Afterhours", "Static Drift", "4:05")
        )
    }
    var currentTrack by remember { mutableStateOf(sampleTracks.first()) }
    var isPlaying by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = NoirBg,
        bottomBar = {
            Column(modifier = Modifier.background(NoirSurface)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(NoirPurple.copy(alpha = 0.25f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Rounded.GraphicEq, contentDescription = null, tint = NoirPurple)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(currentTrack.title, color = NoirText, fontWeight = FontWeight.SemiBold)
                        Text(currentTrack.artist, color = NoirMuted, style = MaterialTheme.typography.bodySmall)
                    }
                    IconButton(onClick = { isPlaying = !isPlaying }) {
                        Icon(
                            if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                            contentDescription = "Reproducir",
                            tint = NoirText
                        )
                    }
                }
                NavigationBar(containerColor = NoirSurface) {
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        icon = { Icon(Icons.Rounded.Home, contentDescription = null) },
                        label = { Text("Inicio") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        icon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        label = { Text("Buscar") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        icon = { Icon(Icons.Rounded.LibraryMusic, contentDescription = null) },
                        label = { Text("Biblioteca") }
                    )
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(Modifier.height(20.dp))
            Text("NOIR", color = NoirText, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text(
                "Base compilable • Sin catálogo externo conectado aún",
                color = NoirMuted,
                style = MaterialTheme.typography.bodySmall
            )
            Spacer(Modifier.height(16.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(sampleTracks) { track ->
                    val active = track == currentTrack
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(if (active) NoirPurple.copy(alpha = 0.18f) else NoirSurface)
                            .clickable {
                                currentTrack = track
                                isPlaying = true
                            }
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(track.title, color = NoirText, fontWeight = FontWeight.Medium)
                            Text(track.artist, color = NoirMuted, style = MaterialTheme.typography.bodySmall)
                        }
                        Text(track.duration, color = NoirMuted, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}
