package com.aleynabozkurt.kitapligimcompose

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.*

class KitapViewModel : ViewModel() {
    val kitaplar = mutableStateListOf(
        Kitap(1, "Nutuk", "Mustafa Kemal Atatürk", "Tarih", 600),
        Kitap(2, "Mücella", "Nazan Bekiroğlu", "Roman", 300),
        Kitap(3, "Kozmos", "Carl Sagan", "Bilim", 400, 100),
        Kitap(4, "Göktürkler", "Ahmet Taşağıl", "Tarih", 250, 120),
        Kitap(5, "Kürk Mantolu Madonna", "Sabahattin Ali", "Roman", 160, 160, 5),
        Kitap(6, "Simyacı", "Paulo Coelho", "Roman", 180, 180, 4),
        Kitap(7, "Sapiens", "Yuval Noah Harari", "Tarih", 400),
        Kitap(8, "Zamanın Kısa Tarihi", "Stephen Hawking", "Bilim", 250)
    )

    var seciliTur by mutableStateOf("Tümü")
    private var yeniId = 9

    fun bul(id: Int) = kitaplar.find { it.id == id }

    fun ekle(ad: String, yazar: String, tur: String, sayfa: Int): Int {
        val id = yeniId++
        kitaplar.add(Kitap(id, ad, yazar, tur, sayfa))
        return id
    }

    fun guncelle(id: Int, sayfa: Int) {
        val i = kitaplar.indexOfFirst { it.id == id }
        if (i >= 0 && sayfa in 0..kitaplar[i].sayfaSayisi) {
            val k = kitaplar[i]
            kitaplar[i] = k.copy(
                okunanSayfa = sayfa,
                puan = if (sayfa == k.sayfaSayisi) k.puan else null
            )
        }
    }

    fun puanVer(id: Int, puan: Int) {
        val i = kitaplar.indexOfFirst { it.id == id }
        if (i >= 0 && puan in 1..5 &&
            kitaplar[i].okunanSayfa == kitaplar[i].sayfaSayisi) {
            kitaplar[i] = kitaplar[i].copy(puan = puan)
        }
    }

    fun sil(id: Int) {
        kitaplar.removeAll { it.id == id }
    }
}
