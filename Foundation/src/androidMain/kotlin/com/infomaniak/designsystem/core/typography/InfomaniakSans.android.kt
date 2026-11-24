package com.infomaniak.designsystem.core.typography

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.infomaniak.designsystem.core.R

actual val InfomaniakSans: FontFamily = infomaniakSans(14.sp)

internal actual fun infomaniakSans(opticalSize: TextUnit): FontFamily = FontFamily(
    (100..900 step 100).flatMap { weight ->
        val fontWeight = FontWeight(weight)
        listOf(
            Font(
                resId = R.font.infomaniak_sans,
                weight = fontWeight,
                style = FontStyle.Normal,
                variationSettings = FontVariation.Settings(
                    fontWeight,
                    FontStyle.Normal,
                    FontVariation.opticalSizing(opticalSize),
                ),
            ),
            Font(
                resId = R.font.infomaniak_sans_italic,
                weight = fontWeight,
                style = FontStyle.Italic,
                variationSettings = FontVariation.Settings(
                    fontWeight,
                    FontStyle.Italic,
                    FontVariation.opticalSizing(opticalSize),
                ),
            ),
        )
    },
)
