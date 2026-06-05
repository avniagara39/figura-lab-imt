package com.figuralab.imt.model

import com.figuralab.imt.R

enum class ActivityLevel(val factor: Double, val labelRes: Int) {
    SEDENTARY(1.2, R.string.activity_sedentary),
    LIGHT(1.375, R.string.activity_light),
    MODERATE(1.55, R.string.activity_moderate),
    HIGH(1.725, R.string.activity_high),
    VERY_HIGH(1.9, R.string.activity_very_high)
}
