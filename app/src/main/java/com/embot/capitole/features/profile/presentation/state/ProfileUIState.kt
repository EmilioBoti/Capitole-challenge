package com.embot.capitole.features.profile.presentation.state

import com.embot.capitole.core.data.models.app.UserProfile

sealed interface ProfileUIState {
    data object Loading: ProfileUIState
    data object Failure: ProfileUIState
    data class Success(val user: UserProfile): ProfileUIState
}
