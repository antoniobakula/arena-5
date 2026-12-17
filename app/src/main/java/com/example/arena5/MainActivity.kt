package com.example.arena5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // slika ide i ispod statusne trake
        setContent {
            WelcomeScreen(
                onPrijavaClick = { /* sljedeći korak: ekran za prijavu */ },
                onRegistracijaClick = { /* sljedeći korak: ekran za registraciju */ }
            )
        }
    }
}
