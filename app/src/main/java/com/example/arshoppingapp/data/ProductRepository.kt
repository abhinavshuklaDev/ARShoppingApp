package com.example.arshoppingapp.data

import com.google.firebase.firestore.FirebaseFirestore


class ProductRepository {
    private val fireStore = FirebaseFirestore.getInstance()

    fun getProducts(onResult: (List<Product>) -> Unit) {
        fireStore.collection("products").get()
            .addOnSuccessListener { result ->
                val products = result.documents.map { it.toObject(Product::class.java)!! }
                onResult(products)
            }
    }
}
