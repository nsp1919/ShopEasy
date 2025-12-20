package com.shopeasy.presentation.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.shopeasy.presentation.components.*
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToCategory: (String) -> Unit,
    onNavigateToProduct: (String) -> Unit,
    onNavigateToSearch: () -> Unit,
    onNavigateToCart: () -> Unit,
    onNavigateToWishlist: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToOrders: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    
    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "ShopEasy",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                },
                actions = {
                    IconButton(onClick = onNavigateToWishlist) {
                        Icon(
                            imageVector = Icons.Default.FavoriteBorder,
                            contentDescription = "Wishlist"
                        )
                    }
                    IconButton(onClick = onNavigateToCart) {
                        BadgedBox(
                            badge = {
                                if (uiState.cartItemCount > 0) {
                                    Badge { Text(uiState.cartItemCount.toString()) }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.ShoppingCart,
                                contentDescription = "Cart"
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToSearch,
                    icon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                    label = { Text("Search") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToOrders,
                    icon = { Icon(Icons.Default.LocalShipping, contentDescription = "Orders") },
                    label = { Text("Orders") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToProfile,
                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                    label = { Text("Profile") }
                )
            }
        }
    ) { padding ->
        if (uiState.isLoading) {
            LoadingIndicator()
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Search Bar - Clickable to navigate to Search
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                            .clickable(onClick = onNavigateToSearch)
                    ) {
                        SearchBar(
                            query = "",
                            onQueryChange = { },
                            onSearchClick = onNavigateToSearch,
                            readOnly = true,
                            placeholder = "Search products...",
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
                
                // Banner Carousel
                item {
                    BannerCarousel(
                        banners = uiState.banners,
                        onBannerClick = { }
                    )
                }
                
                // Categories
                item {
                    SectionHeader(title = "Categories")
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(uiState.categories) { category ->
                            CategoryCard(
                                category = category,
                                onClick = { onNavigateToCategory(category.id) }
                            )
                        }
                    }
                }
                
                // Special Offers
                if (uiState.discountedProducts.isNotEmpty()) {
                    item {
                        SectionHeader(
                            title = "🔥 Special Offers",
                            onSeeAllClick = { }
                        )
                    }
                    item {
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(uiState.discountedProducts) { product ->
                                ProductCard(
                                    product = product,
                                    onProductClick = { onNavigateToProduct(product.id) },
                                onAddToCartClick = { 
                                    viewModel.addToCart(product)
                                    scope.launch {
                                        snackbarHostState.showSnackbar(
                                            message = "${product.name} added to cart",
                                            duration = SnackbarDuration.Short
                                        )
                                    }
                                },
                                    onFavoriteClick = { viewModel.toggleFavorite(product.id, product.isFavorite) },
                                    modifier = Modifier.width(180.dp)
                                )
                            }
                        }
                    }
                }
                
                // Featured Products
                item {
                    SectionHeader(
                        title = "⭐ Featured",
                        onSeeAllClick = { }
                    )
                }
                item {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(uiState.featuredProducts) { product ->
                            ProductCard(
                                product = product,
                                onProductClick = { onNavigateToProduct(product.id) },
                                onAddToCartClick = { 
                                    viewModel.addToCart(product)
                                    scope.launch {
                                        snackbarHostState.showSnackbar(
                                            message = "${product.name} added to cart",
                                            duration = SnackbarDuration.Short
                                        )
                                    }
                                },
                                onFavoriteClick = { viewModel.toggleFavorite(product.id, product.isFavorite) },
                                modifier = Modifier.width(180.dp)
                            )
                        }
                    }
                }
                
                // New Arrivals
                item {
                    SectionHeader(
                        title = "🆕 New Arrivals",
                        onSeeAllClick = { }
                    )
                }
                item {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(uiState.newArrivals) { product ->
                            ProductCard(
                                product = product,
                                onProductClick = { onNavigateToProduct(product.id) },
                                onAddToCartClick = { 
                                    viewModel.addToCart(product)
                                    scope.launch {
                                        snackbarHostState.showSnackbar(
                                            message = "${product.name} added to cart",
                                            duration = SnackbarDuration.Short
                                        )
                                    }
                                },
                                onFavoriteClick = { viewModel.toggleFavorite(product.id, product.isFavorite) },
                                modifier = Modifier.width(180.dp)
                            )
                        }
                    }
                }
                
                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}
