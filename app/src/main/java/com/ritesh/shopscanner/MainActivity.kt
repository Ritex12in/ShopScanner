package com.ritesh.shopscanner

import com.ritesh.shopscanner.ui.theme.OytraInternalAppTheme
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ritesh.shopscanner.ui.navigation.AppNavGraph

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OytraInternalAppTheme {
                AppNavGraph()
            }
        }
    }
}