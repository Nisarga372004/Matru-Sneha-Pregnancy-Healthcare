package com.example.matrusneh.ui.week

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.matrusneh.data.babygrowth.BabyGrowthCatalog
import com.example.matrusneh.data.babygrowth.BabyGrowthWeek
import com.example.matrusneh.data.repository.ProfileRepository
import com.example.matrusneh.util.PregnancyCalculator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class WeekTrackerUi(
    val currentWeek: Int?,
    val growth: BabyGrowthWeek?,
)

@HiltViewModel
class WeekTrackerViewModel @Inject constructor(
    profileRepository: ProfileRepository,
) : ViewModel() {

    val ui = profileRepository.observeProfile().map { profile ->
        val lmp = profile?.lmpDateMillis
        val week = lmp?.let { PregnancyCalculator.currentPregnancyWeek(it) }
        val growth = week?.let { w ->
            val clamped = w.coerceIn(1, 40)
            BabyGrowthCatalog.forWeek(clamped)
        }
        WeekTrackerUi(week, growth)
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        WeekTrackerUi(null, null),
    )
}
