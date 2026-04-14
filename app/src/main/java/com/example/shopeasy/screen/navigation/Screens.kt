package com.example.shopeasy.screen.navigation

sealed class Screens(val route: String) {

    object Cart : Screens("cart")   // ✅ FIXED lowercase

    object ProductDetails : Screens("product_detail/{productId}") {
        fun createRoute(productId: String) = "product_detail/$productId"
    }



    object ProductList : Screens("product_list/{categoryId}") {
        fun createRoute(categoryId: String) = "product_list/$categoryId"
    }

    object Categories : Screens("categories")   // ✅ FIXED (MAIN ISSUE)

    object Login : Screens("login")   // ✅ FIXED

    object SignUp : Screens("signup") // ✅ FIXED

    object Profile : Screens("profile")   // ✅ FIXED

    object Home : Screens("home")     // ✅ FIXED
}