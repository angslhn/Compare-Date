package com.angslhn.comparedate.ui.screen

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.angslhn.comparedate.helpers.validateDateInput
import com.angslhn.comparedate.ui.component.DateInput
import com.angslhn.comparedate.ui.component.ResultBox
import com.angslhn.comparedate.helpers.getDifference
import com.angslhn.comparedate.ui.font.Unbounded
import com.angslhn.comparedate.R

@Composable
fun Home() {
    val context = LocalContext.current

    var firstDate by remember { mutableStateOf(value = "") }
    var secondDate by remember { mutableStateOf(value = "") }
    var difference by remember { mutableStateOf(value = "") }

    Box(
        modifier = Modifier.fillMaxWidth().fillMaxHeight().background(color = Color.White).padding(horizontal = 30.dp),
        contentAlignment = Alignment.Center
    ) {
        Column (
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ResultBox(difference = difference)
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = stringResource(R.string.text_hint_input_date),
                fontFamily = Unbounded,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.primary,
                fontSize = 12.sp,
            )
            Spacer(modifier = Modifier.height(20.dp))
            DateInput(
                firstDate = firstDate,
                onChangeFirstDate = {
                    firstDate = validateDateInput(it)
                },
                secondDate = secondDate,
                onChangeSecondDate = {
                    secondDate = validateDateInput(it)
                }
            )
            Spacer(modifier = Modifier.height(20.dp))
            Row {
                Button(
                    modifier = Modifier.width(150.dp),
                    onClick = {
                        if (difference.isEmpty() && firstDate.length == 8 && secondDate.length == 8) {
                            difference = getDifference(context,firstDate, secondDate)
                        }
                    }
                ) {
                    Text(
                        text = stringResource(R.string.label_button_compare),
                        fontFamily = Unbounded,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        fontSize = 12.sp,
                    )
                }
                Spacer(modifier = Modifier.width(width = 15.dp))
                Button(
                    modifier = Modifier.width(150.dp),
                    onClick = {
                        difference = ""
                        firstDate = ""
                        secondDate = ""
                    }
                ) {
                    Text(
                        text = stringResource(R.string.label_button_reset),
                        fontFamily = Unbounded,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        fontSize = 12.sp,
                    )
                }
            }
        }
    }
}