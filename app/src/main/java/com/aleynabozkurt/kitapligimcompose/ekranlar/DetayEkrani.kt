package com.aleynabozkurt.kitapligimcompose.ekranlar

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import com.aleynabozkurt.kitapligimcompose.*

@Composable
fun DetayEkrani(vm: KitapViewModel, id: Int, geri: () -> Unit) {
    val k = vm.bul(id)
    if (k == null) {
        Text("Kitap bulunamadı")
        return
    }

    Column {
        Text(k.ad)
        Text(k.yazar)
        Text("${k.okunanSayfa}/${k.sayfaSayisi}")

        Button(onClick = { vm.guncelle(id, k.sayfaSayisi) }) {
            Text("Okundu")
        }

        Button(onClick = {
            vm.sil(id)
            geri()
        }) {
            Text("Sil")
        }
    }
}
