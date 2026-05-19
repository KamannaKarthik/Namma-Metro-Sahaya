package com.example.namma_metro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.namma_metro.ui.MainScreen
import com.example.namma_metro.ui.theme.NammaMetroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NammaMetroTheme {
                MainScreen()
            }
        }
    }
}
