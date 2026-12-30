package com.embot.capitole.di

import android.content.Context
import androidx.room.Room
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
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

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
    fun provideDataBase(@ApplicationContext context: Context): CapitoleDataBase {
        return Room.databaseBuilder(
            context = context,
            klass = CapitoleDataBase::class.java,
            name = "cp_products_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideProductDao(db: CapitoleDataBase): ProductDao {
        return db.productDao()
    }

}
