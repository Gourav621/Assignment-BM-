package com.example.assignment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.assignment.presentataion.HomeScreen
import com.example.assignment.presentataion.ProductDetailScreen
import com.example.assignment.viewModel.ProductViewModel
import com.example.assignment.ui.theme.AssignmentTheme

class MainActivity : ComponentActivity() {

    private val viewModel: ProductViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AssignmentTheme {
                val navController = rememberNavController()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "home",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        // Home Screen Route
                        composable("home") {
                            HomeScreen(navController, viewModel)
                        }

                        // Detail Screen Route
                        composable("detail/{productId}") { backStackEntry ->
                            val productId = backStackEntry.arguments
                                ?.getString("productId")
                                ?.toIntOrNull() ?: 0
                            ProductDetailScreen(
                                productId = productId, 
                                viewModel = viewModel, 
                                onBackClick = { navController.popBackStack() },
                                onProductClick = { newId -> 
                                    navController.navigate("detail/$newId") {
                                        // Optional: pop up to avoid deep back stack
                                        popUpTo("home") { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
