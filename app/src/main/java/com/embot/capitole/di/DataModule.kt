package com.embot.capitole.di

import com.embot.capitole.core.data.coroutine.DefaultDispatcherProvider
import com.embot.capitole.core.data.coroutine.DispatcherProvider
import com.embot.capitole.features.products.data.repository.ProductsRepository
import com.embot.capitole.features.products.data.repository.ProductsRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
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

}
