package com.example.matrusneh.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.matrusneh.data.datastore.AppPreferences
import com.example.matrusneh.data.repository.ProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val profileRepository: ProfileRepository,
    val appPreferences: AppPreferences,
) : ViewModel() {

    val profile = profileRepository.observeProfile().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        null,
    )

    val darkMode = appPreferences.darkMode.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        false,
    )

    fun save(displayName: String, lmpMillis: Long?) {
        viewModelScope.launch {
            profileRepository.saveProfile(displayName.trim(), lmpMillis)
        }
    }

    fun setDarkMode(enabled: Boolean) {
        viewModelScope.launch {
            appPreferences.setDarkMode(enabled)
        }
    }
}
