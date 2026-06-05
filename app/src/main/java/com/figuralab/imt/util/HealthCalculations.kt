package com.figuralab.imt.util

import com.figuralab.imt.R
import com.figuralab.imt.model.ActivityLevel
import com.figuralab.imt.model.BmiCategory
import com.figuralab.imt.model.BmiResult
import com.figuralab.imt.model.CalorieResult
import com.figuralab.imt.model.Gender
import kotlin.math.roundToInt

object HealthCalculations {

    fun calculateBmi(weightKg: Double, heightCm: Double): BmiResult {
        val heightM = heightCm / 100.0
        val bmi = weightKg / (heightM * heightM)
        return BmiResult(
            bmi = bmi,
            category = categorizeBmi(bmi)
        )
    }

    fun categorizeBmi(bmi: Double): BmiCategory = when {
        bmi < 18.5 -> BmiCategory.UNDERWEIGHT
        bmi < 25.0 -> BmiCategory.NORMAL
        bmi < 30.0 -> BmiCategory.OVERWEIGHT
        bmi < 35.0 -> BmiCategory.OBESE_1
        bmi < 40.0 -> BmiCategory.OBESE_2
        else -> BmiCategory.OBESE_3
    }

    fun calculateCalories(
        gender: Gender,
        age: Int,
        heightCm: Double,
        weightKg: Double,
        activityLevel: ActivityLevel
    ): CalorieResult {
        val bmr = mifflinStJeor(gender, age, heightCm, weightKg)
        val maintenance = (bmr * activityLevel.factor).roundToInt()
        return CalorieResult(
            bmr = bmr.roundToInt(),
            maintenance = maintenance,
            loss15 = (maintenance * 0.85).roundToInt(),
            loss20 = (maintenance * 0.80).roundToInt(),
            gain10 = (maintenance * 1.10).roundToInt()
        )
    }

    private fun mifflinStJeor(
        gender: Gender,
        age: Int,
        heightCm: Double,
        weightKg: Double
    ): Double {
        val base = 10.0 * weightKg + 6.25 * heightCm - 5.0 * age
        return when (gender) {
            Gender.MALE -> base + 5.0
            Gender.FEMALE -> base - 161.0
        }
    }

    fun formatBmi(bmi: Double): String = String.format("%.1f", bmi)
}

object InputValidation {

    data class FieldError(val messageRes: Int)

    fun validateAge(value: String): FieldError? {
        val number = parseNumber(value) ?: return FieldError(R.string.error_invalid_number)
        if (number !in 1.0..120.0) return FieldError(R.string.error_age_range)
        return null
    }

    fun validateHeight(value: String): FieldError? {
        val number = parseNumber(value) ?: return FieldError(R.string.error_invalid_number)
        if (number !in 50.0..250.0) return FieldError(R.string.error_height_range)
        return null
    }

    fun validateWeight(value: String): FieldError? {
        val number = parseNumber(value) ?: return FieldError(R.string.error_invalid_number)
        if (number !in 20.0..300.0) return FieldError(R.string.error_weight_range)
        return null
    }

    fun validateRequired(value: String): FieldError? {
        if (value.isBlank()) return FieldError(R.string.error_required)
        return null
    }

    private fun parseNumber(value: String): Double? {
        val trimmed = value.trim().replace(',', '.')
        if (trimmed.isEmpty()) return null
        return trimmed.toDoubleOrNull()
    }

    fun parseInt(value: String): Int? = parseNumber(value)?.roundToInt()
    fun parseDouble(value: String): Double? = parseNumber(value)
}
