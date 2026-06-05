package com.budakattusante.presentation.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Login : Screen("login")
    data object RoleSelection : Screen("role_selection")
    data object BuyerHome : Screen("buyer_home")
    data object LeaderDashboard : Screen("leader_dashboard")
    data object Catalog : Screen("catalog")
    data object ProductDetail : Screen("product_detail/{productId}") {
        fun createRoute(productId: String) = "product_detail/$productId"
    }
    data object PreOrder : Screen("pre_order/{productId}") {
        fun createRoute(productId: String) = "pre_order/$productId"
    }
    data object MyOrders : Screen("my_orders")
    data object OrderDetail : Screen("order_detail/{orderId}") {
        fun createRoute(orderId: String) = "order_detail/$orderId"
    }
    data object SupplyLog : Screen("supply_log/{orderId}") {
        fun createRoute(orderId: String) = "supply_log/$orderId"
    }
    data object MspInfo : Screen("msp_info")
    data object AddProduct : Screen("add_product")
    data object EditProduct : Screen("edit_product/{productId}") {
        fun createRoute(productId: String) = "edit_product/$productId"
    }
    data object FamilyManagement : Screen("family_management")
    data object AddFamily : Screen("add_family")
    data object Profile : Screen("profile")
}
