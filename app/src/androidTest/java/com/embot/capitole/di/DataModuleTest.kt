package com.embot.capitole.di

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.embot.capitole.core.data.coroutine.DefaultDispatcherProvider
import com.embot.capitole.core.data.coroutine.DispatcherProvider
import com.embot.capitole.core.data.local.CapitoleDataBase
import com.embot.capitole.core.data.local.ProductDao
import com.embot.capitole.features.favorites.data.repository.FavoriteRepository
import com.embot.capitole.features.favorites.data.repository.FavoriteRepositoryImpl
import com.embot.capitole.features.products.data.repository.ProductsRepository
import com.embot.capitole.features.products.data.repository.ProductsRepositoryImpl
import com.embot.capitole.features.profile.data.repository.ProfileRepository
import com.embot.capitole.features.profile.data.repository.ProfileRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn
import javax.inject.Singleton

@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [DataModule::class]
)
object DataModuleTest {

    @Provides
    @Singleton
    fun provideDispatcher(defaultDispatcherProvider: DefaultDispatcherProvider): DispatcherProvider {
        return defaultDispatcherProvider
    }

    @Provides
    fun provideProductsRepository(repository: ProductsRepositoryImpl): ProductsRepository {
        return repository
    }

    @Provides
    fun provideFavoriteRepository(repository: FavoriteRepositoryImpl): FavoriteRepository {
        return repository
    }

    @Provides
    fun provideProfileRepository(repository: ProfileRepositoryImpl): ProfileRepository {
        return repository
    }

    @Provides
    @Singleton
    fun provideDataBase(): CapitoleDataBase {
        val context = ApplicationProvider.getApplicationContext<Context>()
        return Room.inMemoryDatabaseBuilder(
            context = context,
            klass = CapitoleDataBase::class.java,
        ).build()
    }

    @Provides
    @Singleton
    fun provideProductDao(db: CapitoleDataBase): ProductDao {
        return db.productDao()
    }

}
