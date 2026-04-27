package com.prestigemart.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.prestigemart.app.ui.composable.approot.PSTMApp
import com.prestigemart.app.ui.theme.PSTMAppTheme

class PSTMMainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PSTMAppTheme {
                PSTMApp()
            }
        }
    }
}