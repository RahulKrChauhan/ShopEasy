package com.example.shopeasy.repository

import android.util.Log
import android.widget.Toast
import com.example.shopeasy.model.Product
import com.example.shopeasy.room.CartDao
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

// Act as bridge b/w viewmodel and room DB
class CartRepository @Inject constructor(
    private val cartDao: CartDao

){

    val allCartItems: Flow<List<Product>> = cartDao.getAllCartItems()

    suspend fun addToCart(product: Product){
        val existingItem = cartDao.getCartItemById(product.id)
        if(existingItem != null){
            Log.v("TAGY", "Item already exists in cart")
            cartDao.updateCartItem(product)
        }
        else{
            cartDao.insertCartItem(product)
            Log.v("TAGY", "Item added to cart")
        }
    }

    suspend fun removeFromCart(product: Product){
        cartDao.deleteCartItem(product)
        Log.v("TAGY", "Item removed from cart")
    }

    suspend fun clearCart() {
        cartDao.clearCart()
    }


}
