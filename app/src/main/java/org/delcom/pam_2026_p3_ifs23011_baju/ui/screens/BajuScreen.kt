package org.delcom.pam_2026_p3_ifs23011_baju.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

// Pastikan import ini mengarah ke package proyek Anda
import org.delcom.pam_2026_p3_ifs23011_baju.data.DummyData
import org.delcom.pam_2026_p3_ifs23011_baju.data.BajuData
import org.delcom.pam_2026_p3_ifs23011_baju.helper.RouteHelper
import org.delcom.pam_2026_p3_ifs23011_baju.ui.components.BottomNavComponent
import org.delcom.pam_2026_p3_ifs23011_baju.ui.components.TopAppBarComponent
import org.delcom.pam_2026_p3_ifs23011_baju.ui.theme.DelcomTheme

@Composable
fun BajuScreen(
    navController: NavHostController,
) {
    // Muat data Baju
    var bajuList by remember { mutableStateOf(DummyData.getBajuData()) }
    var searchQuery by remember { mutableStateOf("") }

    fun onOpen(bajuName: String) {
        RouteHelper.to(
            navController = navController,
            destination = "baju/${bajuName}" // Menyesuaikan dengan route BajuDetail
        )
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Top App Bar
        TopAppBarComponent(
            navController = navController,
            title = "Koleksi Baju", showBackButton = false,
            withSearch = true,
            searchQuery = searchQuery,
            onSearchQueryChange = { query ->
                searchQuery = query
                bajuList = DummyData.getBajuData().filter {
                    it.nama
                        .lowercase()
                        .contains(query.lowercase())
                }
            }
        )
        // Content
        Box(
            modifier = Modifier
                .weight(1f)
        ) {
            BajuUI(
                bajuList = bajuList,
                onOpen = ::onOpen
            )
        }
        // Bottom Nav
        BottomNavComponent(navController = navController)
    }
}

@Composable
fun BajuUI(
    bajuList: List<BajuData>,
    onOpen: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(bajuList) { baju ->
            BajuItemUI(
                baju,
                onOpen
            )
        }
    }

    if(bajuList.isEmpty()){
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            shape = MaterialTheme.shapes.medium,
            elevation = CardDefaults.cardElevation(4.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Text(
                text = "Baju tidak ditemukan!",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )
        }
    }
}

@Composable
fun BajuItemUI(
    baju: BajuData,
    onOpen: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable {
                onOpen(baju.nama)
            },
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Image(
                painter = painterResource(id = baju.gambar),
                contentDescription = baju.nama,
                modifier = Modifier
                    .size(70.dp)
                    .clip(MaterialTheme.shapes.medium),
                contentScale = ContentScale.Crop // Fitur crop agar gambar baju tampil proporsional
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier
                    .weight(1f)
            ) {
                Text(
                    text = baju.nama,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = baju.deskripsi,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "Light Mode")
@Composable
fun PreviewBajuUI() {
    DelcomTheme {
        BajuUI(
            bajuList = DummyData.getBajuData(),
            onOpen = {}
        )
    }
}