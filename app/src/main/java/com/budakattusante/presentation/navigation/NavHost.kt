package com.budakattusante.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.budakattusante.presentation.auth.LoginScreen
import com.budakattusante.presentation.auth.RoleSelectionScreen
import com.budakattusante.presentation.auth.SplashScreen
import com.budakattusante.presentation.catalog.CatalogScreen
import com.budakattusante.presentation.catalog.ProductDetailScreen
import com.budakattusante.presentation.dashboard.LeaderDashboardScreen
import com.budakattusante.presentation.dashboard.AddProductScreen
import com.budakattusante.presentation.dashboard.EditProductScreen
import com.budakattusante.presentation.family.FamilyManagementScreen
import com.budakattusante.presentation.family.AddFamilyScreen
import com.budakattusante.presentation.msp.MspInfoScreen
import com.budakattusante.presentation.preorder.PreOrderScreen
import com.budakattusante.presentation.preorder.MyOrdersScreen
import com.budakattusante.presentation.preorder.OrderDetailScreen
import com.budakattusante.presentation.profile.ProfileScreen
import com.budakattusante.presentation.supplylog.SupplyLogScreen

@Composable
fun BudakattuSanteNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToBuyerHome = {
                    navController.navigate(Screen.BuyerHome.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToLeaderDashboard = {
                    navController.navigate(Screen.LeaderDashboard.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.RoleSelection.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.RoleSelection.route) {
            RoleSelectionScreen(
                onBuyerSelected = {
                    navController.navigate(Screen.BuyerHome.route) {
                        popUpTo(Screen.RoleSelection.route) { inclusive = true }
                    }
                },
                onLeaderSelected = {
                    navController.navigate(Screen.LeaderDashboard.route) {
                        popUpTo(Screen.RoleSelection.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.BuyerHome.route) {
            CatalogScreen(
                onProductClick = { productId ->
                    navController.navigate(Screen.ProductDetail.createRoute(productId))
                },
                onOrdersClick = { navController.navigate(Screen.MyOrders.route) },
                onMspClick = { navController.navigate(Screen.MspInfo.route) },
                onProfileClick = { navController.navigate(Screen.Profile.route) }
            )
        }

        composable(
            route = Screen.ProductDetail.route,
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: ""
            ProductDetailScreen(
                productId = productId,
                onPreOrderClick = {
                    navController.navigate(Screen.PreOrder.createRoute(productId))
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.PreOrder.route,
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: ""
            PreOrderScreen(
                productId = productId,
                onOrderPlaced = {
                    navController.navigate(Screen.MyOrders.route) {
                        popUpTo(Screen.BuyerHome.route)
                    }
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.MyOrders.route) {
            MyOrdersScreen(
                onOrderClick = { orderId ->
                    navController.navigate(Screen.OrderDetail.createRoute(orderId))
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.OrderDetail.route,
            arguments = listOf(navArgument("orderId") { type = NavType.StringType })
        ) { backStackEntry ->
            val orderId = backStackEntry.arguments?.getString("orderId") ?: ""
            OrderDetailScreen(
                orderId = orderId,
                onSupplyLogClick = {
                    navController.navigate(Screen.SupplyLog.createRoute(orderId))
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.SupplyLog.route,
            arguments = listOf(navArgument("orderId") { type = NavType.StringType })
        ) { backStackEntry ->
            val orderId = backStackEntry.arguments?.getString("orderId") ?: ""
            SupplyLogScreen(
                orderId = orderId,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.MspInfo.route) {
            MspInfoScreen(onBackClick = { navController.popBackStack() })
        }

        composable(Screen.LeaderDashboard.route) {
            LeaderDashboardScreen(
                onAddProductClick = { navController.navigate(Screen.AddProduct.route) },
                onEditProductClick = { productId ->
                    navController.navigate(Screen.EditProduct.createRoute(productId))
                },
                onFamilyManagementClick = { navController.navigate(Screen.FamilyManagement.route) },
                onProfileClick = { navController.navigate(Screen.Profile.route) },
                onMspClick = { navController.navigate(Screen.MspInfo.route) }
            )
        }

        composable(Screen.AddProduct.route) {
            AddProductScreen(
                onProductSaved = { navController.popBackStack() },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.EditProduct.route,
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: ""
            EditProductScreen(
                productId = productId,
                onProductSaved = { navController.popBackStack() },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.FamilyManagement.route) {
            FamilyManagementScreen(
                onAddFamilyClick = { navController.navigate(Screen.AddFamily.route) },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.AddFamily.route) {
            AddFamilyScreen(
                onFamilySaved = { navController.popBackStack() },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.Profile.route) {
            ProfileScreen(
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
