package com.embot.capitole.features.favorites.data.mappers

import com.embot.capitole.core.data.models.app.Product
import com.embot.capitole.core.data.models.entity.FavoriteEntity

fun FavoriteEntity.toProduct(): Product {
    return Product(
        id = this.id,
        title = this.title,
        price = this.price,
        description = this.description,
        category = this.category,
        image = this.image,
        isFavorite = true,
        rate = this.rate,
        count = this.count
    )
}
