package com.embot.capitole.features.favorites.domain

import com.embot.capitole.core.builders.product
import com.embot.capitole.core.fakes.FakeFavoriteRepository
import com.embot.capitole.core.fakes.FakeProductsRepository
import com.embot.capitole.core.stubs.FailingFavoriteRepository
import com.embot.capitole.features.favorites.data.repository.FavoriteRepository
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import kotlin.coroutines.cancellation.CancellationException
import kotlin.test.assertFailsWith

class ToggleFavoriteTest {

    lateinit var repository: FakeFavoriteRepository

    private fun createUserCase(
        repository: FavoriteRepository = this.repository
    ): ToggleFavorite {
        return ToggleFavorite(
            repository = repository
        )
    }

    @Before
    fun setUp() {
        repository = FakeFavoriteRepository()
    }

    @Test
    fun `given product as favorite when invoke then returns Result ToggleResult Removed`() = runTest {
        val product = product { withId(3); withIsFavorite(true) }

        val result = createUserCase()(product = product).getOrNull()
        assertTrue(result is ToggleResult.Removed)
    }

    @Test
    fun `given product as not favorite when invoke then returns Result ToggleResult Added`() = runTest {
        val product = product { withId(3); withIsFavorite(false) }

        val result = createUserCase()(product = product).getOrNull()
        assertTrue(result is ToggleResult.Added)
    }

    @Test
    fun `given repository error when invoke then returns Result ToggleResult Added`() = runTest {
        val exception = Exception("fail to toggle product")
        val product = product { withId(3); withIsFavorite(false) }

        val repository = FailingFavoriteRepository(exception)

        val result = createUserCase(repository = repository)(product = product)

        assertEquals(exception, result.exceptionOrNull())
    }

}