package com.infomaniak.designsystem.catalog.typography

import androidx.compose.runtime.Composable
import androidx.compose.runtime.produceState
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontListFontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.ResourceFont
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
internal actual fun rememberGlyphCoverage(fontFamily: FontFamily?): GlyphCoverage? {
    val resources = LocalContext.current.resources
    return produceState<GlyphCoverage?>(initialValue = null, fontFamily, resources) {
        val fonts = (fontFamily as? FontListFontFamily)?.fonts?.filterIsInstance<ResourceFont>() ?: return@produceState
        value = withContext(Dispatchers.IO) {
            fun coverageOf(style: FontStyle): CmapCoverage? = fonts.firstOrNull { it.style == style }?.let { font ->
                resources.openRawResource(font.resId).use { CmapCoverage.parse(it.readBytes()) }
            }

            val upright = coverageOf(FontStyle.Normal) ?: return@withContext null
            GlyphCoverage(upright = upright, italic = coverageOf(FontStyle.Italic) ?: upright)
        }
    }.value
}
