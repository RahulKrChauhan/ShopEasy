package com.example.shopeasy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.shopeasy.screen.cart.CartScreen
import com.example.shopeasy.screen.categories.CategoryScreen
import com.example.shopeasy.screen.home.HomeScreen
import com.example.shopeasy.screen.navigation.Screens
import com.example.shopeasy.screen.product.ProductDetailsScreen
import com.example.shopeasy.screen.product.ProductScreen
import com.example.shopeasy.screen.profile.LoginScreen
import com.example.shopeasy.screen.profile.ProfileScreen
import com.example.shopeasy.screen.profile.SignUpScreen
import com.example.shopeasy.ui.theme.ShopEasyTheme
import com.example.shopeasy.viewmodel.AuthViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            ShopEasyTheme {


                // navigating system
                val navController = rememberNavController()

                //AuthView model
                val authViewModel : AuthViewModel = hiltViewModel()

                //properly observe the state
                val isLoggedIn by remember {
                    derivedStateOf {
                        authViewModel.isLoggedIn
                    }
                }



                NavHost(
                    navController = navController,
                    startDestination = Screens.Home.route
                ) {

                    composable(Screens.Home.route) {
                        HomeScreen(
                            navController = navController,
                            onProfileClick = {
                                navController.navigate(Screens.Profile.route)
                            },
                            onCartClick = {
                                navController.navigate(Screens.Cart.route)
                            }
                        )
                    }

                    composable(Screens.Cart.route) {
                        CartScreen(navController)
                    }



                    composable(Screens.Profile.route) {
                        ProfileScreen(navController, onSignOut = {
                            authViewModel.signOut()
                            navController.navigate(Screens.Login.route)
                        })
                    }


                    composable(Screens.Categories.route) {
                        CategoryScreen(navController,
                            onCartClick = {
                                navController.navigate(Screens.Cart.route)
                            },
                            onProfileClick = {
                               // Switch for logging in or display profile
                                if (isLoggedIn) {
                                    navController.navigate(Screens.Profile.route)
                                } else {
                                    navController.navigate(Screens.Login.route)
                                }

                            }
                            )
                    }

                    composable(Screens.ProductDetails.route) {
                        val productId = it.arguments?.getString("productId")
                        if (productId != null) {
                            ProductDetailsScreen(productId)
                        }
                    }

                    composable(Screens.ProductList.route) {
                        val categoryId = it.arguments?.getString("categoryId")
                        if (categoryId != null) {
                            ProductScreen(categoryId, navController)
                        }
                    }

                    composable(Screens.SignUp.route) {
                        SignUpScreen(
                            onNavigateToLogin = {
                                navController.navigate(Screens.Login.route)
                            },
                            onSignUpSuccess = {
                                navController.navigate(Screens.Home.route)
                            }
                        )
                    }

                    composable(Screens.Login.route) {
                        LoginScreen(
                            onNavigateToSignUp = {
                                navController.navigate(Screens.SignUp.route)
                            },
                            onLoginSuccess = {
                                navController.navigate(Screens.Categories.route)
                            }
                        )
                    }
                }
            }
        }
    }
}