package com.example.arshoppingapp.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.arshoppingapp.data.Product
import com.example.arshoppingapp.data.ProductRepository
import coil.compose.AsyncImage

@Composable
fun ProductListScreen(navController: NavController) {
    var products by remember { mutableStateOf(emptyList<Product>()) }
    val repository = ProductRepository()

    LaunchedEffect(Unit) {
        repository.getProducts { fetchedProducts ->
            products = fetchedProducts
        }
    }

    LazyColumn {
        items(products) { product ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                onClick = { navController.navigate("ar_view/${product.modelUrl}") }
            ) {
                Column {
                    AsyncImage(model = product.imageUrl, contentDescription = product.name)
                    Text(text = product.name)
                    Text(text = "$${product.price}")
                }
            }
        }
    }
}

