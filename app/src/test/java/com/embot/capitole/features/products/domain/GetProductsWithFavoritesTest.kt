package com.embot.capitole.features.products.domain

import app.cash.turbine.test
import com.embot.capitole.core.builders.product
import com.embot.capitole.core.fakes.FakeProductsRepository
import com.embot.capitole.features.products.data.mappers.toFavoriteEntity
import com.embot.capitole.features.products.data.repository.ProductsRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import kotlin.collections.map

class GetProductsWithFavoritesTest {

    private val favorite = product {
        withId(4)
        withTitle("Screen LG")
    }

    private val products = mutableListOf(
        product {
            withId(1)
            withTitle("Laptop")
        },
        product {
            withId(2)
            withTitle("T-Shirts")
        },
        favorite
    )

    private fun createUseCase(
        repository: ProductsRepository
    ): GetProductsWithFavorites {
        return GetProductsWithFavorites(
            repository = repository
        )
    }

    @Test
    fun `given favoriteIds when GetProductsWithFavorites then emits mark products as favorite when id is in favoriteIds`() = runTest {
        val fakeProductsRepository = FakeProductsRepository(
            favoritesIds = listOf(2, 3),
            products = products
        )
        val result = (createUseCase(fakeProductsRepository)()).first()

        assertEquals(listOf(false, true, false), result.map { it.isFavorite })
    }

    @Test
    fun `given favoriteIds when removeProduct then emits an updated list with the product not marked as favorite`() = runTest {
        val fakeProductsRepository = FakeProductsRepository(
            favoritesIds = listOf(2),
            products = products
        )

        val result = createUseCase(fakeProductsRepository)()

        result.test {
            val list = awaitItem()

            assertEquals(listOf(false, true, false), list.map { it.isFavorite })

            fakeProductsRepository.removeProduct(id = 2)

            val updatedList = awaitItem()

            assertEquals(listOf(false, false, false), updatedList.map { it.isFavorite })
            cancelAndIgnoreRemainingEvents()
        }

    }

    @Test
    fun `given favoriteIds when saveProduct then emits an updated list with the product marked as favorite`() = runTest {
        val fakeProductsRepository = FakeProductsRepository(
            favoritesIds = listOf(2),
            products = products
        )

        val favorite = favorite.toFavoriteEntity()

        val result = createUseCase(fakeProductsRepository)()

        result.test {
            val list = awaitItem()

            assertEquals(listOf(false, true, false), list.map { it.isFavorite })

            fakeProductsRepository.saveProduct(entity = favorite)

            val updatedList = awaitItem()

            assertEquals(listOf(false, true, true), updatedList.map { it.isFavorite })
            cancelAndIgnoreRemainingEvents()
        }

    }

}
