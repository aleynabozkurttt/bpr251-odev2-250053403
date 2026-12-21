package com.aleynabozkurt.kitapligimcompose.bilesenler

import androidx.compose.runtime.Composable
import androidx.compose.material3.*
import com.aleynabozkurt.kitapligimcompose.Kitap

@Composable
fun KitapKarti(k: Kitap) {
    Card {
        Text(k.ad)
        Text(k.yazar)
        Text(k.tur)
    }
}
