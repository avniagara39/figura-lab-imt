package com.figuralab.imt.ui.calories

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.figuralab.imt.R
import com.figuralab.imt.model.ActivityLevel
import com.figuralab.imt.model.CalorieResult
import com.figuralab.imt.model.Gender
import com.figuralab.imt.ui.components.CalorieResultCard
import com.figuralab.imt.ui.components.GenderSelector
import com.figuralab.imt.ui.components.NumberInputField
import com.figuralab.imt.ui.components.ResultCard
import com.figuralab.imt.util.HealthCalculations
import com.figuralab.imt.util.InputValidation

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CaloriesScreen(modifier: Modifier = Modifier) {
    var gender by rememberSaveable { mutableStateOf(Gender.MALE) }
    var age by rememberSaveable { mutableStateOf("") }
    var height by rememberSaveable { mutableStateOf("") }
    var weight by rememberSaveable { mutableStateOf("") }
    var activityLevel by rememberSaveable { mutableStateOf(ActivityLevel.SEDENTARY) }
    var activityExpanded by rememberSaveable { mutableStateOf(false) }

    var ageError by rememberSaveable { mutableStateOf<Int?>(null) }
    var heightError by rememberSaveable { mutableStateOf<Int?>(null) }
    var weightError by rememberSaveable { mutableStateOf<Int?>(null) }

    var result by remember { mutableStateOf<CalorieResult?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = stringResource(R.string.calories_title),
            style = MaterialTheme.typography.headlineMedium
        )

        GenderSelector(
            selected = gender,
            onSelected = { gender = it }
        )

        NumberInputField(
            value = age,
            onValueChange = {
                age = it
                ageError = null
            },
            label = stringResource(R.string.age),
            suffix = stringResource(R.string.age_hint),
            errorMessage = ageError?.let { stringResource(it) }
        )

        NumberInputField(
            value = height,
            onValueChange = {
                height = it
                heightError = null
            },
            label = stringResource(R.string.height),
            suffix = stringResource(R.string.height_hint),
            errorMessage = heightError?.let { stringResource(it) }
        )

        NumberInputField(
            value = weight,
            onValueChange = {
                weight = it
                weightError = null
            },
            label = stringResource(R.string.weight),
            suffix = stringResource(R.string.weight_hint),
            errorMessage = weightError?.let { stringResource(it) }
        )

        ExposedDropdownMenuBox(
            expanded = activityExpanded,
            onExpandedChange = { activityExpanded = it }
        ) {
            OutlinedTextField(
                value = stringResource(activityLevel.labelRes),
                onValueChange = {},
                readOnly = true,
                label = { Text(stringResource(R.string.activity_level)) },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = activityExpanded) },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = activityExpanded,
                onDismissRequest = { activityExpanded = false }
            ) {
                ActivityLevel.entries.forEach { level ->
                    DropdownMenuItem(
                        text = { Text(stringResource(level.labelRes)) },
                        onClick = {
                            activityLevel = level
                            activityExpanded = false
                        }
                    )
                }
            }
        }

        Button(
            onClick = {
                val ageErr = InputValidation.validateRequired(age)
                    ?: InputValidation.validateAge(age)
                val heightErr = InputValidation.validateRequired(height)
                    ?: InputValidation.validateHeight(height)
                val weightErr = InputValidation.validateRequired(weight)
                    ?: InputValidation.validateWeight(weight)

                ageError = ageErr?.messageRes
                heightError = heightErr?.messageRes
                weightError = weightErr?.messageRes

                if (ageErr == null && heightErr == null && weightErr == null) {
                    val ageValue = InputValidation.parseInt(age)!!
                    val heightValue = InputValidation.parseDouble(height)!!
                    val weightValue = InputValidation.parseDouble(weight)!!
                    result = HealthCalculations.calculateCalories(
                        gender = gender,
                        age = ageValue,
                        heightCm = heightValue,
                        weightKg = weightValue,
                        activityLevel = activityLevel
                    )
                } else {
                    result = null
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp)
        ) {
            Text(stringResource(R.string.calories_calculate))
        }

        result?.let { calorieResult ->
            Spacer(modifier = Modifier.height(8.dp))
            ResultCard(
                title = stringResource(R.string.result_bmr),
                value = "${calorieResult.bmr} ${stringResource(R.string.kcal_unit)}"
            )
            Spacer(modifier = Modifier.height(4.dp))
            CalorieResultCard(
                title = stringResource(R.string.result_maintenance),
                value = calorieResult.maintenance
            )
            CalorieResultCard(
                title = stringResource(R.string.result_loss_15),
                value = calorieResult.loss15
            )
            CalorieResultCard(
                title = stringResource(R.string.result_loss_20),
                value = calorieResult.loss20
            )
            CalorieResultCard(
                title = stringResource(R.string.result_gain_10),
                value = calorieResult.gain10
            )
        }
    }
}
