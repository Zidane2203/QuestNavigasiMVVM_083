package com.example.activity2

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HelloContent() {
    var coba by remember { mutableStateOf("") }
    var nama by remember { mutableStateOf("") }
    var passw by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Contoh TextField tanpa status",
            modifier = Modifier.padding(bottom = 8.dp),
            style = MaterialTheme.typography.bodyMedium
        )
        TextField(
            value = coba,
            onValueChange = { coba = it },
            label = { Text("Prodi") }
        )
        OutlinedTextField(
            value = nama,
            onValueChange = { nama = it },
            label = { Text("Nama") }
        )
        Spacer(modifier = Modifier.height(10.dp))
        TextField(
            value = passw,
            onValueChange = { passw = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
        )
    }
}

@Composable
fun Counter() {
    var count by remember { mutableStateOf(0) }

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Count : $count")
        Spacer(modifier = Modifier.height(30.dp))
        Button(onClick = { count++ }) {
            Text(text = "Increment Counter")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RememberSaveableExample() {
    var savedText by rememberSaveable { mutableStateOf("Initial Text") }

    Column {
        TextField(
            value = savedText,
            onValueChange = { savedText = it }
        )
        Text(text = "Text Entered: $savedText")
    }
}

@Composable
fun ContohRadioButton() {
    val jk = listOf("laki-laki", "perempuan", "lainnya")
    var pilihan by remember { mutableStateOf(jk[0]) }

    Column {
        Text("Pilih Jenis Kelamin", style = MaterialTheme.typography.titleMedium)

        jk.forEach { item ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(8.dp)
            ) {
                RadioButton(
                    selected = (item == pilihan),
                    onClick = { pilihan = item }
                )
                Text(
                    text = item,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }

        Text(
            text = "Tampilin : $pilihan",
            modifier = Modifier.padding(top = 16.dp)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormDataDiri() {
    var textNama by remember { mutableStateOf("") }
    var textAlamat by remember { mutableStateOf("") }
    var textJK by remember { mutableStateOf("") }

    var nama by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }
    var jenis by remember { mutableStateOf("") }

    val gender = listOf("Laki-laki", "Perempuan")

    Column(
        modifier = Modifier
            .padding(top = 50.dp)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = textNama,
            singleLine = true,
            shape = MaterialTheme.shapes.large,
            modifier = Modifier.width(250.dp),
            label = { Text(text = "Nama Lengkap") },
            onValueChange = { textNama = it }
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row {
            gender.forEach { item ->
                Row(
                    modifier = Modifier
                        .selectable(
                            selected = textJK == item,
                            onClick = { textJK = item }
                        )
                        .padding(end = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = textJK == item,
                        onClick = { textJK = item }
                    )
                    Text(item)
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = textAlamat,
            singleLine = true,
            modifier = Modifier.width(250.dp),
            label = { Text(text = "Alamat Lengkap") },
            onValueChange = { textAlamat = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            modifier = Modifier.fillMaxWidth(0.7f),
            enabled = textAlamat.isNotEmpty(),
            onClick = {
                nama = textNama
                alamat = textAlamat
                jenis = textJK
            }
        ) {
            Text(text = "Submit") // Atau bisa pakai stringResource(R.string.submit) jika ada
        }

        Spacer(modifier = Modifier.height(16.dp))

        HorizontalDivider(
            thickness = 1.dp,
            color = Color.Red,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        ElevatedCard(
            elevation = CardDefaults.cardElevation(defaultElevation = 16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.Black),
            modifier = Modifier
                .height(100.dp)
                .width(300.dp)
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text(text = "Nama: $nama", color = Color.White)
                Text(text = "Alamat: $alamat", color = Color.White)
                Text(text = "Jenis Kelamin: $jenis", color = Color.White)
            }
        }
    }
}
