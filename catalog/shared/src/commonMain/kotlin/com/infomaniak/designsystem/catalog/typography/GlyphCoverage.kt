package com.infomaniak.designsystem.catalog.typography

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily

/**
 * Reads which characters the upright and italic fonts of [fontFamily] can draw, or returns null while loading or
 * when its font files can't be read on this platform.
 */
@Composable
internal expect fun rememberGlyphCoverage(fontFamily: FontFamily?): GlyphCoverage?

/** Finds the characters of a text that a font can't draw, which the platform then draws with a fallback font. */
internal class GlyphCoverage(private val upright: CmapCoverage, private val italic: CmapCoverage) {
    val characterCount: Int get() = upright.characterCount

    fun missingCodePoints(text: String, isItalic: Boolean): List<Int> {
        val coverage = if (isItalic) italic else upright
        return text.drawnCodePoints().filterNot { it in coverage }
    }
}

/** The distinct characters of a text that are drawn, ignoring the ones that only shape or select glyphs. */
internal fun String.drawnCodePoints(): List<Int> = toCodePoints().filterNot { it.isInvisible() }.distinct()

/** The characters a TrueType or OpenType font maps to a glyph, read from its `cmap` table. */
internal class CmapCoverage private constructor(private val starts: IntArray, private val ends: IntArray) {
    val characterCount: Int get() = starts.indices.sumOf { ends[it] - starts[it] + 1 }

    operator fun contains(codePoint: Int): Boolean {
        var low = 0
        var high = starts.lastIndex
        while (low <= high) {
            val middle = (low + high) ushr 1
            when {
                codePoint < starts[middle] -> high = middle - 1
                codePoint > ends[middle] -> low = middle + 1
                else -> return true
            }
        }
        return false
    }

    companion object {
        /** Returns null when [font] isn't a single font with a Unicode `cmap` subtable of format 4 or 12. */
        fun parse(font: ByteArray): CmapCoverage? = runCatching { FontBytes(font).readCoverage() }.getOrNull()

        private fun FontBytes.readCoverage(): CmapCoverage? {
            val cmap = (0 until u16(4)).map { 12 + it * 16 }.firstOrNull { tag(it) == "cmap" }?.let { u32(it + 8) } ?: return null
            val unicodeSubtables = (0 until u16(cmap + 2)).map { cmap + 4 + it * 8 }
                .filter { isUnicode(platformId = u16(it), encodingId = u16(it + 2)) }
                .map { cmap + u32(it + 4) }

            // Format 12 covers every plane, format 4 only the Basic Multilingual Plane.
            val ranges = unicodeSubtables.firstOrNull { u16(it) == 12 }?.let { readFormat12(it) }
                ?: unicodeSubtables.firstOrNull { u16(it) == 4 }?.let { readFormat4(it) }
                ?: return null
            return ranges.toCoverage()
        }

        private fun isUnicode(platformId: Int, encodingId: Int) = platformId == 0 || (platformId == 3 && encodingId in setOf(1, 10))

        private fun FontBytes.readFormat12(subtable: Int): List<IntRange> = (0 until u32(subtable + 12)).map {
            val group = subtable + 16 + it * 12
            u32(group)..u32(group + 4)
        }

        private fun FontBytes.readFormat4(subtable: Int): List<IntRange> {
            val segmentCountTimes2 = u16(subtable + 6)
            val endCodes = subtable + 14
            val startCodes = endCodes + segmentCountTimes2 + 2
            val idDeltas = startCodes + segmentCountTimes2
            val idRangeOffsets = idDeltas + segmentCountTimes2

            return (0 until segmentCountTimes2 step 2).flatMap { segment ->
                val start = u16(startCodes + segment)
                val delta = u16(idDeltas + segment)
                val rangeOffset = u16(idRangeOffsets + segment)
                (start..u16(endCodes + segment)).filter { char ->
                    val glyph = when {
                        char == 0xFFFF -> 0
                        rangeOffset == 0 -> (char + delta) and 0xFFFF
                        else -> u16(idRangeOffsets + segment + rangeOffset + 2 * (char - start)).let { if (it == 0) 0 else (it + delta) and 0xFFFF }
                    }
                    glyph != 0
                }.map { it..it }
            }
        }

        private fun List<IntRange>.toCoverage(): CmapCoverage {
            val merged = mutableListOf<IntRange>()
            sortedBy { it.first }.forEach { range ->
                val last = merged.lastOrNull()
                if (last != null && range.first <= last.last + 1) {
                    merged[merged.lastIndex] = last.first..maxOf(last.last, range.last)
                } else {
                    merged += range
                }
            }
            return CmapCoverage(IntArray(merged.size) { merged[it].first }, IntArray(merged.size) { merged[it].last })
        }
    }
}

private class FontBytes(private val bytes: ByteArray) {
    fun u16(offset: Int): Int = ((bytes[offset].toInt() and 0xFF) shl 8) or (bytes[offset + 1].toInt() and 0xFF)
    fun u32(offset: Int): Int = (u16(offset) shl 16) or u16(offset + 2)
    fun tag(offset: Int): String = (0 until 4).joinToString("") { bytes[offset + it].toInt().toChar().toString() }
}

internal fun String.toCodePoints(): List<Int> = buildList {
    var index = 0
    while (index < length) {
        val char = this@toCodePoints[index]
        val next = this@toCodePoints.getOrNull(index + 1)
        if (char.isHighSurrogate() && next?.isLowSurrogate() == true) {
            add(((char.code - 0xD800) shl 10) + (next.code - 0xDC00) + 0x10000)
            index += 2
        } else {
            add(char.code)
            index++
        }
    }
}

internal fun Int.codePointToString(): String = if (this < 0x10000) {
    this.toChar().toString()
} else {
    val offset = this - 0x10000
    charArrayOf((0xD800 + (offset shr 10)).toChar(), (0xDC00 + (offset and 0x3FF)).toChar()).concatToString()
}

internal fun Int.toUnicodeNotation(): String = "U+" + toString(16).uppercase().padStart(4, '0')

// Controls, joiners, variation selectors and tags shape or select glyphs but are never drawn themselves.
private fun Int.isInvisible(): Boolean = this < 0x20 || this in 0x7F..0x9F || this == 0xAD || this in 0x200B..0x200F ||
    this in 0x2028..0x202E || this in 0x2060..0x2064 || this in 0xFE00..0xFE0F || this == 0xFEFF ||
    this in 0xE0000..0xE007F || this in 0xE0100..0xE01EF
