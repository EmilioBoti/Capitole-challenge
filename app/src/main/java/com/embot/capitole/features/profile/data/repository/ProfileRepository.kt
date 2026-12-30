package com.embot.capitole.features.profile.data.repository

import com.embot.capitole.core.data.models.app.UserProfile

interface ProfileRepository {
    suspend fun getUserProfile(id: String): UserProfile
}
