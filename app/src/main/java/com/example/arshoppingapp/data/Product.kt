package com.example.arshoppingapp.data

data class Product(
    val id: String = "",
    val name: String = "",
    val price: Double = 0.0,
    val imageUrl: String = "",
    val modelUrl: String = "" // URL of the 3D model
)