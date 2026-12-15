package com.aleynabozkurt.kitapligimcompose

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("ODEV", "BPR251 Ödev 2 | Aleyna Bozkurt | 250053403")
        setContent {
            MaterialTheme {
                KitapligimNavHost()
            }
        }
    }
}
