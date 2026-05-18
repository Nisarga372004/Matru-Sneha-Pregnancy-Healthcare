package com.example.matrusneh.ui.health

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.matrusneh.data.repository.SymptomRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DangerSymptom(
    val id: String,
    val label: String,
    val advice: String,
)

@HiltViewModel
class HealthAlertViewModel @Inject constructor(
    private val symptomRepository: SymptomRepository,
) : ViewModel() {

    val symptoms = listOf(
        DangerSymptom(
            id = "swelling",
            label = "High swelling",
            advice = "Sudden swelling of face, hands, or feet can be serious. Lie on your left side, avoid salty foods, and call your doctor today or visit the nearest maternity unit.",
        ),
        DangerSymptom(
            id = "bleeding",
            label = "Bleeding",
            advice = "Any vaginal bleeding in pregnancy needs urgent review. Use a clean pad, avoid inserting anything, and go to the hospital or call emergency services now.",
        ),
        DangerSymptom(
            id = "headache",
            label = "Severe headache",
            advice = "Severe headache with vision changes can be preeclampsia warning. Rest in a dark room, check blood pressure if possible, and seek medical care immediately.",
        ),
        DangerSymptom(
            id = "movement",
            label = "Reduced baby movement",
            advice = "Fewer kicks than usual needs same-day assessment. Drink water, lie on your side for 2 hours, count movements—if still reduced, go to the hospital now.",
        ),
        DangerSymptom(
            id = "vision",
            label = "Blurred vision",
            advice = "Blurred vision with headache or upper tummy pain is urgent. Do not drive; ask someone to take you to care immediately.",
        ),
    )

    fun logSymptom(id: String) {
        viewModelScope.launch {
            symptomRepository.logSymptom(id)
        }
    }
}
