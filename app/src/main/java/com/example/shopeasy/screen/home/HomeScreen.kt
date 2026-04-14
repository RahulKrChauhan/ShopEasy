package com.example.shopeasy.screen.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.shopeasy.R
import com.example.shopeasy.model.Category
import com.example.shopeasy.model.Product
import com.example.shopeasy.screen.navigation.Screens
import com.example.shopeasy.viewmodel.CategoryViewModel
import com.example.shopeasy.viewmodel.ProductViewModel
import com.example.shopeasy.viewmodel.SearchViewModel

@Composable
fun HomeScreen(navController: NavController,
               onProfileClick: () -> Unit,
               onCartClick: () -> Unit,
               productViewModel: ProductViewModel = hiltViewModel(),
               categoryViewModel: CategoryViewModel = hiltViewModel(),
               searchViewModel: SearchViewModel = hiltViewModel()
) {

    Scaffold(
        topBar = { MyTopAppBar(onProfileClick,onCartClick) },
        bottomBar = { BottomNavigationBar(navController) }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            val searchQuery = remember { mutableStateOf("") }
            val focusManager = LocalFocusManager.current

            // 🔍 SearchBar
            SearchBar(
                query = searchQuery.value,
                onQueryChange = { searchQuery.value = it },
                onSearch = {
                    searchViewModel.searchProducts(searchQuery.value)
                    focusManager.clearFocus()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )

            // Search Result Section
            if (searchQuery.value.isNotBlank()){
                SearchResultSection(
                    navController = navController,
                    searchViewModel = searchViewModel
                )
            }


            // 📂 Categories Title
            SectionTitle(
                title = "Categories",
                actionText = "See All",
                onActionClick = {
                    navController.navigate(Screens.Categories.route)

                }
            )

            // mock the categories
            val categoriesState = categoryViewModel.categories.collectAsState()
            val categories = categoriesState.value


            val selectedCategory = remember { mutableStateOf(0) }

            // 📂 Categories List
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories.size) {
                    CategoryChip(
                        icon = categories[it].iconUrl,
                        text = categories[it].name,
                        isSelected = selectedCategory.value == it,
                        onClick = {
                            selectedCategory.value = categories[it].id
                            /* Do the navigation logic */
                            navController.navigate(
                                Screens.ProductList.createRoute(selectedCategory.value.toString())
                            )

                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Featured Section
            SectionTitle(
                title = "Featured Products",
                actionText = "See All",
                onActionClick = {
                    navController.navigate(Screens.Categories.route)
                }
            )


            // fetch product when screen is first display

            productViewModel.getAllProducts()
            val allProductsState = productViewModel.allProducts.collectAsState()
            val allProductsFound = allProductsState.value


            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(allProductsFound){product ->
                    FeaturedProductCard(product) {
                        // Handle product click
                        navController.navigate(
                            Screens.ProductDetails.createRoute(product.id)
                        )
                    }

                }
            }

        }
    }
}