package com.embot.capitole.features.products.domain

import app.cash.turbine.test
import com.embot.capitole.core.builders.product
import com.embot.capitole.core.fakes.FakeFavoriteRepository
import com.embot.capitole.core.fakes.FakeProductsRepository
import com.embot.capitole.features.favorites.data.repository.FavoriteRepository
import com.embot.capitole.features.products.data.repository.ProductsRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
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


    lateinit var fakeFavoriteRepository: FakeFavoriteRepository
    lateinit var fakeProductsRepository: FakeProductsRepository


    @Before
    fun setup() {
        fakeFavoriteRepository = FakeFavoriteRepository()
        fakeProductsRepository = FakeProductsRepository().apply {
            this.setProduct(products)
        }
    }

    @After
    fun tearDown() {
        fakeFavoriteRepository.clear()
        fakeProductsRepository.clear()
    }


    private fun createUseCase(
        productRepository: ProductsRepository = fakeProductsRepository,
        favoriteRepository: FavoriteRepository = this.fakeFavoriteRepository
    ): GetProductsWithFavorites {
        return GetProductsWithFavorites(
            repository = productRepository,
            favoriteRepository = favoriteRepository
        )
    }

    @Test
    fun `given favoriteIds when GetProductsWithFavorites then emits mark products as favorite when id is in favoriteIds`() = runTest {
        fakeFavoriteRepository.setFavoritesIds(listOf(2, 3))

        val result = (createUseCase(fakeProductsRepository, fakeFavoriteRepository)()).first()

        assertEquals(listOf(false, true, false), result.map { it.isFavorite })
    }

    @Test
    fun `given favoriteIds when removeProduct then emits an updated list with the product not marked as favorite`() = runTest {
        fakeFavoriteRepository.setFavoritesIds(listOf(2))

        val result = createUseCase(fakeProductsRepository, fakeFavoriteRepository)()

        result.test {
            val list = awaitItem()

            assertEquals(listOf(false, true, false), list.map { it.isFavorite })

            fakeFavoriteRepository.removeProduct(id = 2)

            val updatedList = awaitItem()

            assertEquals(listOf(false, false, false), updatedList.map { it.isFavorite })
            cancelAndIgnoreRemainingEvents()
        }

    }

    @Test
    fun `given favoriteIds when saveProduct then emits an updated list with the product marked as favorite`() = runTest {
        fakeFavoriteRepository.setFavoritesIds(listOf(2))

        val result = createUseCase(fakeProductsRepository, fakeFavoriteRepository)()

        result.test {
            val list = awaitItem()

            assertEquals(listOf(false, true, false), list.map { it.isFavorite })

            fakeFavoriteRepository.saveProduct(entity = favorite)

            val updatedList = awaitItem()

            assertEquals(listOf(false, true, true), updatedList.map { it.isFavorite })
            cancelAndIgnoreRemainingEvents()
        }

    }

}
