package com.angslhn.comparedate.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.angslhn.comparedate.R
import com.angslhn.comparedate.ui.font.Unbounded
import com.angslhn.comparedate.utils.DateVisualTransformation

@Composable
fun DateInput(
    firstDate: String,
    onChangeFirstDate: (String) -> Unit,
    secondDate: String,
    onChangeSecondDate: (String) -> Unit
) {
    Column {
        TextField(
            modifier = Modifier.width(width = 200.dp).height(height = 80.dp),
            label = {
                Text(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
                    text = stringResource(id = R.string.label_input_first_date),
                    fontFamily = Unbounded,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center
                )
            },
            textStyle = TextStyle(
                color = MaterialTheme.colorScheme.primary,
                fontFamily = Unbounded,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                textAlign = TextAlign.Center
            ),
            value = firstDate,
            onValueChange = onChangeFirstDate,
            singleLine = true,
            visualTransformation = DateVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            colors = TextFieldDefaults.colors(
                focusedLabelColor = MaterialTheme.colorScheme.primary,
                unfocusedLabelColor = MaterialTheme.colorScheme.primary,
                focusedContainerColor = Color(0xFFEAEAEA),
                unfocusedContainerColor = Color(0xFFEAEAEA)
            )
        )
        Spacer(modifier = Modifier.height(height = 20.dp))
        TextField(
            modifier = Modifier.width(width = 200.dp).height(height = 80.dp),
            label = {
                Text(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
                    text = stringResource(id = R.string.label_input_second_date),
                    fontFamily = Unbounded,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center,
                )
            },
            textStyle = TextStyle(
                color = MaterialTheme.colorScheme.primary,
                fontFamily = Unbounded,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                textAlign = TextAlign.Center
            ),
            value = secondDate,
            onValueChange = onChangeSecondDate,
            singleLine = true,
            visualTransformation = DateVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            colors = TextFieldDefaults.colors(
                focusedLabelColor = MaterialTheme.colorScheme.primary,
                unfocusedLabelColor = MaterialTheme.colorScheme.primary,
                focusedContainerColor = Color(0xFFEAEAEA),
                unfocusedContainerColor = Color(0xFFEAEAEA)
            )
        )
    }
}
