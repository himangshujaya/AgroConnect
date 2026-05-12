package com.example.agroconnect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.agroconnect.navigation.AgroNavGraph
import com.example.agroconnect.ui.theme.AgroConnectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AgroConnectTheme { AgroNavGraph() }
        }
    }
}
