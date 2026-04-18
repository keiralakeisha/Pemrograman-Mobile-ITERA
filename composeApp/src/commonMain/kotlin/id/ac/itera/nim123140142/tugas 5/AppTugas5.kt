package id.ac.itera.nim123140142.tugas5

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

// Warna Pastel Keira
val PinkPastel = Color(0xFFFFD1DC)
val MintPastel = Color(0xFFB2E2F2)
val LavenderPastel = Color(0xFFE0BBE4)
val BgPink = Color(0xFFFFF5F7)

@Composable
fun AppTugas5() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = PinkPastel) {
                NavigationBarItem(
                    selected = true,
                    onClick = { navController.navigate("home") },
                    icon = { Icon(Icons.Filled.Home, contentDescription = "Beranda") },
                    label = { Text("Beranda") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("about") },
                    icon = { Icon(Icons.Filled.Person, contentDescription = "Tentang") },
                    label = { Text("Tentang") }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier
                .padding(innerPadding)
                .background(BgPink)
        ) {
            // Halaman 1: Beranda
            composable("home") {
                HomeScreen(onItemClick = { id -> navController.navigate("detail/$id") })
            }

            // Halaman 2: Detail
            composable(
                route = "detail/{itemName}",
                arguments = listOf(navArgument("itemName") { type = NavType.StringType })
            ) { backStackEntry ->
                val name = backStackEntry.arguments?.getString("itemName") ?: "Item"
                DetailScreen(name = name, onBack = { navController.popBackStack() })
            }

            // Halaman 3: Tentang
            composable("about") {
                AboutScreen()
            }
        }
    }
}

@Composable
fun HomeScreen(onItemClick: (String) -> Unit) {
    val items = listOf("Katalog Pink", "Katalog Mint", "Katalog Lavender")

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Daftar Koleksi Pastel",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(items) { item ->
                Card(
                    onClick = { onItemClick(item) },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(MintPastel, RoundedCornerShape(8.dp))
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(item, fontWeight = FontWeight.Medium)
                    }
                }
            }
        }
    }
}

@Composable
fun DetailScreen(name: String, onBack: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Filled.Favorite,
            contentDescription = "Favorit",
            tint = PinkPastel,
            modifier = Modifier.size(100.dp)
        )
        Text("Anda memilih: $name", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onBack,
            colors = ButtonDefaults.buttonColors(containerColor = LavenderPastel)
        ) {
            Text("Kembali", color = Color.Black)
        }
    }
}

@Composable
fun AboutScreen() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            text = "Halaman Tentang\nTugas 5 Navigasi",
            textAlign = TextAlign.Center,
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Gray
        )
    }
}