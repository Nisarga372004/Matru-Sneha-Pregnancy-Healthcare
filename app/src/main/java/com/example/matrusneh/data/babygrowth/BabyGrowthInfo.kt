package com.example.matrusneh.data.babygrowth

data class BabyGrowthWeek(
    val week: Int,
    val milestoneEn: String,
    val milestoneKn: String,
    val careTipEn: String,
    val careTipKn: String,
)

/**
 * Summarized week-by-week notes (weeks 4–40). Kannada fields support local language UI.
 */
object BabyGrowthCatalog {
    private val weeks: List<BabyGrowthWeek> = buildList {
        for (w in 1..40) {
            add(
                BabyGrowthWeek(
                    week = w,
                    milestoneEn = milestoneForWeekEn(w),
                    milestoneKn = milestoneForWeekKn(w),
                    careTipEn = careTipEn(w),
                    careTipKn = careTipKn(w),
                ),
            )
        }
    }

    fun forWeek(week: Int): BabyGrowthWeek {
        val clamped = week.coerceIn(1, 40)
        return weeks[clamped - 1]
    }

    private fun milestoneForWeekEn(w: Int): String = when (w) {
        in 1..4 -> "Fertilization and implantation; early hormone changes."
        in 5..8 -> "Neural tube forming; heart begins to beat."
        in 9..12 -> "Major organs forming; first trimester screening window."
        in 13..16 -> "Baby moves; facial features refine."
        in 17..20 -> "Feeling flutters possible; anatomy scan period."
        in 21..24 -> "Rapid growth; lung development begins."
        in 25..28 -> "Eyes open; third trimester monitoring starts."
        in 29..32 -> "Brain growth; practice breathing movements."
        in 33..36 -> "Gaining weight; head may engage."
        else -> "Full term approaching; final growth and readiness."
    }

    private fun milestoneForWeekKn(w: Int): String = when (w) {
        in 1..4 -> "ಗರ್ಭಧಾರಣೆ ಮತ್ತು ನಾಳೀಯ ಬದಲಾವಣೆಗಳು."
        in 5..8 -> "ನರ ಮಂಡಲ ರಚನೆ; ಹೃದಯ ಬಡಿತ ಆರಂಭ."
        in 9..12 -> "ಮುಖ್ಯ ಅಂಗಗಳ ವಿಕಾಸ; ಮೊದಲ ತ್ರೈಮಾಸಿಕ ತಪಾಸಣೆ."
        in 13..16 -> "ಶಿಶುವಿನ ಚಲನೆ; ಮುಖದ ರಚನೆ ಸುಧಾರಣೆ."
        in 17..20 -> "ಚಲನೆಯ ಭಾವನೆ ಸಾಧ್ಯ; ರಚನಾತ್ಮಕ ಸ್ಕ್ಯಾನ್ ಅವಧಿ."
        in 21..24 -> "ವೇಗವಾದ ಬೆಳವಣಿಗೆ; ಫುಪ್ಪುಸಗಳ ವಿಕಾಸ."
        in 25..28 -> "ಕಣ್ಣುಗಳು ತೆರೆಯುವಿಕೆ; ಮೂರನೇ ತ್ರೈಮಾಸಿಕ ಮೇಲ್ವಿಚಾರಣೆ."
        in 29..32 -> "ಮೆದುಳಿನ ಬೆಳವಣಿಗೆ; ಉಸಿರಾಟದ ಅಭ್ಯಾಸ."
        in 33..36 -> "ತೂಕ ಹೆಚ್ಚಳ; ಶಿಶುವಿನ ತಲೆ ಸಂಯೋಜನೆ."
        else -> "ಪೂರ್ಣ ಅವಧಿ ಹತ್ತಿರ; ಅಂತಿಮ ಬೆಳವಣಿಗೆ."
    }

    private fun careTipEn(w: Int): String = when (w) {
        in 1..12 -> "Take folic acid as advised; rest and hydrate."
        in 13..27 -> "Balanced meals with iron-rich foods; stay active as guided."
        in 28..40 -> "Watch for danger signs; plan hospital route and support."
        else -> "Attend all check-ups; sleep on side when comfortable."
    }

    private fun careTipKn(w: Int): String = when (w) {
        in 1..12 -> "ವೈದ್ಯರ ಸಲಹೆಯಂತೆ ಫೋಲಿಕ್ ಆಮ್ಲ; ವಿಶ್ರಾಂತಿ ಮತ್ತು ನೀರು."
        in 13..27 -> "ಲೋಹಯುಕ್ತ ಆಹಾರ; ವೈದ್ಯರ ಮಾರ್ಗದರ್ಶನದಲ್ಲಿ ಚಟುವಟಿಕೆ."
        in 28..40 -> "ಅಪಾಯದ ಚಿಹ್ನೆಗಳ ಗಮನ; ಆಸ್ಪತ್ರೆ ಮಾರ್ಗ ಯೋಜನೆ."
        else -> "ಎಲ್ಲಾ ತಪಾಸಣೆಗಳು; ಆರಾಮದ ಬದಿಗೆ ಮಲಗುವಿಕೆ."
    }
}
