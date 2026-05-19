package com.example.namma_metro.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.filled.SwapVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.namma_metro.data.MetroLine
import com.example.namma_metro.data.MetroNetwork
import com.example.namma_metro.data.Station
import com.example.namma_metro.logic.Pathfinder

import com.example.namma_metro.ui.theme.NammaMetroTheme

@Composable
fun RouteScreen(onPathSelected: (List<Station>) -> Unit) {
    var source by remember { mutableStateOf<Station?>(null) }
    var destination by remember { mutableStateOf<Station?>(null) }
    var showSourceDialog by remember { mutableStateOf(false) }
    var showDestDialog by remember { mutableStateOf(false) }
    
    val path = remember(source, destination) {
        if (source != null && destination != null) {
            Pathfinder.findPath(source!!.id, destination!!.id)
        } else null
    }

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        // Header
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.primary,
            shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp),
            shadowElevation = 8.dp
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    "Namma Metro Sahaya",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    "ನಮ್ಮ ಮೆಟ್ರೋ ಸಹಾಯ",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White.copy(alpha = 0.8f)
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Search Box
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.MyLocation, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = source?.nameEn ?: "Choose start station",
                                modifier = Modifier.weight(1f).clickable { showSourceDialog = true },
                                style = MaterialTheme.typography.bodyLarge,
                                color = if (source == null) Color.Gray else Color.Black
                            )
                        }
                        
                        Divider(modifier = Modifier.padding(vertical = 12.dp, horizontal = 32.dp))
                        
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Navigation, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = destination?.nameEn ?: "Choose destination",
                                modifier = Modifier.weight(1f).clickable { showDestDialog = true },
                                style = MaterialTheme.typography.bodyLarge,
                                color = if (destination == null) Color.Gray else Color.Black
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (path != null) {
            Column(modifier = Modifier.padding(horizontal = 16.dp).weight(1f)) {
                // Journey Summary
                Card(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        JourneyStat("Fare", "₹${path.size * 5}", "ದರ")
                        JourneyStat("Time", "${path.size * 3}m", "ಸಮಯ")
                        JourneyStat("Stations", "${path.size}", "ನಿಲ್ದಾಣ")
                    }
                }

                Text(
                    "Route Details (ಮಾರ್ಗ ವಿವರಗಳು):",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                LazyColumn(modifier = Modifier.fillMaxWidth()) {
                    items(path) { station ->
                        StationItem(station)
                    }
                }
                
                Button(
                    onClick = { onPathSelected(path) },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp).height(56.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text("START VISUAL GUIDE (ಪ್ರಾರಂಭಿಸಿ)", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }
        } else {
            // Empty State
            Column(
                modifier = Modifier.fillMaxSize().padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    Icons.Default.SwapVert,
                    contentDescription = null,
                    modifier = Modifier.size(64.dp),
                    tint = Color.LightGray
                )
                Text(
                    "Select your stations to find the best route",
                    textAlign = TextAlign.Center,
                    color = Color.Gray
                )
            }
        }
    }

    if (showSourceDialog) {
        StationSelectionDialog(onDismiss = { showSourceDialog = false }) {
            source = it
            showSourceDialog = false
        }
    }

    if (showDestDialog) {
        StationSelectionDialog(onDismiss = { showDestDialog = false }) {
            destination = it
            showDestDialog = false
        }
    }
}

@Composable
fun JourneyStat(label: String, value: String, labelKn: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontWeight = FontWeight.ExtraBold, fontSize = 20.sp, color = MaterialTheme.colorScheme.primary)
        Text(label, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
        Text(labelKn, fontSize = 10.sp, color = Color.Gray)
    }
}

@Composable
fun StationItem(station: Station) {
    val lineColor = if (station.lines.contains(MetroLine.PURPLE)) Color(0xFF6A1B9A) else Color(0xFF2E7D32)
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(16.dp).clip(CircleShape).background(lineColor)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(station.nameEn, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(station.nameKn, fontSize = 14.sp, color = Color.Gray)
            if (station.isInterchange) {
                Surface(
                    color = Color(0xFFFFEB3B),
                    shape = RoundedCornerShape(4.dp),
                    modifier = Modifier.padding(top = 4.dp)
                ) {
                    Text(
                        "INTERCHANGE (ಬದಲಾವಣೆ)",
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun StationSelectionDialog(onDismiss: () -> Unit, onSelected: (Station) -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Select Station") },
        text = {
            LazyColumn {
                items(MetroNetwork.stations) { station ->
                    val lineColor = if (station.lines.contains(MetroLine.PURPLE)) Color(0xFF6A1B9A) else Color(0xFF2E7D32)
                    Row(
                        modifier = Modifier.fillMaxWidth().clickable { onSelected(station) }.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(modifier = Modifier.size(12.dp).clip(CircleShape).background(lineColor))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(station.nameEn, fontWeight = FontWeight.Medium)
                            Text(station.nameKn, fontSize = 14.sp, color = Color.Gray)
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Preview(showBackground = true)
@Composable
fun RouteScreenPreview() {
    NammaMetroTheme {
        RouteScreen {}
    }
}
