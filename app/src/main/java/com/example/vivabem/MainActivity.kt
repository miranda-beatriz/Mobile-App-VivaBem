package com.example.vivabem

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.vivabem.ui.VivaBemApp
import com.example.vivabem.ui.theme.VivaBemTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VivaBemTheme {
                VivaBemApp()
            }
        }
    }
}
