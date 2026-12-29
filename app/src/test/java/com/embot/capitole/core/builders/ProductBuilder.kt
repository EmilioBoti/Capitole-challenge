package com.embot.capitole.core.builders

import com.embot.capitole.core.data.models.app.Product

class ProductBuilder {

    private var id: Int = 1
    private var title: String = "Laptop"
    private var price: Double = 200.0
    private var description: String = ""
    private var category: String = ""
    private var image: String? = null
    private var isFavorite: Boolean = false
    private var rate: Double = 4.0
    private var count: Int = 200


    fun withId(id: Int) = this.apply { this.id = id }
    fun withTitle(title: String) = this.apply { this.title = title }
    fun withPrice(price: Double = 200.0) = this.apply { this.price = price }
    fun withDescription(description: String = "") = this.apply { this.description = description }
    fun withCategory(category: String = "") = this.apply { this.category = category }
    fun withImage(image: String? = null) = this.apply { this.image = image }
    fun withIsFavorite(isFavorite: Boolean = false) = this.apply { this.isFavorite = isFavorite }
    fun withRate(rate: Double = 4.0) = this.apply { this.rate = rate }
    fun withCount(count: Int = 200) = this.apply { this.count = count }


    fun build(): Product {
        return Product(
            id = this.id,
            title = this.title,
            price = this.price,
            description = this.description,
            category = this.category,
            image = this.image,
            isFavorite = this.isFavorite,
            rate = this.rate,
            count = this.count
        )
    }

}

fun product(block: ProductBuilder.() -> Unit = {}) = ProductBuilder()
    .apply(block)
    .build()