package com.shopeasy.presentation.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Signup : Screen("signup")
    object Home : Screen("home")
    object ProductCatalog : Screen("catalog/{categoryId}") {
        fun createRoute(categoryId: String) = "catalog/$categoryId"
    }
    object ProductDetail : Screen("product/{productId}") {
        fun createRoute(productId: String) = "product/$productId"
    }
    object Search : Screen("search")
    object Cart : Screen("cart")
    object Checkout : Screen("checkout")
    object OrderSuccess : Screen("order_success/{orderId}") {
        fun createRoute(orderId: String) = "order_success/$orderId"
    }
    object Orders : Screen("orders")
    object OrderDetail : Screen("order/{orderId}") {
        fun createRoute(orderId: String) = "order/$orderId"
    }
    object Wishlist : Screen("wishlist")
    object Profile : Screen("profile")
    object Settings : Screen("settings")
    object AdminDashboard : Screen("admin")
    object AddProduct : Screen("admin/add_product")
}
