package com.prestigemart.app.ui.composable.approot

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import com.prestigemart.app.R
import com.prestigemart.app.ui.composable.navigation.PSTMNavRoute
import com.prestigemart.app.ui.theme.DeepPurple
import com.prestigemart.app.ui.theme.LavenderBlue
import kotlin.reflect.KClass

private val canNavigateBackRoutes: List<KClass<out PSTMNavRoute>> = listOf(
    PSTMNavRoute.ProductDetails::class,
    PSTMNavRoute.Checkout::class,
)


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PSTMTopBar(
    currentDestination: NavDestination?,
    isCartNotEmpty: Boolean,
    onClearCartIconClick: () -> Unit,
    onNavigateBack: () -> Unit,
) {
    val isCartScreen = currentDestination?.hasRoute(route = PSTMNavRoute.Cart::class) == true
    val canNavigateBack = currentDestination.matchesAnyRoute(canNavigateBackRoutes)

    Box(
        modifier = Modifier.background(
            brush = Brush.linearGradient(
                colors = listOf(LavenderBlue, DeepPurple)
            )
        )
    ) {
        TopAppBar(
            title = {
                Text(
                    text = getTitle(currentDestination)?.let { stringResource(it) }.orEmpty()
                )
            },

            actions = {
                if (isCartScreen) {
                    IconButton(
                        onClick = { onClearCartIconClick() },
                        enabled = isCartNotEmpty,
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.trash_svgrepo_com),
                            contentDescription = "Clear Cart",
                            modifier = Modifier.size(24.dp),
                            tint = if (isCartNotEmpty) {
                                Color.White
                            } else
                                Color.White.copy(alpha = 0.5f)
                        )
                    }
                }
            },

            navigationIcon = {
                if (canNavigateBack) {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Localized description",
                            tint = Color.White,
                        )
                    }
                }
            },

            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Transparent,
                titleContentColor = Color.White,
                navigationIconContentColor = Color.White,
                actionIconContentColor = Color.White,
            ),
        )
    }
}


private fun getTitle(currentDestination: NavDestination?): Int? {
    return when {
        currentDestination == null -> null

        currentDestination.hierarchy.any { it.hasRoute(PSTMNavRoute.Home::class) } -> {
            R.string.top_bar_home_title
        }

        currentDestination.hierarchy.any { it.hasRoute(PSTMNavRoute.ProductDetails::class) } -> {
            R.string.top_bar_product_details_title
        }

        currentDestination.hierarchy.any { it.hasRoute(PSTMNavRoute.Cart::class) } -> {
            R.string.top_bar_cart_title
        }

        currentDestination.hierarchy.any { it.hasRoute(PSTMNavRoute.Checkout::class) } -> {
            R.string.top_bar_checkout_title
        }

        currentDestination.hierarchy.any { it.hasRoute(PSTMNavRoute.Orders::class) } -> {
            R.string.top_bar_orders_title
        }

        currentDestination.hierarchy.any { it.hasRoute(PSTMNavRoute.Settings::class) } -> {
            R.string.top_bar_settings_title
        }

        else -> null
    }
}