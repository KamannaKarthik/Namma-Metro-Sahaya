package com.example.namma_metro.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Warning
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
import com.example.namma_metro.ui.theme.NammaMetroTheme

@Composable
fun VisualGuideScreen(path: List<Station>, onBack: () -> Unit) {
    var currentStep by remember { mutableIntStateOf(0) }
    val currentStation = path[currentStep]
    val lineColor = if (currentStation.lines.contains(MetroLine.PURPLE)) Color(0xFF6A1B9A) else Color(0xFF2E7D32)

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        // App Bar
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.primary,
            shadowElevation = 4.dp
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = null, tint = Color.White)
                }
                Text(
                    "Step Guide",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    modifier = Modifier.padding(start = 16.dp)
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    "${currentStep + 1} / ${path.size}",
                    color = Color.White.copy(alpha = 0.8f),
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Stepper Progress
        LinearProgressIndicator(
            progress = (currentStep + 1).toFloat() / path.size,
            modifier = Modifier.fillMaxWidth().height(8.dp),
            color = Color(0xFFFFD700),
            trackColor = Color.LightGray.copy(alpha = 0.3f)
        )

        Column(modifier = Modifier.padding(24.dp).fillMaxSize()) {
            // Station Indicator
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(24.dp).clip(CircleShape).background(lineColor))
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = currentStation.nameEn,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = currentStation.nameKn,
                        fontSize = 24.sp,
                        color = Color.Gray
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Main Visual Area
            Card(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp).fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    // Placeholder for visual guide image
                    Surface(
                        modifier = Modifier.fillMaxWidth().weight(0.7f).clip(RoundedCornerShape(16.dp)),
                        color = Color(0xFFF0F0F0)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    "Visual Instruction Photo",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = Color.Gray
                                )
                                Text(
                                    "ನಿಲ್ದಾಣದ ಮಾರ್ಗದರ್ಶಿ ಚಿತ್ರ",
                                    fontSize = 12.sp,
                                    color = Color.LightGray
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Instruction Text
                    Surface(
                        color = if (currentStation.isInterchange) Color(0xFFFFEB3B).copy(alpha = 0.3f) else Color.Transparent,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            if (currentStation.isInterchange) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Warning, contentDescription = null, tint = Color(0xFFD32F2F))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        "INTERCHANGE",
                                        fontWeight = FontWeight.Black,
                                        color = Color(0xFFD32F2F)
                                    )
                                }
                                Text(
                                    "Look for Green/Purple line signs!",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    "ಹಸಿರು/ನೇರಳೆ ಮಾರ್ಗದ ಫಲಕಗಳನ್ನು ನೋಡಿ!",
                                    fontSize = 14.sp,
                                    color = Color(0xFFD32F2F),
                                    textAlign = TextAlign.Center
                                )
                            } else {
                                Text(
                                    text = if (currentStep == 0) "Begin your journey here" else "Continue following the platform",
                                    style = MaterialTheme.typography.titleMedium,
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = if (currentStep == 0) "ನಿಮ್ಮ ಪ್ರಯಾಣವನ್ನು ಇಲ್ಲಿ ಪ್ರಾರಂಭಿಸಿ" else "ವೇದಿಕೆಯಲ್ಲೇ ಮುಂದುವರಿಯಿರಿ",
                                    fontSize = 14.sp,
                                    color = Color.Gray,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Navigation Buttons
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                OutlinedButton(
                    onClick = { if (currentStep > 0) currentStep-- },
                    enabled = currentStep > 0,
                    modifier = Modifier.weight(1f).height(56.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text("PREVIOUS", fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Button(
                    onClick = { if (currentStep < path.size - 1) currentStep++ },
                    enabled = currentStep < path.size - 1,
                    modifier = Modifier.weight(1f).height(56.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(if (currentStep == path.size - 1) "ARRIVED" else "NEXT", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VisualGuideScreenPreview() {
    NammaMetroTheme {
        VisualGuideScreen(path = MetroNetwork.stations.take(3), onBack = {})
    }
}
