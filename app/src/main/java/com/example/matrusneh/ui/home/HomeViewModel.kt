package com.example.matrusneh.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.matrusneh.data.repository.ProfileRepository
import com.example.matrusneh.util.PregnancyCalculator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class HomeUiState(
    val displayName: String,
    val pregnancyWeek: Int?,
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    profileRepository: ProfileRepository,
) : ViewModel() {

    val uiState = profileRepository.observeProfile().map { profile ->
        val lmp = profile?.lmpDateMillis
        val week = lmp?.let { PregnancyCalculator.currentPregnancyWeek(it) }
        HomeUiState(
            displayName = profile?.displayName.orEmpty().ifBlank { "Mother" },
            pregnancyWeek = week,
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        HomeUiState("Mother", null),
    )
}
