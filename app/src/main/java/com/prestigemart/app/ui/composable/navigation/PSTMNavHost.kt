package com.prestigemart.app.ui.composable.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.prestigemart.app.ui.composable.screen.cart.CartScreen
import com.prestigemart.app.ui.composable.screen.checkout.CheckoutScreen
import com.prestigemart.app.ui.composable.screen.onboarding.OnboardingScreen
import com.prestigemart.app.ui.composable.screen.orders.OrdersScreen
import com.prestigemart.app.ui.composable.screen.productdetails.ProductDetailsScreen
import com.prestigemart.app.ui.composable.screen.products.ProductsScreen
import com.prestigemart.app.ui.composable.screen.settings.SettingsScreen
import com.prestigemart.app.ui.composable.screen.splash.SplashScreen

@Composable
fun PSTMNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = PSTMNavRoute.Splash,
        modifier = modifier,
    ) {
        composable<PSTMNavRoute.Splash> {
            SplashScreen(
                onNavigateToHomeScreen = {
                    navController.navigate(route = PSTMNavRoute.Home) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onNavigateToOnboarding = {
                    navController.navigate(route = PSTMNavRoute.Onboarding) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<PSTMNavRoute.Onboarding> {
            OnboardingScreen(
                onNavigateToHomeScreen = {
                    navController.navigate(PSTMNavRoute.Home) {
                        popUpTo(PSTMNavRoute.Onboarding) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<PSTMNavRoute.Home> {
            ProductsScreen(
                onNavigateToProductDetails = { id: Int ->
                    navController.navigate(
                        route = PSTMNavRoute.ProductDetails(id = id)
                    )
                }
            )
        }

        composable<PSTMNavRoute.ProductDetails> { backStackEntry ->
            val productDetails: PSTMNavRoute.ProductDetails = backStackEntry.toRoute()
            ProductDetailsScreen(
                productId = productDetails.id,
            )
        }

        composable<PSTMNavRoute.Cart> {
            CartScreen(
                onNavigateToCheckoutScreen = {
                    navController.navigate(PSTMNavRoute.Checkout)
                }
            )
        }

        composable<PSTMNavRoute.Checkout> {
            CheckoutScreen(
                onNavigateToOrdersScreen = {
                    navController.navigate(PSTMNavRoute.Orders) {
                        popUpTo(PSTMNavRoute.Home) { inclusive = false }
                    }
                }
            )
        }

        composable<PSTMNavRoute.Orders> {
            OrdersScreen()
        }

        composable<PSTMNavRoute.Settings> {
            SettingsScreen()
        }
    }
}