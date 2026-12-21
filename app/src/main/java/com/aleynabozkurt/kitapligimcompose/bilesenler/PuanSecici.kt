package com.aleynabozkurt.kitapligimcompose.bilesenler

import androidx.compose.runtime.Composable
import androidx.compose.material3.*

@Composable
fun PuanSecici(sec: (Int) -> Unit) {
    Button(onClick = { sec(5) }) {
        Text("5 yıldız")
    }
}
