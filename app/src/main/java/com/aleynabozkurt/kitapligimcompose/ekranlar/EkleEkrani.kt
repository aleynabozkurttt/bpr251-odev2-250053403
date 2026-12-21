package com.aleynabozkurt.kitapligimcompose.ekranlar

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import com.aleynabozkurt.kitapligimcompose.*

@Composable
fun EkleEkrani(vm: KitapViewModel, kaydet: (Int) -> Unit) {
    var ad by remember { mutableStateOf("") }
    var yazar by remember { mutableStateOf("") }

    Column {
        TextField(ad, { ad = it }, label = { Text("Kitap adı") })
        TextField(yazar, { yazar = it }, label = { Text("Yazar") })

        Button(onClick = {
            kaydet(vm.ekle(ad, yazar, "Roman", 100))
        }, enabled = ad.isNotBlank() && yazar.isNotBlank()) {
            Text("Kaydet")
        }
    }
}
