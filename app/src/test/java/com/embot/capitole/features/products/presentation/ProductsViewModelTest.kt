package com.embot.capitole.features.products.presentation

import app.cash.turbine.test
import com.embot.capitole.core.MainDispatcherRule
import com.embot.capitole.core.builders.product
import com.embot.capitole.core.fakes.FakeProductsRepository
import com.embot.capitole.core.stubs.FailingProductsRepository
import com.embot.capitole.features.products.data.repository.ProductsRepository
import com.embot.capitole.features.products.domain.GetProductsWithFavorites
import com.embot.capitole.features.products.presentation.state.ProductEvent
import com.embot.capitole.features.products.presentation.state.ProductsUiState
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test

class ProductsViewModelTest {

    @get:Rule
    val mainDispatcherRule: MainDispatcherRule = MainDispatcherRule()


    private fun createViewModel(
        repository: ProductsRepository
    ): ProductsViewModel {
        val getProductsWithFavorites = GetProductsWithFavorites(repository)

        return ProductsViewModel(
            getProductsWithFavorites, repository
        )
    }


    @Test
    fun `given list of products when collect state then emits ProductsUiState Success`() = runTest(mainDispatcherRule.scheduler) {
        val product = product {
            withId(1)
            withTitle("T-Shirt")
        }

        val repository = FakeProductsRepository(favoritesIds = listOf(), products = listOf(product))

        val viewModel = createViewModel(repository)

        viewModel.state.test {
            val result = awaitItem()

            assertTrue(result is ProductsUiState.Success)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given repository error when state collect then emits ProductsUiState Failure`() = runTest(mainDispatcherRule.scheduler) {
        val repository = FailingProductsRepository(Exception("fail fetching products"))

        val viewModel = createViewModel(repository)

        viewModel.state.test {

            val result = awaitItem()

            assertEquals(ProductsUiState.Failure, result)
            cancelAndIgnoreRemainingEvents()
        }

    }

    @Test
    fun `given a repository error when onRetry then emits ProductsUiState Loading`() = runTest(mainDispatcherRule.scheduler) {
        val repository = FailingProductsRepository(Exception("fail fetching products"))

        val viewModel = createViewModel(repository)

        viewModel.state.test {

            awaitItem()

            viewModel.onRetry()

            val result = awaitItem()

            assertTrue(result is ProductsUiState.Loading)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given a repository error when onToggleFavorite then emits ProductEvent Fail`() = runTest(mainDispatcherRule.scheduler) {
        val repository = FailingProductsRepository(Exception("fail to toggle favorites"))

        val product = product {
            withId(1)
            withTitle("T-Shirt")
            withIsFavorite(true)
        }

        val viewModel = createViewModel(repository)

        viewModel.event.test {

            viewModel.onToggleFavorite(product)

            val result = awaitItem()

            assertEquals(ProductEvent.Fail, result)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given a product as not favorite when onToggleFavorite then emits ProductEvent ProductAdded`() = runTest(mainDispatcherRule.scheduler) {
        val product = product {
            withId(1)
            withTitle("T-Shirt")
            withIsFavorite(false)
        }
        val repository = FakeProductsRepository(favoritesIds = listOf(), products = listOf(product))

        val viewModel = createViewModel(repository)

        viewModel.event.test {

            viewModel.onToggleFavorite(product)

            val result = awaitItem()

            assertTrue(result is ProductEvent.ProductAdded)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given a product as favorite when onToggleFavorite then emits ProductEvent ProductRemoved`() = runTest(mainDispatcherRule.scheduler) {
        val product = product {
            withId(1)
            withTitle("T-Shirt")
            withIsFavorite(true)
        }
        val repository = FakeProductsRepository(favoritesIds = listOf(), products = listOf(product))

        val viewModel = createViewModel(repository)

        viewModel.event.test {

            viewModel.onToggleFavorite(product)

            val result = awaitItem()

            assertTrue(result is ProductEvent.ProductRemoved)
            cancelAndIgnoreRemainingEvents()
        }
    }

}