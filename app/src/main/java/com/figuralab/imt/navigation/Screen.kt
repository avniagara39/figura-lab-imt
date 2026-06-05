package com.figuralab.imt.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.MonitorWeight
import androidx.compose.ui.graphics.vector.ImageVector
import com.figuralab.imt.R

enum class Screen(
    val route: String,
    val titleRes: Int,
    val icon: ImageVector
) {
    Bmi(
        route = "bmi",
        titleRes = R.string.nav_bmi,
        icon = Icons.Outlined.MonitorWeight
    ),
    Calories(
        route = "calories",
        titleRes = R.string.nav_calories,
        icon = Icons.Outlined.LocalFireDepartment
    )
}
