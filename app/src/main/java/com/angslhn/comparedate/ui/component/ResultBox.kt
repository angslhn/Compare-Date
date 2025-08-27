package com.angslhn.comparedate.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.angslhn.comparedate.ui.font.Unbounded
import com.angslhn.comparedate.R

@Composable
fun ResultBox(difference: String) {
    Box(
        modifier = Modifier.fillMaxWidth()
            .clip(shape = RoundedCornerShape(size = 10.dp))
            .background(color = MaterialTheme.colorScheme.primary)
    )
    {
        Column(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 15.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        )
        {
            if (difference != "") {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = stringResource(id = R.string.text_information),
                    fontFamily = Unbounded,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center,
                    fontSize = 14.sp,
                    color = Color.White
                )
                Spacer(
                    modifier = Modifier.height(height = 15.dp)
                )
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = difference,
                    fontFamily = Unbounded,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center,
                    fontSize = 18.sp,
                    color = Color.White
                )
            } else {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = "———",
                    fontFamily = Unbounded,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center,
                    fontSize = 16.sp,
                    color = Color.White
                )

            }
        }
    }
}
