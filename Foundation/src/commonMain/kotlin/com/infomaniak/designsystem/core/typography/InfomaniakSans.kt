package com.infomaniak.designsystem.core.typography

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.TextUnit

/**
 * Infomaniak Sans, the official Infomaniak typeface.
 *
 * Every weight from 100 to 900 is declared, upright and italic, so that the platform's "Bold text" accessibility
 * setting resolves to a real weight of the variable font instead of a synthesized one.
 */
expect val InfomaniakSans: FontFamily

internal expect fun infomaniakSans(opticalSize: TextUnit): FontFamily
