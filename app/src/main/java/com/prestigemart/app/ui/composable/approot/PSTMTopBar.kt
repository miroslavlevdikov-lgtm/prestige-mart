package com.prestigemart.app.ui.composable.approot

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBackIosNew
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import com.prestigemart.app.R
import com.prestigemart.app.ui.composable.navigation.PSTMNavRoute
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

    CenterAlignedTopAppBar(
        title = {
            Text(
                text = getTitle(currentDestination)?.let { stringResource(it) }.orEmpty(),
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
            )
        },

        actions = {
            if (isCartScreen) {
                IconButton(
                    onClick = { onClearCartIconClick() },
                    enabled = isCartNotEmpty,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteOutline,
                        contentDescription = "Empty Basket",
                        modifier = Modifier.size(24.dp),
                        tint = if (isCartNotEmpty) {
                            MaterialTheme.colorScheme.onPrimary
                        } else {
                            MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.4f)
                        }
                    )
                }
            }
        },

        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = onNavigateBack) {
                    Icon(
                        imageVector = Icons.Rounded.ArrowBackIosNew,
                        contentDescription = "Navigate back",
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        },

        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
            actionIconContentColor = MaterialTheme.colorScheme.onPrimary,
        ),
    )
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
