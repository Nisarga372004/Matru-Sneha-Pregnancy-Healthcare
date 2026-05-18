package com.example.matrusneh.data.nutrition

enum class FoodCategory {
    Ragi,
    Greens,
    Pulses,
    Fruits,
    Dairy,
}

data class NutritionItem(
    val id: String,
    val category: FoodCategory,
    val nameEn: String,
    val nameKn: String,
    val benefitsEn: String,
    val benefitsKn: String,
    val frequencyEn: String,
    val frequencyKn: String,
)

object NutritionSampleData {
    val items: List<NutritionItem> = listOf(
        NutritionItem(
            id = "ragi_malt",
            category = FoodCategory.Ragi,
            nameEn = "Ragi malt (finger millet)",
            nameKn = "ರಾಗಿ ಮಾಲ್ಟ್",
            benefitsEn = "Rich in calcium and iron; supports bone health and energy.",
            benefitsKn = "ಕ್ಯಾಲ್ಸಿಯಂ ಮತ್ತು ಲೋಹದ ನಿಕರ; ಎಲುಬುಗಳ ಆರೋಗ್ಯ ಮತ್ತು ಉರ್ಜೆಗೆ ಸಹಾಯ.",
            frequencyEn = "3–4 times per week as porridge or roti",
            frequencyKn = "ವಾರಕ್ಕೆ ೩–೪ ಬಾರಿ ಅನ್ನ ಅಥವಾ ರೊಟ್ಟಿ",
        ),
        NutritionItem(
            id = "ragi_ball",
            category = FoodCategory.Ragi,
            nameEn = "Ragi mudde",
            nameKn = "ರಾಗಿ ಮುದ್ದೆ",
            benefitsEn = "High fibre; helps digestion and steady blood sugar.",
            benefitsKn = "ಹೆಚ್ಚಿನ ನಾರು; ಜೀರ್ಣಕ್ರಿಯೆ ಮತ್ತು ರಕ್ತದಲ್ಲಿನ ಸಕ್ಕರೆ ಸ್ಥಿರತೆ.",
            frequencyEn = "2–3 times per week with greens",
            frequencyKn = "ವಾರಕ್ಕೆ ೨–೩ ಬಾರಿ ಹಸಿರು ತರಕಾರಿಯೊಂದಿಗೆ",
        ),
        NutritionItem(
            id = "spinach",
            category = FoodCategory.Greens,
            nameEn = "Spinach & drumstick leaves",
            nameKn = "ಪಾಲಕ್ ಮತ್ತು ನುಗ್ಗೆ ಎಲೆಗಳು",
            benefitsEn = "Folate and iron for blood formation.",
            benefitsKn = "ರಕ್ತ ನಿರ್ಮಾಣಕ್ಕೆ ಫೋಲೇಟ್ ಮತ್ತು ಲೋಹ.",
            frequencyEn = "Daily in small portions",
            frequencyKn = "ಪ್ರತಿದಿನ ಸಣ್ಣ ಪ್ರಮಾಣದಲ್ಲಿ",
        ),
        NutritionItem(
            id = "amaranth",
            category = FoodCategory.Greens,
            nameEn = "Amaranth leaves (harive soppu)",
            nameKn = "ಹರಿವೆ ಸೊಪ್ಪು",
            benefitsEn = "Calcium, vitamins A and C.",
            benefitsKn = "ಕ್ಯಾಲ್ಸಿಯಂ, ವಿಟಮಿನ್ ಎ ಮತ್ತು ಸಿ.",
            frequencyEn = "3–5 times per week",
            frequencyKn = "ವಾರಕ್ಕೆ ೩–೫ ಬಾರಿ",
        ),
        NutritionItem(
            id = "tur_dal",
            category = FoodCategory.Pulses,
            nameEn = "Toor dal sambar",
            nameKn = "ತೊಗರಿ ಬೇಳೆ ಸಾಂಬಾರ್",
            benefitsEn = "Plant protein and folate for growth.",
            benefitsKn = "ಸಸ್ಯ ಪ್ರೋಟೀನ್ ಮತ್ತು ಬೆಳವಣಿಗೆಗೆ ಫೋಲೇಟ್.",
            frequencyEn = "Daily with rice or roti",
            frequencyKn = "ಪ್ರತಿದಿನ ಅನ್ನ ಅಥವಾ ರೊಟ್ಟಿಯೊಂದಿಗೆ",
        ),
        NutritionItem(
            id = "moong",
            category = FoodCategory.Pulses,
            nameEn = "Moong dal khichdi",
            nameKn = "ಹೆಸರು ಬೇಳೆ ಖಿಚಡಿ",
            benefitsEn = "Easy to digest protein and potassium.",
            benefitsKn = "ಸುಲಭವಾಗಿ ಜೀರ್ಣವಾಗುವ ಪ್ರೋಟೀನ್ ಮತ್ತು ಪೊಟ್ಯಾಶಿಯಂ.",
            frequencyEn = "2–4 times per week",
            frequencyKn = "ವಾರಕ್ಕೆ ೨–೪ ಬಾರಿ",
        ),
        NutritionItem(
            id = "guava",
            category = FoodCategory.Fruits,
            nameEn = "Guava & papaya",
            nameKn = "ಪೇರು ಮತ್ತು ಪಪಾಯ",
            benefitsEn = "Vitamin C and fibre; gentle natural sugars.",
            benefitsKn = "ವಿಟಮಿನ್ ಸಿ ಮತ್ತು ನಾರು; ಮೃದುವಾದ ನೈಸರ್ಗಿಕ ಸಕ್ಕರೆ.",
            frequencyEn = "1–2 servings daily when available",
            frequencyKn = "ಲಭ್ಯವಿದ್ದಾಗ ದಿನಕ್ಕೆ ೧–೨ ಬಾರಿ",
        ),
        NutritionItem(
            id = "banana",
            category = FoodCategory.Fruits,
            nameEn = "Banana",
            nameKn = "ಬಾಳೆಹಣ್ಣು",
            benefitsEn = "Potassium and quick energy; easy snack.",
            benefitsKn = "ಪೊಟ್ಯಾಶಿಯಂ ಮತ್ತು ತ್ವರಿತ ಉರ್ಜೆ; ಸುಲಭ ತಿಂಡಿ.",
            frequencyEn = "Daily if tolerated",
            frequencyKn = "ಸಹಿಸಿಕೊಂಡರೆ ಪ್ರತಿದಿನ",
        ),
        NutritionItem(
            id = "milk",
            category = FoodCategory.Dairy,
            nameEn = "Milk & curd",
            nameKn = "ಹಾಲು ಮತ್ತು ಮೊಸರು",
            benefitsEn = "Calcium and protein for bones and baby growth.",
            benefitsKn = "ಎಲುಬುಗಳು ಮತ್ತು ಶಿಶುವಿನ ಬೆಳವಣಿಗೆಗೆ ಕ್ಯಾಲ್ಸಿಯಂ ಮತ್ತು ಪ್ರೋಟೀನ್.",
            frequencyEn = "1–2 cups milk/yogurt combined daily",
            frequencyKn = "ದಿನಕ್ಕೆ ಒಟ್ಟು ೧–೨ ಕಪ್ ಹಾಲು/ಮೊಸರು",
        ),
        NutritionItem(
            id = "paneer",
            category = FoodCategory.Dairy,
            nameEn = "Paneer (moderate)",
            nameKn = "ಪನೀರ್ (ಮಿತ ಪ್ರಮಾಣ)",
            benefitsEn = "Concentrated protein and calcium.",
            benefitsKn = "ಗಾಢ ಪ್ರೋಟೀನ್ ಮತ್ತು ಕ್ಯಾಲ್ಸಿಯಂ.",
            frequencyEn = "2–3 times per week",
            frequencyKn = "ವಾರಕ್ಕೆ ೨–೩ ಬಾರಿ",
        ),
    )

    fun byCategory(cat: FoodCategory): List<NutritionItem> =
        items.filter { it.category == cat }
}
