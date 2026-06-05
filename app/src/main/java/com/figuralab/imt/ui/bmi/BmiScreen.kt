package com.figuralab.imt.ui.bmi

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
import androidx.compose.material3.MaterialTheme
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
import com.figuralab.imt.model.BmiResult
import com.figuralab.imt.model.Gender
import com.figuralab.imt.ui.components.GenderSelector
import com.figuralab.imt.ui.components.NumberInputField
import com.figuralab.imt.ui.components.ResultCard
import com.figuralab.imt.util.HealthCalculations
import com.figuralab.imt.util.InputValidation

@Composable
fun BmiScreen(modifier: Modifier = Modifier) {
    var gender by rememberSaveable { mutableStateOf(Gender.MALE) }
    var age by rememberSaveable { mutableStateOf("") }
    var height by rememberSaveable { mutableStateOf("") }
    var weight by rememberSaveable { mutableStateOf("") }

    var ageError by rememberSaveable { mutableStateOf<Int?>(null) }
    var heightError by rememberSaveable { mutableStateOf<Int?>(null) }
    var weightError by rememberSaveable { mutableStateOf<Int?>(null) }

    var result by remember { mutableStateOf<BmiResult?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = stringResource(R.string.bmi_title),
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
                    val heightValue = InputValidation.parseDouble(height)!!
                    val weightValue = InputValidation.parseDouble(weight)!!
                    result = HealthCalculations.calculateBmi(weightValue, heightValue)
                } else {
                    result = null
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp)
        ) {
            Text(stringResource(R.string.bmi_calculate))
        }

        result?.let { bmiResult ->
            Spacer(modifier = Modifier.height(8.dp))
            ResultCard(
                title = stringResource(R.string.bmi_result_title),
                value = HealthCalculations.formatBmi(bmiResult.bmi)
            )
            ResultCard(
                title = stringResource(R.string.bmi_category_title),
                value = stringResource(bmiResult.category.labelRes)
            )
        }
    }
}
