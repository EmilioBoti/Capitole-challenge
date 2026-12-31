package com.embot.capitole.features.products.data.repository

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.embot.capitole.core.mockwebserver.rules.MockWebserverRule
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import javax.inject.Inject

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class ProductsRepositoryImplTest {

    @get:Rule(order = 0)
    val mockWebserver = MockWebserverRule()

    @get:Rule(order = 1)
    val hilt: HiltAndroidRule = HiltAndroidRule(this)

    @Inject
    lateinit var repository: ProductsRepository


    private fun readJson(fileName: String): String {
        val context = InstrumentationRegistry.getInstrumentation().context
        return context.assets.open(fileName).bufferedReader().use { it.readText() }
    }

    @Before
    fun setUp() {
        hilt.inject()
    }

    @Test
    fun getProducts_returns_mapped_products_when_response_is_successful() = runTest {
        val json = readJson("products_response.json")

        mockWebserver.server.enqueue(MockResponse().setBody(json).setResponseCode(200))

        val result = repository.getProducts()

        assertTrue(result.isNotEmpty())
        assertEquals(5, result.size)
        assertEquals("Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops", result[0].title)
    }

}
