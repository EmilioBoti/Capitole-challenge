package com.embot.capitole.features.products.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.embot.capitole.R
import com.embot.capitole.core.data.models.app.Product
import com.embot.capitole.core.presentation.components.CPButton
import com.embot.capitole.core.presentation.components.Loader
import com.embot.capitole.features.products.presentation.component.EmptyContent
import com.embot.capitole.features.products.presentation.component.StatusContent
import com.embot.capitole.features.products.presentation.component.ProductItem
import com.embot.capitole.features.products.presentation.state.ProductEvent
import com.embot.capitole.features.products.presentation.state.ProductsUiState
import com.embot.capitole.ui.theme.AppTheme
import com.embot.capitole.ui.theme.CapitoleTheme
import kotlinx.coroutines.flow.collectLatest

@Composable
fun ProductsScreen(
    paddingValues: PaddingValues,
    viewModel: ProductsViewModel = hiltViewModel(),
    onShowMessage: suspend (String) -> Unit = {},
    navigateToFavorite: () -> Unit = {}
) {
    val state = viewModel.state.collectAsStateWithLifecycle()

    val context = LocalResources.current
    val lifecycleOwner = LocalLifecycleOwner.current

    LaunchedEffect(context, lifecycleOwner) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.event.collectLatest { event ->
                val message = when(event) {
                    ProductEvent.Fail -> context.getString(R.string.error_generic)
                    is ProductEvent.ProductAdded -> context.getString(R.string.add_product_message, event.productName)
                    is ProductEvent.ProductRemoved -> context.getString(R.string.remove_product_message, event.productName)
                }
                onShowMessage(message)
            }
        }
    }

    ProductsContent(
        paddingValues = paddingValues,
        state = state,
        onToggleFavorite = viewModel::onToggleFavorite,
        onViewFavorite = navigateToFavorite,
        onRetry = viewModel::onRetry
    )
}

@Composable
fun ProductsContent(
    paddingValues: PaddingValues,
    state: State<ProductsUiState>,
    onToggleFavorite: (Product) -> Unit,
    onRetry: () -> Unit,
    onViewFavorite: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.background)
            .padding(horizontal = AppTheme.spacing.large),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    top = paddingValues.calculateTopPadding(),
                    start = paddingValues.calculateStartPadding(LayoutDirection.Rtl),
                    end = paddingValues.calculateEndPadding(LayoutDirection.Ltr)
                )
        ) {
            Text(
                text = stringResource(R.string.products_title),
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )
        }
        when (val state = state.value) {
            ProductsUiState.Failure -> {
                StatusContent(
                    modifier = Modifier.fillMaxSize(),
                    title = stringResource(R.string.network_error_title),
                    body = stringResource(R.string.network_error_body),
                    primaryButton = {
                        CPButton(
                            modifier = Modifier.fillMaxWidth(),
                            text = stringResource(R.string.try_again),
                            colors = ButtonDefaults.buttonColors(
                                contentColor = MaterialTheme.colorScheme.surface,
                                containerColor = MaterialTheme.colorScheme.onSurface,
                            ),
                            onClick = onRetry
                        )
                    },
                    secondaryButton = {
                        CPButton(
                            modifier = Modifier.fillMaxWidth(),
                            text = stringResource(R.string.view_favorites),
                            colors = ButtonDefaults.buttonColors(
                                contentColor = MaterialTheme.colorScheme.onSurface,
                                containerColor = MaterialTheme.colorScheme.surface,
                            ),
                            onClick = onViewFavorite
                        )
                    }
                )
            }
            ProductsUiState.Loading -> {
                Loader(
                    modifier = Modifier
                        .fillMaxSize()
                )
            }
            is ProductsUiState.Success -> {
                if (state.products.isEmpty()) {
                    EmptyContent(
                        modifier = Modifier.fillMaxSize(),
                        title = stringResource(R.string.empty_products_title),
                        body = stringResource(R.string.empty_products)
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium)
                    ) {
                        items(
                            items = state.products,
                            key = { it.id }
                        ) { product ->
                            ProductItem(
                                modifier = Modifier.fillMaxWidth()
                                    .background(
                                        color = MaterialTheme.colorScheme.surface,
                                        shape = MaterialTheme.shapes.medium
                                    ),
                                product = product,
                                onToggleFavorite = onToggleFavorite
                            )
                        }
                        item {
                            Spacer(
                                modifier = Modifier.height(
                                    height = paddingValues.calculateBottomPadding() + AppTheme.spacing.large
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProductsScreenPreview() {
    val state = remember {
        mutableStateOf(
            ProductsUiState.Success(
                listOf(
                    Product(
                        id = 3,
                        title = "Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops",
                        price = 199.0,
                        description = "",
                        category = "",
                        image = "",
                        isFavorite = true,
                        rate = 5.5,
                        count = 200
                    )
                )
            )
        )
    }

    CapitoleTheme {
        ProductsContent(
            paddingValues = PaddingValues(),
            state = state,
            onToggleFavorite = {},
            onRetry = {},
            onViewFavorite = {}
        )
    }
}
