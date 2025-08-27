package com.angslhn.comparedate.utils

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation

class DateVisualTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val raw = text.text.filter { it.isDigit() }.take(n = 8)

        val formattedText = StringBuilder()

        raw.forEachIndexed { index, char ->
            formattedText.append(char)
            if ((index == 1 || index == 3) && index != raw.lastIndex) {
                formattedText.append("-")
            }
        }

        val transformed = formattedText.toString()

        val offsetMapping = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int {
                val safeOffset = offset.coerceIn(0, raw.length)
                return when {
                    safeOffset <= 2 -> safeOffset
                    safeOffset <= 4 -> safeOffset + 1
                    else -> safeOffset + 2
                }.coerceAtMost(maximumValue = transformed.length)
            }

            override fun transformedToOriginal(offset: Int): Int {
                val safeOffset = offset.coerceIn(0, transformed.length)
                return when {
                    safeOffset <= 2 -> safeOffset
                    safeOffset <= 5 -> safeOffset - 1
                    else -> safeOffset - 2
                }.coerceAtMost(maximumValue = raw.length)
            }
        }

        return TransformedText(text = AnnotatedString(text = transformed), offsetMapping)
    }
}
