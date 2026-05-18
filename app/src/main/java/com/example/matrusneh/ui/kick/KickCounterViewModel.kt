package com.example.matrusneh.ui.kick

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.matrusneh.data.repository.KickRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class KickCounterViewModel @Inject constructor(
    private val kickRepository: KickRepository,
) : ViewModel() {

    private var lastTapMillis: Long = 0L

    val todayCount = kickRepository.todayKickCount().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        0,
    )

    val kicksPerHourWeek = kickRepository.kicksPerHourLastWeekFlow().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        List(24) { 0 },
    )

    /**
     * @return true if kick was recorded, false if debounced
     */
    fun registerKick(): Boolean {
        val now = System.currentTimeMillis()
        if (now - lastTapMillis < DEBOUNCE_MS) return false
        lastTapMillis = now
        viewModelScope.launch {
            kickRepository.recordKick(now)
        }
        return true
    }

    companion object {
        private const val DEBOUNCE_MS = 1_000L
    }
}
