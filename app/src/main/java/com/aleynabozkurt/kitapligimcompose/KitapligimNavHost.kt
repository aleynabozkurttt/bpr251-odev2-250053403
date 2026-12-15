package com.aleynabozkurt.kitapligimcompose

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import androidx.navigation.toRoute
import com.aleynabozkurt.kitapligimcompose.ekranlar.*

@Composable
fun KitapligimNavHost() {
    val nav = rememberNavController()
    val vm: KitapViewModel = viewModel()

    NavHost(nav, startDestination = ListeRota) {
        composable<ListeRota> {
            ListeEkrani(vm,
                { nav.navigate(DetayRota(it)) },
                { nav.navigate(EkleRota) })
        }

        composable<DetayRota> {
            DetayEkrani(vm, it.toRoute<DetayRota>().kitapId) {
                nav.popBackStack()
            }
        }

        composable<EkleRota> {
            EkleEkrani(vm) { id ->
                nav.navigate(DetayRota(id)) {
                    popUpTo<ListeRota>()
                }
            }
        }
    }
}
