package com.example.arshoppingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.arshoppingapp.ar.ARViewScreen
import com.example.arshoppingapp.ui.theme.ARShoppingAppTheme
import com.example.arshoppingapp.view.ProductListScreen
import androidx.navigation.compose.composable
import com.google.firebase.FirebaseApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ARShoppingAppTheme {
                FirebaseApp.initializeApp(this)
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "product_list") {
                    composable("product_list") { ProductListScreen(navController) }
                    composable("ar_view/{modelUrl}") { backStackEntry ->
                        val modelUrl = backStackEntry.arguments?.getString("modelUrl") ?: ""
                        ARViewScreen(modelUrl)
                    }
                }
            }
        }
    }
}
