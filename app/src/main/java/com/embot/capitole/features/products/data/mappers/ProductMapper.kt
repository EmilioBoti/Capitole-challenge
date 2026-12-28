package com.embot.capitole.features.products.data.mappers

import com.embot.capitole.core.data.models.app.Product
import com.embot.capitole.core.data.models.dto.ProductDto


fun ProductDto.toProduct(): Product {
    return Product(
        id = this.id,
        title = this.title,
        price = this.price,
        description = this.description,
        category = this.category,
        image = this.image,
        rate = this.rating.rate,
        count = this.rating.count
    )
}
