package com.example.activity2.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.activity2.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormIsian(
    onSubmitBtnClick: (String, String, String, String) -> Unit // ✅ Tambah NIM
) {
    var nim by remember { mutableStateOf("") }    // ✅ Tambah state NIM
    var nama by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }
    var selectedGender by remember { mutableStateOf("") }

    val jenisK = listOf(
        stringResource(id = R.string.laki_laki),
        stringResource(id = R.string.perempuan)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(id = R.string.home), color = Color.White) },
                colors = TopAppBarDefaults.mediumTopAppBarColors(
                    containerColor = colorResource(id = R.color.Blue)
                )
            )
        }
    ) { isiRuang ->
        Column(
            modifier = Modifier
                .padding(isiRuang)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // ✅ Input NIM
            OutlinedTextField(
                value = nim,
                singleLine = true,
                modifier = Modifier
                    .padding(top = 20.dp)
                    .width(250.dp),
                label = { Text(text = stringResource(id = R.string.nim)) },
                onValueChange = { nim = it }
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Input Nama
            OutlinedTextField(
                value = nama,
                singleLine = true,
                modifier = Modifier.width(250.dp),
                label = { Text(text = stringResource(id = R.string.nama_lengkap)) },
                onValueChange = { nama = it }
            )

            HorizontalDivider(
                modifier = Modifier
                    .padding(20.dp)
                    .width(250.dp),
                thickness = 1.dp,
                color = Color.Red
            )

            // Pilihan Gender
            Row {
                jenisK.forEach { item ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = selectedGender == item,
                            onClick = { selectedGender = item }
                        )
                        Text(text = item)
                    }
                }
            }

            HorizontalDivider(
                modifier = Modifier
                    .padding(20.dp)
                    .width(250.dp),
                thickness = 1.dp,
                color = Color.Red
            )

            // Input Alamat
            OutlinedTextField(
                value = alamat,
                singleLine = true,
                modifier = Modifier.width(250.dp),
                label = { Text(text = stringResource(id = R.string.alamat)) },
                onValueChange = { alamat = it }
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Tombol Submit
            Button(
                onClick = {
                    onSubmitBtnClick(nim, nama, alamat, selectedGender) // ✅ Kirim NIM juga
                }
            ) {
                Text(stringResource(id = R.string.submit))
            }
        }
    }
}
