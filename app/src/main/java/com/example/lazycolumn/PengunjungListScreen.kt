package com.example.lazycolumn

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PengunjungListScreen(navController: NavHostController) {
    val pengunjungList = listOf(
        Pengunjung("Valentino Willy", "valen@ub.ac.id", "Mahasiswa", R.drawable.photo_1),
        Pengunjung("Siti Nuraini", "siti@mail.com", "Dosen", R.drawable.photo_2),
        Pengunjung("Rina Oktavia", "andi@ub.ac.id", "Mahasiswa", R.drawable.photo_3),
        Pengunjung("Dewi Rahma", "dewi@mail.com", "Pustakawan", R.drawable.photo_4),
        Pengunjung("Danica Selene", "budi@mail.com", "Mahasiswa", R.drawable.photo_5),
        Pengunjung("Andi Wijaya", "rina@mail.com", "Staff", R.drawable.photo_6),
        Pengunjung("Alivia Cindy", "fikri@mail.com", "Mahasiswa", R.drawable.photo_7),
        Pengunjung("Ahmad Fikri", "lisa@mail.com", "Mahasiswa", R.drawable.photo_8),
        Pengunjung("Ayu Cindy", "hendra@mail.com", "Dosen", R.drawable.photo_9),
        Pengunjung("Kirana Amelia", "lutfi@class.com", "Dosen", R.drawable.photo_10)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Daftar Pengunjung Perpustakaan") }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            items(pengunjungList) { pengunjung ->
                PengunjungCard(pengunjung) {
                    navController.navigate(
                        "detail/${pengunjung.nama}/${pengunjung.email}/${pengunjung.jabatan}/${pengunjung.avatarResId}"
                    )
                }
            }
        }
    }
}

@Composable
fun PengunjungCard(p: Pengunjung, onClick: () -> Unit) {
    ElevatedCard(
        onClick = onClick,
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.elevatedCardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter = painterResource(id = p.avatarResId),
                contentDescription = "Foto ${p.nama}",
                modifier = Modifier
                    .size(64.dp),
                contentScale = ContentScale.Crop
            )

            Column {
                Text(text = p.nama, style = MaterialTheme.typography.titleMedium)
                Text(text = p.email, style = MaterialTheme.typography.bodySmall)
                Text(text = p.jabatan, style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}
