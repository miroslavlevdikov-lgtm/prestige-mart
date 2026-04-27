package com.prestigemart.app.ui.composable.screen.products

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.TipsAndUpdates
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.prestigemart.app.R
import com.prestigemart.app.data.model.Product
import com.prestigemart.app.data.model.ProductCategory
import com.prestigemart.app.ui.composable.shared.CardBase
import com.prestigemart.app.ui.composable.shared.DataBasedContainer
import com.prestigemart.app.ui.composable.shared.DataEmptyContent
import com.prestigemart.app.ui.state.PSTMDataUiState
import com.prestigemart.app.ui.viewmodel.PSTMProductViewModel
import kotlinx.coroutines.delay
import org.koin.androidx.compose.koinViewModel

@Composable
fun ProductsScreen(
    modifier: Modifier = Modifier,
    viewModel: PSTMProductViewModel = koinViewModel(),
    onNavigateToProductDetails: (productId: Int) -> Unit,
) {
    val productsState by viewModel.productsState.collectAsState()
    val selectedCategoriesState by viewModel.selectedCategoriesState.collectAsState()

    ProductsContent(
        productsState = productsState,
        selectedCategories = selectedCategoriesState,
        modifier = modifier,
        onCategoryClick = viewModel::selectCategory,
        onNavigateToProductDetails = onNavigateToProductDetails,
        onAddToCartClick = viewModel::addProductToCart,
    )
}

@Composable
private fun ProductsContent(
    productsState: PSTMDataUiState<List<Product>>,
    selectedCategories: Set<ProductCategory>,
    modifier: Modifier = Modifier,
    onCategoryClick: (ProductCategory) -> Unit,
    onNavigateToProductDetails: (productId: Int) -> Unit,
    onAddToCartClick: (Product) -> Unit,
) {
    Column(modifier = modifier) {
        DataBasedContainer<List<Product>>(
            dataState = productsState,

            dataPopulated = {
                ProductsPopulated(
                    products = (productsState as PSTMDataUiState.Populated).data,
                    selectedCategories = selectedCategories,
                    onCategoryClick = onCategoryClick,
                    onNavigateToProductDetails = onNavigateToProductDetails,
                    onAddToCartClick = onAddToCartClick,
                )
            },

            dataEmpty = {
                DataEmptyContent(
                    primaryText = stringResource(R.string.products_state_empty_primary_text),
                    modifier = Modifier.fillMaxSize(),
                )
            },
        )
    }
}

private data class Tip(val title: String, val text: String)

private val expertTips = listOf(
    Tip("Choosing the Right Shoe", "Match your footwear to your activity — trail-specific lugs and cushioning are engineered for distinct surfaces."),
    Tip(
        "Layer Strategically",
        "A moisture-wicking base, insulating mid-layer, and weather-resistant shell gives you adaptable warmth in changing conditions."
    ),
    Tip(
        "Invest in Compression",
        "Graduated compression garments reduce muscle oscillation and accelerate post-workout recovery so you can train harder, sooner."
    ),
    Tip(
        "Care for Performance Fabrics",
        "Turn technical garments inside-out and wash cold without fabric softener to preserve the moisture-management finish."
    ),
    Tip(
        "Reflective Gear Matters",
        "In low-light conditions, reflective panels and bright colorways cut accident risk dramatically — visibility is non-negotiable."
    ),
)

@Composable
private fun TipsCard(modifier: Modifier = Modifier) {
    var tipIndex by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(6000)
            tipIndex = (tipIndex + 1) % expertTips.size
        }
    }

    val currentTip = expertTips[tipIndex]

    CardBase(
        modifier = modifier.padding(horizontal = 16.dp, vertical = 16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.tertiaryContainer,
                    shape = RoundedCornerShape(20.dp)
                )
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(
                8.dp,
                alignment = Alignment.CenterVertically
            ),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .background(
                            color = MaterialTheme.colorScheme.tertiary,
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.TipsAndUpdates,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onTertiary,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Text(
                    text = "Expert Advice",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                )
            }

            AnimatedContent(
                targetState = currentTip,
                transitionSpec = {
                    fadeIn(animationSpec = tween(600)) togetherWith fadeOut(animationSpec = tween(600))
                },
                label = "tipAnimation"
            ) { tip ->
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = tip.title,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                    )
                    Text(
                        text = tip.text,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.8f)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun ProductsPopulated(
    products: List<Product>,
    selectedCategories: Set<ProductCategory>,
    modifier: Modifier = Modifier,
    onCategoryClick: (ProductCategory) -> Unit,
    onNavigateToProductDetails: (productId: Int) -> Unit,
    onAddToCartClick: (Product) -> Unit,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
    ) {
        item {
            TipsCard()
        }

        stickyHeader {
            ProductFilter(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = MaterialTheme.colorScheme.primaryContainer),
                selectedCategories = selectedCategories,
                onCategoryClick = onCategoryClick,
            )
        }

        items(products) { product ->
            ProductItem(
                product = product,
                onProductClick = onNavigateToProductDetails,
                onAddToCartClick = onAddToCartClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            )
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
