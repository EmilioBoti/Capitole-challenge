package com.embot.capitole.features.favorites.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
fun FavoriteItem(
    modifier: Modifier = Modifier,
    product: Product,
    onToggle: (Product) -> Unit= {}
) {
    Row(
        modifier = modifier
    ) {
        AsyncImage(
            modifier = Modifier.width(AppTheme.dimen.favoriteImageWidth)
                .height(AppTheme.dimen.favoriteImageHeight),
            model = product.image,
            contentDescription = stringResource(R.string.accessibility_product_image, product.title)
        )
        Column(
            modifier = Modifier.weight(1f).padding(horizontal = AppTheme.spacing.small),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.extraSmall)
        ) {
            Text(
                text = product.title,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.Normal
                )
            )
            Text(
                text = product.category,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Light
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
            onClick = { onToggle(product) }
        ) {
            val icon = if (product.isFavorite) Icons.Outlined.Favorite else Icons.Outlined.FavoriteBorder
            Icon(
                imageVector = icon,
                contentDescription = stringResource(R.string.accessibility_favorite_icon)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FavoriteItemPreview() {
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
    FavoriteItem(
        modifier = Modifier.fillMaxWidth()
            .padding(12.dp),
        product = product,
        onToggle = {}
    )
}