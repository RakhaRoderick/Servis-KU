package com.rakha.servisku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.rakha.servisku.ui.ServisScreen
import com.rakha.servisku.ui.theme.ServisKuTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ServisKuTheme {
                ServisScreen()
            }
        }
    }
}
