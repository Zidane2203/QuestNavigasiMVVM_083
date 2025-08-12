package com.example.activity2

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.activity2.view.FormIsian
import com.example.activity2.view.TampilData
import java.net.URLEncoder
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

enum class Navigasi {
    Formulir,
    Detail
}

@Composable
fun DataApp(
    navController: NavHostController = rememberNavController()
) {
    Scaffold { isiRuang ->
        NavHost(
            navController = navController,
            startDestination = Navigasi.Formulir.name,
            modifier = Modifier.padding(isiRuang)
        ) {
            // Halaman Formulir
            composable(route = Navigasi.Formulir.name) {
                FormIsian { nim, nama, alamat, gender -> // ✅ NIM ditambahkan
                    val encodedNim = URLEncoder.encode(nim, StandardCharsets.UTF_8.toString())
                    val encodedNama = URLEncoder.encode(nama, StandardCharsets.UTF_8.toString())
                    val encodedAlamat = URLEncoder.encode(alamat, StandardCharsets.UTF_8.toString())
                    val encodedGender = URLEncoder.encode(gender, StandardCharsets.UTF_8.toString())

                    // ✅ NIM ikut dikirim di route
                    navController.navigate(
                        "${Navigasi.Detail.name}/$encodedNim/$encodedNama/$encodedAlamat/$encodedGender"
                    )
                }
            }

            // Halaman Detail/TampilData
            composable(
                route = "${Navigasi.Detail.name}/{nim}/{nama}/{alamat}/{gender}" // ✅ Route tambah nim
            ) { backStackEntry ->
                val nim = URLDecoder.decode(
                    backStackEntry.arguments?.getString("nim") ?: "",
                    StandardCharsets.UTF_8.toString()
                )
                val nama = URLDecoder.decode(
                    backStackEntry.arguments?.getString("nama") ?: "",
                    StandardCharsets.UTF_8.toString()
                )
                val alamat = URLDecoder.decode(
                    backStackEntry.arguments?.getString("alamat") ?: "",
                    StandardCharsets.UTF_8.toString()
                )
                val gender = URLDecoder.decode(
                    backStackEntry.arguments?.getString("gender") ?: "",
                    StandardCharsets.UTF_8.toString()
                )

                // ✅ NIM juga diteruskan ke TampilData
                TampilData(
                    nim = nim,
                    nama = nama,
                    alamat = alamat,
                    gender = gender,
                    onBackBtnClick = {
                        cancelAndBackToFormulir(navController)
                    }
                )
            }
        }
    }
}

private fun cancelAndBackToFormulir(
    navController: NavHostController
) {
    navController.popBackStack(Navigasi.Formulir.name, inclusive = false)
}
