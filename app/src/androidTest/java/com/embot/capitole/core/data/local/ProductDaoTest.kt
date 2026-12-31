package com.embot.capitole.core.data.local

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.embot.capitole.core.builders.favoriteEntity
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import javax.inject.Inject

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class ProductDaoTest {

    @get:Rule
    val hilt: HiltAndroidRule = HiltAndroidRule(this)

    @Inject
    lateinit var db: CapitoleDataBase

    @Inject
    lateinit var dao: ProductDao


    @Before
    fun setUp() {
        hilt.inject()
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun givenEmptyDatabase_whenFetchFavorites_then_emits_emptyList() = runTest {
        val result = dao.fetchFavorites().first()

        assertEquals(0, result.size)
    }

    @Test
    fun givenProducts_whenFetchFavorites_then_emits_all_products() = runTest {
        val entity = favoriteEntity {
            withId(3)
            withTitle("T-Shirt")
        }

        val entity2 = favoriteEntity {
            withId(4)
            withTitle("T-Shirt")
        }
        dao.insertFavorite(entity)
        dao.insertFavorite(entity2)

        val result = dao.fetchFavorites().first()

        assertEquals(2, result.size)
        assertTrue(result.any { it.id == entity.id })
        assertTrue(result.any { it.id == entity2.id })
    }

    @Test
    fun givenProduct_whenInsertFavorite_thenPersistProduct() = runTest {
        val entity = favoriteEntity {
            withId(3)
            withTitle("T-Shirt")
        }
        dao.insertFavorite(entity)

        val favorites = dao.fetchFavorites().first()

        assertTrue(favorites.isNotEmpty())
        assertEquals(entity.id, favorites[0].id)
    }

    @Test
    fun givenProduct_whenDeleteFavorite_thenRemoveProduct() = runTest {
        val entity = favoriteEntity {
            withId(3)
            withTitle("T-Shirt")
        }
        dao.deleteFavorite(entity.id)

        val favorites = dao.fetchFavorites().first()

        assertTrue(favorites.isEmpty())
        assertTrue(favorites.none { it.id == entity.id })
    }

}
