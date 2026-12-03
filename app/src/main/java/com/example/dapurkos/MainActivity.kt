package com.example.dapurkos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import com.example.dapurkos.theme.*
import com.example.dapurkos.ui.DapurKosApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = KosGreen,
                    secondary = KosOrange,
                    background = KosCream,
                    surface = KosCard,
                    onBackground = KosDark,
                    onSurface = KosDark
                )
            ) {
                DapurKosApp()
            }
        }
    }
}
