package org.delcom.pam_2026_p3_ifs23011_baju.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

// Pastikan import mengarah ke package Baju Anda
import org.delcom.pam_2026_p3_ifs23011_baju.helper.ConstHelper
import org.delcom.pam_2026_p3_ifs23011_baju.ui.screens.HomeScreen
import org.delcom.pam_2026_p3_ifs23011_baju.ui.screens.BajuDetailScreen
import org.delcom.pam_2026_p3_ifs23011_baju.ui.screens.BajuScreen
import org.delcom.pam_2026_p3_ifs23011_baju.ui.screens.ProfileScreen

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun UIApp(
    navController: NavHostController = rememberNavController(),
) {
    Scaffold { _ ->
        NavHost(
            navController = navController,
            startDestination = ConstHelper.RouteNames.Home.path,
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF7F8FA))

        ) {
            // Home
            composable(
                route = ConstHelper.RouteNames.Home.path,
            ) { _ ->
                HomeScreen(
                    navController = navController,
                )
            }

            // Profile
            composable(
                route = ConstHelper.RouteNames.Profile.path,
            ) { _ ->
                ProfileScreen(
                    navController = navController,
                )
            }

            // Baju (Sebelumnya Plants)
            composable(
                route = ConstHelper.RouteNames.Baju.path,
            ) { _ ->
                BajuScreen(
                    navController = navController,
                )
            }

            // Baju Detail (Sebelumnya Plants Detail)
            composable(
                route = ConstHelper.RouteNames.BajuDetail.path,
                arguments = listOf(
                    navArgument("name") { type = NavType.StringType },
                )
            ) { backStackEntry ->
                val bajuName = backStackEntry.arguments?.getString("name") ?: ""

                BajuDetailScreen(
                    navController = navController,
                    bajuName = bajuName
                )
            }
        }
    }
}