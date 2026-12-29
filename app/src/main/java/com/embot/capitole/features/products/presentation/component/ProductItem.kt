package com.embot.capitole.features.products.presentation.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.embot.capitole.R
import com.embot.capitole.core.data.models.app.Product
import com.embot.capitole.ui.theme.AppTheme

@Composable
fun ProductItem(
    modifier: Modifier = Modifier,
    product: Product,
    onToggleFavorite: (Product) -> Unit
) {
    Column(
        modifier = modifier
    ) {
        Box(
            modifier = Modifier.fillMaxWidth()
                .height(AppTheme.dimen.imageHeight),
            contentAlignment = Alignment.TopEnd
        ) {
            AsyncImage(
                modifier = Modifier.fillMaxSize(),
                model = product.image,
                contentDescription = stringResource(R.string.accessibility_product_image, product.title)
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(
                    vertical = AppTheme.spacing.medium
                ),
            verticalAlignment = Alignment.Top
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.extraSmall)
            ) {
                Text(
                    text = product.title,
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Normal
                    )
                )
                Text(
                    text = stringResource(R.string.product_price, product.price),
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.SemiBold
                    )
                )
            }
            IconButton(
                onClick = { onToggleFavorite(product) }
            ) {
                val icon = if (product.isFavorite) Icons.Outlined.Favorite else Icons.Outlined.FavoriteBorder
                Icon(
                    imageVector = icon,
                    contentDescription = stringResource(R.string.accessibility_favorite_icon)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProductItemPreview() {
    val product = Product(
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
    ProductItem(
        modifier = Modifier
            .padding(12.dp),
        product = product,
        onToggleFavorite = {}
    )
}
