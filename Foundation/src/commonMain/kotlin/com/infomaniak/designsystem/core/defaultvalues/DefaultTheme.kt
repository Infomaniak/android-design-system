package com.infomaniak.designsystem.core.defaultvalues

import com.infomaniak.designsystem.core.defaultvalues.material.DefaultColorScheme
import com.infomaniak.designsystem.core.defaultvalues.material.DefaultTypography
import com.infomaniak.designsystem.core.theme.EsdsTheme

val DefaultTheme: EsdsTheme.Values = EsdsTheme.Values(
    icon = DefaultIconTokens,
    spacing = DefaultSpacingTokens,
    radius = DefaultRadiusTokens,
    opacity = DefaultOpacityTokens,
    materialColorScheme = DefaultColorScheme,
    extendedColorScheme = DefaultExtendedColorScheme,
    materialTypography = DefaultTypography,
)
