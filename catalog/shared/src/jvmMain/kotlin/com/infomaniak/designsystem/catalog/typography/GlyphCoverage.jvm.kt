package com.infomaniak.designsystem.catalog.typography

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily

// Infomaniak Sans is only bundled for Android.
@Composable
internal actual fun rememberGlyphCoverage(fontFamily: FontFamily?): GlyphCoverage? = null
