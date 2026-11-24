package com.infomaniak.designsystem.core.typography

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import com.infomaniak.designsystem.core.R

actual val InfomaniakSans: FontFamily = FontFamily(
    (100..900 step 100).flatMap { weight ->
        listOf(
            Font(R.font.infomaniak_sans, FontWeight(weight), FontStyle.Normal),
            Font(R.font.infomaniak_sans_italic, FontWeight(weight), FontStyle.Italic),
        )
    },
)
