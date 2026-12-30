package com.embot.capitole.features.profile.data.repository

import com.embot.capitole.core.data.coroutine.DispatcherProvider
import com.embot.capitole.core.data.models.app.UserProfile
import com.embot.capitole.core.data.remote.RemoteDataSource
import com.embot.capitole.features.profile.data.mappers.toUserProfile
import kotlinx.coroutines.withContext
import javax.inject.Inject

class ProfileRepositoryImpl @Inject constructor(
    private val dispatcher: DispatcherProvider,
    private val remoteDataSource: RemoteDataSource
): ProfileRepository {

    override suspend fun getUserProfile(id: String): UserProfile {
        return withContext(dispatcher.io) {
            remoteDataSource.fetchUser(id = id)
                .getOrThrow()
                .toUserProfile()
        }
    }

}
