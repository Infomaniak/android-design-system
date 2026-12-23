@file:Suppress("INVISIBLE_MEMBER", "INVISIBLE_REFERENCE")

package com.infomaniak.designsystem.core.typography

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.platform.Font
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

actual val InfomaniakSans: FontFamily = infomaniakSans(14.sp)

// shortcut: Compose's synchronous JVM resource font loader is internal, replace it when a public API can serve static themes.
internal actual fun infomaniakSans(opticalSize: TextUnit): FontFamily = FontFamily(
    (100..900 step 100).flatMap { weight ->
        val fontWeight = FontWeight(weight)
        listOf(
            Font(
                "infomaniak_sans.ttf",
                fontWeight,
                FontStyle.Normal,
                FontVariation.Settings(
                    fontWeight,
                    FontStyle.Normal,
                    FontVariation.opticalSizing(opticalSize),
                ),
            ),
            Font(
                "infomaniak_sans_italic.ttf",
                fontWeight,
                FontStyle.Italic,
                FontVariation.Settings(
                    fontWeight,
                    FontStyle.Italic,
                    FontVariation.opticalSizing(opticalSize),
                ),
            ),
        )
    },
)
