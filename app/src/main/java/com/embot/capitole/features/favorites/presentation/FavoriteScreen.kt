package com.embot.capitole.features.favorites.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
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
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.embot.capitole.R
import com.embot.capitole.core.data.models.app.Product
import com.embot.capitole.core.presentation.components.CPButton
import com.embot.capitole.core.presentation.components.Loader
import com.embot.capitole.core.utils.ToggleFavoriteEffect
import com.embot.capitole.features.favorites.presentation.components.FavoriteItem
import com.embot.capitole.features.favorites.presentation.state.FavoriteUIState
import com.embot.capitole.features.products.presentation.component.StatusContent
import com.embot.capitole.ui.theme.AppTheme

@Composable
fun FavoriteScreen(
    paddingValues: PaddingValues,
    viewModel: FavoriteViewModel = hiltViewModel(),
    onShowMessage: suspend (String) -> Unit,
    goToProducts: () -> Unit
) {

    val state = viewModel.state.collectAsStateWithLifecycle()

    ToggleFavoriteEffect(
        event = viewModel.event,
        onMessage = onShowMessage
    )

    FavoriteContent(
        paddingValues = paddingValues,
        state = state,
        onToggle = viewModel::onToggleFavorite,
        goToProducts = goToProducts
    )
}

@Composable
fun FavoriteContent(
    paddingValues: PaddingValues,
    state: State<FavoriteUIState>,
    onToggle: (Product) -> Unit,
    goToProducts: () -> Unit
) {

    val button = @Composable {
        CPButton(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(R.string.browse_products),
            colors = ButtonDefaults.buttonColors(
                contentColor = MaterialTheme.colorScheme.surface,
                containerColor = MaterialTheme.colorScheme.onSurface,
            ),
            onClick = goToProducts
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.background)
            .padding(horizontal = AppTheme.spacing.large),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    top = paddingValues.calculateTopPadding(),
                    start = paddingValues.calculateStartPadding(LayoutDirection.Rtl),
                    end = paddingValues.calculateEndPadding(LayoutDirection.Ltr)
                ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Text(
                text = stringResource(R.string.favorites_title),
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )

            val count = when(val state = state.value) {
                is FavoriteUIState.Success -> state.data.size
                else -> 0
            }
            Text(
                text = pluralStringResource(id = R.plurals.favorites_item_count, count = count, count),
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Light
                )
            )
        }
        when(val state = state.value) {
            FavoriteUIState.Empty -> {
                StatusContent(
                    modifier = Modifier.fillMaxSize(),
                    title = stringResource(R.string.favorite_empty_title),
                    body = stringResource(R.string.favorite_empty_subtitle),
                    primaryButton = button
                )
            }
            FavoriteUIState.Failure -> {
                StatusContent(
                    modifier = Modifier.fillMaxSize(),
                    title = stringResource(R.string.error_generic_title),
                    body = stringResource(R.string.error_generic),
                    primaryButton = button
                )
            }
            FavoriteUIState.Loading -> Loader(modifier = Modifier.fillMaxSize())
            is FavoriteUIState.Success -> {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth().padding(
                        start = paddingValues.calculateStartPadding(LayoutDirection.Rtl),
                        end = paddingValues.calculateEndPadding(LayoutDirection.Ltr)
                    ),
                    verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium)
                ) {
                    items(
                        items = state.data,
                        key = { it.id }
                    ) { product ->
                        FavoriteItem(
                            modifier = Modifier.fillMaxWidth(),
                            product = product,
                            onToggle = onToggle
                        )
                    }
                    item {
                        Spacer(modifier = Modifier.height(paddingValues.calculateBottomPadding() + AppTheme.spacing.large))
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FavoritePreview() {
    val product = Product(
        id = 3,
        title = "T-Shirt",
        price = 14.5,
        description = "",
        category = "men's clothing",
        image = "",
        isFavorite = true,
        rate = 4.4,
        count = 1234
    )
    val state = FavoriteUIState.Success(listOf(product))

    FavoriteContent(
        paddingValues = PaddingValues(),
        state = remember { mutableStateOf(state) },
        onToggle = {},
        goToProducts = {}
    )
}
