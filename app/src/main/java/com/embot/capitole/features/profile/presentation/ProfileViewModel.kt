package com.embot.capitole.features.profile.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.embot.capitole.BuildConfig
import com.embot.capitole.features.favorites.data.repository.FavoriteRepository
import com.embot.capitole.features.profile.data.repository.ProfileRepository
import com.embot.capitole.features.profile.presentation.state.ProfileUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class ProfileViewModel @Inject constructor(
    favoriteRepository: FavoriteRepository,
    private val repository: ProfileRepository
) : ViewModel() {

    private val retry: MutableStateFlow<Int> = MutableStateFlow(0)

    val itemsCounts: StateFlow<Int> = favoriteRepository.getFavoritesIds()
        .map { it.size }
        .catch {
            this.emit(0)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = 0
        )

    val state: StateFlow<ProfileUIState> = retry.flatMapLatest {
        flow {
            val result = repository.getUserProfile("8")
            this.emit(result)
        }.map<_, ProfileUIState> { profile ->
            ProfileUIState.Success(user = profile)
        }.onStart {
            this.emit(ProfileUIState.Loading)
            delay(500.milliseconds)
        }.catch { e ->
            if (BuildConfig.DEBUG) e.printStackTrace()
            this.emit(ProfileUIState.Failure)
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ProfileUIState.Loading
    )

    fun onRetry() {
        retry.update { it + 1 }
    }

}
