package com.aleynabozkurt.kitapligimcompose.ekranlar

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import com.aleynabozkurt.kitapligimcompose.*

@Composable
fun ListeEkrani(vm: KitapViewModel, sec: (Int) -> Unit, ekle: () -> Unit) {
    val liste = vm.kitaplar.filter {
        vm.seciliTur == "Tümü" || it.tur == vm.seciliTur
    }

    Column {
        Row {
            listOf("Tümü", "Roman", "Tarih", "Bilim").forEach {
                FilterChip(
                    selected = vm.seciliTur == it,
                    onClick = { vm.seciliTur = it },
                    label = { Text(it) }
                )
            }
        }

        Text("${liste.size} kitap")

        Button(onClick = ekle) {
            Text("Kitap ekle")
        }

        LazyColumn(Modifier.weight(1f)) {
            items(liste, key = { it.id }) {
                TextButton(onClick = { sec(it.id) }) {
                    Text("${it.ad} - ${it.yazar}")
                }
            }
        }

        Text("BPR251 Ödev 2 | Aleyna Bozkurt | 250053403")
    }
}
