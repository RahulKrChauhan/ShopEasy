package com.example.shopeasy.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shopeasy.model.Product
import com.example.shopeasy.repository.CartRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val repository: CartRepository
) : ViewModel(){

    val cartItems = repository.allCartItems

    fun addToCart(product: Product){
        viewModelScope.launch {
            repository.addToCart(product)
        }
    }

    fun removeFromCart(product: Product){
        viewModelScope.launch {
            repository.removeFromCart(product)
        }
    }

    fun clearCart(){
        viewModelScope.launch {
            repository.clearCart()
        }
    }
     fun calculateTotal(items: List<Product>): Double {
         return items.sumOf { it.price }

     }

}