package com.example.shopeasy.repository

import android.util.Log
import com.example.shopeasy.model.Category
import com.example.shopeasy.model.Product
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirestoreRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {

    //  Categories Flow
    fun getCategoriesFlow(): Flow<List<Category>> = callbackFlow {

        val listenerRegistration = firestore
            .collection("categories")
            .addSnapshotListener { snapshot, error ->

                if (error != null) {
                    Log.e("Firestore", "Error fetching categories", error)
                    return@addSnapshotListener
                }

                val categories = snapshot?.toObjects(Category::class.java) ?: emptyList()
                trySend(categories)
            }

        awaitClose { listenerRegistration.remove() }
    }

    //  Products by Category
    suspend fun getProductsByCategory(categoryId: String): List<Product> {
        return try {
            val result = firestore.collection("products")
                .whereEqualTo("categoryId", categoryId)
                .get()
                .await()

            val products = result.toObjects(Product::class.java)

            Log.d("Firestore", "Mapped products: $products")

            products

        } catch (e: Exception) {
            Log.e("Firestore", "Error fetching products", e)
            emptyList()
        }
    }

    suspend fun getProductById(productId: String): Product? {
        return try {
            val result = firestore.collection("products")
                .document(productId)
                .get()
                .await()

            result.toObject(Product::class.java)
        }catch (e: Exception){
            null
        }
    }

    suspend fun getAllProductsInFirestore(): List<Product> {
        return try {
            val allProducts = firestore.collection("products")
                .get()
                .await()
                 .documents
                .mapNotNull { it.toObject(Product::class.java) }

            allProducts
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun searchProducts(query: String): List<Product> {
        return try {
            val searchQuery = query.lowercase()

            val allProducts = firestore.collection("products")
                .get()
                .await()
                .documents
                .mapNotNull { it.toObject(Product::class.java) }

            allProducts.filter { product ->
                product.name.lowercase().contains(searchQuery)
            }


        }catch (e: Exception) {
            Log.e("TAGY", "Error searching products: ${e.message}")
            emptyList()
        }



    }

}