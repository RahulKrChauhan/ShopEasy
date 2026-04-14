package com.example.shopeasy.screen.product

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.shopeasy.R
import com.example.shopeasy.model.Product
import com.example.shopeasy.screen.navigation.Screens
import com.example.shopeasy.viewmodel.CartViewModel
import com.example.shopeasy.viewmodel.ProductViewModel

@Composable
fun ProductScreen(
    categoryId: String,
    navController: NavController,
    productViewModel: ProductViewModel = hiltViewModel(),
    cartViewModel: CartViewModel = hiltViewModel()
){
    // fetch product from the viewmodel
    LaunchedEffect(categoryId) {
        productViewModel.fetchProducts(categoryId)
    }


    // collect products from viewmodel
    val productsState = productViewModel.products.collectAsState()
    val products = productsState.value


    // Display the products
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = "Products of Category ID: $categoryId",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(16.dp)
        )

        // if there is no product
        if(products.isEmpty()){
            Text(
                text = "No Products Found",
                modifier = Modifier.padding(16.dp)
            )
        }else{
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(8.dp)
            ) {
                items(products){products ->
                    ProductItem(product = products,

                        //navigate to product detail using id
                        onClick = {
                            navController.navigate(Screens.ProductDetails.createRoute(products.id))
                        },
                        onAddToCart = {
                            // add to cart
                            cartViewModel.addToCart(products)
                            Log.v("TAGY", "Item added to cart")
                        }
                    )

                }
            }
        }
    }
}