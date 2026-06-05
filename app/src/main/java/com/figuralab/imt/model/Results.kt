package com.figuralab.imt.model

import com.figuralab.imt.R

enum class BmiCategory(val labelRes: Int) {
    UNDERWEIGHT(R.string.bmi_underweight),
    NORMAL(R.string.bmi_normal),
    OVERWEIGHT(R.string.bmi_overweight),
    OBESE_1(R.string.bmi_obese_1),
    OBESE_2(R.string.bmi_obese_2),
    OBESE_3(R.string.bmi_obese_3)
}

data class BmiResult(
    val bmi: Double,
    val category: BmiCategory
)

data class CalorieResult(
    val bmr: Int,
    val maintenance: Int,
    val loss15: Int,
    val loss20: Int,
    val gain10: Int
)
