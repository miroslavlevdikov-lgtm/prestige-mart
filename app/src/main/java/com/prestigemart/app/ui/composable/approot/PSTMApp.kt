package com.prestigemart.app.ui.composable.approot

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.prestigemart.app.R
import com.prestigemart.app.ui.composable.navigation.PSTMNavHost
import com.prestigemart.app.ui.composable.navigation.PSTMNavRoute
import com.prestigemart.app.ui.state.PSTMDataUiState
import com.prestigemart.app.ui.viewmodel.PSTMAppViewModel
import org.koin.androidx.compose.koinViewModel
import kotlin.reflect.KClass

private val navigationItems: List<BottomNavItem> = listOf(
    BottomNavItem(
        titleRes = R.string.bottom_bar_nav_item_home_title,
        iconRes = R.drawable.house_floor_svgrepo_com,
        route = PSTMNavRoute.Home
    ),
    BottomNavItem(
        titleRes = R.string.bottom_bar_nav_item_cart_title,
        iconRes = R.drawable.basket_shopping_alt_svgrepo_com,
        route = PSTMNavRoute.Cart
    ),
    BottomNavItem(
        titleRes = R.string.bottom_bar_nav_item_orders_title,
        iconRes = R.drawable.calendar_svgrepo_com,
        route = PSTMNavRoute.Orders
    ),
    BottomNavItem(
        titleRes = R.string.bottom_bar_nav_item_settings_title,
        iconRes = R.drawable.gear_svgrepo_com,
        route = PSTMNavRoute.Settings
    ),
)

private val topBarHiddenScreens: List<KClass<out PSTMNavRoute>> = listOf(
    PSTMNavRoute.Splash::class,
    PSTMNavRoute.Onboarding::class,
)

private val bottomBarHiddenScreens: List<KClass<out PSTMNavRoute>> = listOf(
    PSTMNavRoute.Splash::class,
    PSTMNavRoute.Onboarding::class,
    PSTMNavRoute.ProductDetails::class,
    PSTMNavRoute.Checkout::class,
)

@Composable
fun PSTMApp(
    viewModel: PSTMAppViewModel = koinViewModel()
) {
    val cartPopulatedState by viewModel.cartPopulatedState.collectAsState()
    val itemsInCartState by viewModel.itemsInCartState.collectAsState()

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    var shouldShowClearCartDialog by remember { mutableStateOf(false) }

    val shouldShowBottomBar = !currentDestination.matchesAnyRoute(bottomBarHiddenScreens)
    val shouldShowTopBar = !currentDestination.matchesAnyRoute(topBarHiddenScreens)

    val onNavigateToRoute = { item: BottomNavItem ->
        navController.navigate(item.route) {
            popUpTo(PSTMNavRoute.Home) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    AppContent(
        navController = navController,
        currentDestination = currentDestination,
        itemsInCart = itemsInCartState,
        isCartNotEmpty = cartPopulatedState is PSTMDataUiState.Populated,
        shouldShowTopBar = shouldShowTopBar,
        shouldShowBottomBar = shouldShowBottomBar,
        onClearCartIconClick = { shouldShowClearCartDialog = true },
        onNavigateToRoute = onNavigateToRoute,
        onNavigateBack = { navController.popBackStack() }
    )

    if (shouldShowClearCartDialog) {
        ClearCartDialog(
            onDismiss = { shouldShowClearCartDialog = false },
            onConfirm = {
                viewModel.clearCart()
                shouldShowClearCartDialog = false
            }
        )
    }
}

@Composable
private fun AppContent(
    navController: NavHostController,
    currentDestination: NavDestination?,
    itemsInCart: Int,
    isCartNotEmpty: Boolean,
    shouldShowTopBar: Boolean,
    shouldShowBottomBar: Boolean,
    onClearCartIconClick: () -> Unit,
    onNavigateToRoute: (BottomNavItem) -> Unit,
    onNavigateBack: () -> Unit,
) {
    Scaffold(
        topBar = {
            if (shouldShowTopBar) {
                Column {
                    PSTMTopBar(
                        currentDestination = currentDestination,
                        isCartNotEmpty = isCartNotEmpty,
                        onClearCartIconClick = onClearCartIconClick,
                        onNavigateBack = onNavigateBack,
                    )
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outline,
                        thickness = 1.2.dp
                    )
                }
            }
        },

        bottomBar = {
            if (shouldShowBottomBar) {
                Column {
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outline,
                        thickness = 1.2.dp
                    )

                    PSTMBottomBar(
                        itemsInCart = itemsInCart,
                        currentDestination = currentDestination,
                        navigationItems = navigationItems,
                        onNavigateToRoute = onNavigateToRoute,
                    )
                }
            }
        },
        containerColor = MaterialTheme.colorScheme.background,
    ) { paddingValues ->
        PSTMNavHost(
            navController = navController,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
        )
    }
}

fun NavDestination?.matchesAnyRoute(routes: List<KClass<out PSTMNavRoute>>): Boolean {
    return this?.let { destination ->
        routes.any { route -> destination.hasRoute(route) }
    } == true
}