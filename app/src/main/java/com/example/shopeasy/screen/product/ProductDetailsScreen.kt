package com.example.shopeasy.screen.product

import android.graphics.drawable.Icon
import android.widget.Space
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import com.example.shopeasy.R
import com.example.shopeasy.model.Product
import com.example.shopeasy.screen.navigation.Screens
import com.example.shopeasy.viewmodel.CartViewModel
import com.example.shopeasy.viewmodel.ProductDetailsViewModel

@Composable
fun ProductDetailsScreen(
    productId: String,
    productViewModel: ProductDetailsViewModel = hiltViewModel(),
    cartViewModel: CartViewModel = hiltViewModel()
){
    //fetch the product details when the screen is first display
    LaunchedEffect(productId){
        productViewModel.fetchProduct(productId)
    }


    // collect the product details from viewmodel
    val productState = productViewModel.product.collectAsState()
    val product = productState.value

    // Display the product details
    if (product == null){
        Text(text = "Product not found")
    }
    else{
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)){
            Image(
                painter = rememberAsyncImagePainter(
                    model = product.imageUrl),
                    contentScale = ContentScale.Crop,
                    contentDescription = "Product Image",
                modifier = Modifier.fillMaxWidth()
                    .height(300.dp)
                    .clip(RoundedCornerShape(12.dp))
                )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = product.name,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "₹${product.price}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = product.categoryId ?: "No Description Found",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

        }
        IconButton(
            onClick = {
                cartViewModel.addToCart(product)
            },
            modifier = Modifier.padding(16.dp)
                .background(color = MaterialTheme.colorScheme.primary,
                    shape = CircleShape
                )
        ) {
            Icon(
                imageVector = Icons.Default.ShoppingCart,
                contentDescription = "Add to Cart",
                tint = Color.White

            )
        }
    }
}

