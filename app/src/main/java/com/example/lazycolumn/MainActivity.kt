package com.example.lazycolumn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val navController = rememberNavController()

                NavHost(navController, startDestination = "list") {
                    composable("list") {
                        PengunjungListScreen(navController)
                    }
                    composable(
                        "detail/{nama}/{email}/{jabatan}/{foto}",
                        arguments = listOf(
                            navArgument("nama") { type = NavType.StringType },
                            navArgument("email") { type = NavType.StringType },
                            navArgument("jabatan") { type = NavType.StringType },
                            navArgument("foto") { type = NavType.IntType }
                        )
                    ) { backStackEntry ->
                        val nama = backStackEntry.arguments?.getString("nama") ?: ""
                        val email = backStackEntry.arguments?.getString("email") ?: ""
                        val jabatan = backStackEntry.arguments?.getString("jabatan") ?: ""
                        val foto = backStackEntry.arguments?.getInt("foto") ?: 0

                        DetailScreen(nama, email, jabatan, foto, navController)
                    }
                }
            }
        }
    }
}
