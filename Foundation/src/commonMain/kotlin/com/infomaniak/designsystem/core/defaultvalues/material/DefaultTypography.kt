package com.infomaniak.designsystem.core.defaultvalues.material

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import com.infomaniak.designsystem.core.typography.InfomaniakSans

internal val DefaultTypography: Typography = Typography().run {
    fun TextStyle.withInfomaniakSans() = copy(fontFamily = InfomaniakSans)

    copy(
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
    )
}
