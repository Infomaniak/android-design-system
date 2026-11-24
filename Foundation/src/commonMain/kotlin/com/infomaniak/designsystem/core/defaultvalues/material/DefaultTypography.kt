@file:Suppress("INVISIBLE_MEMBER", "INVISIBLE_REFERENCE")

package com.infomaniak.designsystem.core.defaultvalues.material

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import com.infomaniak.designsystem.core.typography.infomaniakSans

// shortcut: Expressive styles are internal in Material 3 1.9, remove this access when Compose exposes them publicly.
internal val DefaultTypography: Typography = Typography().run {
    fun TextStyle.withInfomaniakSans() = copy(
        fontFamily = infomaniakSans(fontSize.value.coerceIn(14f, 32f).sp),
    )

    Typography(
        displayLarge = displayLarge.withInfomaniakSans(),
        displayMedium = displayMedium.withInfomaniakSans(),
        displaySmall = displaySmall.withInfomaniakSans(),
        headlineLarge = headlineLarge.withInfomaniakSans(),
        headlineMedium = headlineMedium.withInfomaniakSans(),
        headlineSmall = headlineSmall.withInfomaniakSans(),
        titleLarge = titleLarge.withInfomaniakSans(),
        titleMedium = titleMedium.withInfomaniakSans(),
        titleSmall = titleSmall.withInfomaniakSans(),
        bodyLarge = bodyLarge.withInfomaniakSans(),
        bodyMedium = bodyMedium.withInfomaniakSans(),
        bodySmall = bodySmall.withInfomaniakSans(),
        labelLarge = labelLarge.withInfomaniakSans(),
        labelMedium = labelMedium.withInfomaniakSans(),
        labelSmall = labelSmall.withInfomaniakSans(),
        displayLargeEmphasized = displayLargeEmphasized.withInfomaniakSans(),
        displayMediumEmphasized = displayMediumEmphasized.withInfomaniakSans(),
        displaySmallEmphasized = displaySmallEmphasized.withInfomaniakSans(),
        headlineLargeEmphasized = headlineLargeEmphasized.withInfomaniakSans(),
        headlineMediumEmphasized = headlineMediumEmphasized.withInfomaniakSans(),
        headlineSmallEmphasized = headlineSmallEmphasized.withInfomaniakSans(),
        titleLargeEmphasized = titleLargeEmphasized.withInfomaniakSans(),
        titleMediumEmphasized = titleMediumEmphasized.withInfomaniakSans(),
        titleSmallEmphasized = titleSmallEmphasized.withInfomaniakSans(),
        bodyLargeEmphasized = bodyLargeEmphasized.withInfomaniakSans(),
        bodyMediumEmphasized = bodyMediumEmphasized.withInfomaniakSans(),
        bodySmallEmphasized = bodySmallEmphasized.withInfomaniakSans(),
        labelLargeEmphasized = labelLargeEmphasized.withInfomaniakSans(),
        labelMediumEmphasized = labelMediumEmphasized.withInfomaniakSans(),
        labelSmallEmphasized = labelSmallEmphasized.withInfomaniakSans(),
    )
}
