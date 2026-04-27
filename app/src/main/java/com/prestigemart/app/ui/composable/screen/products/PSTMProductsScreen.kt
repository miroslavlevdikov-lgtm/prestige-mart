package com.prestigemart.app.ui.composable.screen.products

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.prestigemart.app.R
import com.prestigemart.app.data.model.Product
import com.prestigemart.app.data.model.ProductCategory
import com.prestigemart.app.ui.composable.shared.CardBase
import com.prestigemart.app.ui.composable.shared.DataBasedContainer
import com.prestigemart.app.ui.composable.shared.DataEmptyContent
import com.prestigemart.app.ui.state.PSTMDataUiState
import com.prestigemart.app.ui.theme.DeepPurple
import com.prestigemart.app.ui.theme.LavenderBlue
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

private val sportsTips = listOf(
    Tip("Choosing Shoes", "For trail running, choose sneakers with deep treads for better grip."),
    Tip(
        "Technical Fabrics",
        "Cotton clothing gets wet quickly. For active workouts, use polyester and elastane for moisture wicking."
    ),
    Tip(
        "Layering",
        "In cold weather, wear thermal underwear, fleece, and a windbreaker — this helps maintain optimal body temperature."
    ),
    Tip(
        "Comfort and Fit",
        "Sportswear should not restrict movement. Always do a few squats when trying on new leggings."
    ),
    Tip(
        "Caring for Membrane Jackets",
        "Wash membrane jackets with special gels without fabric softeners to preserve their breathability."
    ),
    Tip(
        "Visibility and Safety",
        "For evening runs, always use clothing with reflective elements or bright accessories."
    )
)

@Composable
private fun TipsCard(modifier: Modifier = Modifier) {
    var tipIndex by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(6000)
            tipIndex = (tipIndex + 1) % sportsTips.size
        }
    }

    val currentTip = sportsTips[tipIndex]

    CardBase(
        modifier = modifier.padding(horizontal = 20.dp, vertical = 20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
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
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null,
                    tint = LavenderBlue,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = "Useful tip",
                    style = MaterialTheme.typography.labelSmall.copy(
                        brush = Brush.linearGradient(
                            listOf(LavenderBlue, DeepPurple)
                        )
                    ),
                )
            }

            AnimatedContent(
                targetState = currentTip,
                transitionSpec = {
                    fadeIn(animationSpec = tween(600)) togetherWith fadeOut(
                        animationSpec = tween(
                            600
                        )
                    )
                },
                label = "tipAnimation"
            ) { tip ->
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = tip.title,
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Text(
                        text = tip.text,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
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

        val chunkedProducts = products.chunked(2)
        items(chunkedProducts) { rowProducts ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(
                        top = if(rowProducts == chunkedProducts.first()) 20.dp else 10.dp,
                        bottom = if(rowProducts == chunkedProducts.last()) 20.dp else 10.dp,
                    ),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                rowProducts.forEach { product ->
                    ProductItem(
                        product = product,
                        onProductClick = onNavigateToProductDetails,
                        onAddToCartClick = onAddToCartClick,
                        modifier = Modifier.weight(1f)
                    )
                }
                if (rowProducts.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}