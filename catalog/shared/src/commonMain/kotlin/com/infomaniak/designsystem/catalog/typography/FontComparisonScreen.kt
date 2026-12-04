package com.infomaniak.designsystem.catalog.typography

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.infomaniak.designsystem.catalog.DesignSystemTheme
import com.infomaniak.designsystem.core.theme.EsdsTheme.LocalEsdsTheme
import com.infomaniak.designsystem.core.theme.EsdsTheme.extendedColorScheme
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

private const val LeadingItemCount = 2 // Summary and custom text
private const val MaxListedMissingCharacters = 6

/**
 * Renders the same characters with the default Material font and with the font of the current theme, to spot where the
 * theme font differs or falls back to a system font.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
internal fun FontComparisonScreen(modifier: Modifier = Modifier) {
    val themeTypography = LocalEsdsTheme.current.materialTypography
    val themeFontFamily = themeTypography.bodyLarge.fontFamily
    val isThemeFontBundled = themeFontFamily != null && themeFontFamily != FontFamily.Default
    val coverage = rememberGlyphCoverage(themeFontFamily)

    val colors = MaterialTheme.extendedColorScheme
    val defaultTypography = remember { Typography() }
    val fonts = listOf(
        ComparedFont(name = "Material default", typography = defaultTypography, color = colors.datavizPink),
        ComparedFont(name = "Infomaniak Sans", typography = themeTypography, color = colors.datavizBlue),
    )

    var layout by rememberSaveable { mutableStateOf(ComparisonLayout.SideBySide) }
    var fontSize by rememberSaveable { mutableFloatStateOf(20f) }
    var fontWeight by rememberSaveable { mutableFloatStateOf(400f) }
    var isItalic by rememberSaveable { mutableStateOf(false) }
    var showGuides by rememberSaveable { mutableStateOf(true) }
    var isMissingOnly by rememberSaveable { mutableStateOf(false) }
    var areOptionsVisible by rememberSaveable { mutableStateOf(false) }
    var customText by rememberSaveable { mutableStateOf("") }

    val settings = ComparisonSettings(
        layout = layout,
        fontSize = fontSize.roundToInt().sp,
        fontWeight = FontWeight(fontWeight.roundToInt()),
        isItalic = isItalic,
        showGuides = showGuides,
    )

    val sections = remember(coverage, isItalic, isMissingOnly) {
        FontSampleSections.map { section ->
            val rows = section.samples.map { sample ->
                val isSampleItalic = isItalic && sample.typographyStyle == null
                SampleRowData(sample, coverage?.missingCodePoints(sample.text, isSampleItalic))
            }
            SectionData(section, rows.filter { !isMissingOnly || !it.missingCodePoints.isNullOrEmpty() })
        }.filter { it.rows.isNotEmpty() }
    }
    val headerIndices = remember(sections) {
        sections.runningFold(LeadingItemCount) { index, section -> index + 1 + section.rows.size }.dropLast(1)
    }

    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val selectedSectionIndex by remember(headerIndices) {
        derivedStateOf { headerIndices.indexOfLast { it <= listState.firstVisibleItemIndex }.coerceAtLeast(0) }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            Surface(color = MaterialTheme.colorScheme.surface) {
                Column {
                    TopAppBar(
                        title = { Text("Font comparison") },
                        actions = {
                            TextButton(onClick = { areOptionsVisible = !areOptionsVisible }) {
                                Text(if (areOptionsVisible) "Hide options" else "Options")
                            }
                        },
                    )
                    AnimatedVisibility(visible = areOptionsVisible) {
                        OptionsPanel(
                            layout = layout,
                            onLayoutChange = { layout = it },
                            fontSize = fontSize,
                            onFontSizeChange = { fontSize = it },
                            fontWeight = fontWeight,
                            onFontWeightChange = { fontWeight = it },
                            isItalic = isItalic,
                            onItalicChange = { isItalic = it },
                            showGuides = showGuides,
                            onShowGuidesChange = { showGuides = it },
                            isMissingOnly = isMissingOnly.takeIf { coverage != null },
                            onMissingOnlyChange = { isMissingOnly = it },
                        )
                    }
                    if (sections.isNotEmpty()) {
                        PrimaryScrollableTabRow(selectedTabIndex = selectedSectionIndex, edgePadding = 16.dp) {
                            sections.forEachIndexed { index, section ->
                                Tab(
                                    selected = index == selectedSectionIndex,
                                    onClick = { scope.launch { listState.animateScrollToItem(headerIndices[index]) } },
                                    text = { Text(section.section.title) },
                                )
                            }
                        }
                    }
                    Legend(fonts)
                    HorizontalDivider()
                }
            }
        },
    ) { innerPadding ->
        // Padding instead of content padding, so sticky headers stay below the top bar.
        LazyColumn(
            state = listState,
            modifier = Modifier.padding(top = innerPadding.calculateTopPadding()),
            contentPadding = PaddingValues(bottom = innerPadding.calculateBottomPadding() + 16.dp),
        ) {
            item(key = "summary") {
                Summary(isThemeFontBundled, coverage, sections = FontSampleSections, isItalic = isItalic)
            }
            item(key = "custom") {
                Column {
                    OutlinedTextField(
                        value = customText,
                        onValueChange = { customText = it },
                        label = { Text("Try your own text") },
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                    )
                    if (customText.isNotEmpty()) {
                        SampleRow(
                            data = SampleRowData(FontSample("Your text", customText), coverage?.missingCodePoints(customText, isItalic)),
                            fonts = fonts,
                            settings = settings,
                        )
                    }
                }
            }
            sections.forEach { section ->
                stickyHeader(key = "header-${section.section.title}") {
                    SectionHeader(section, hasCoverage = coverage != null)
                }
                items(section.rows, key = { "${section.section.title}-${it.sample.label}" }) { row ->
                    SampleRow(row, fonts, settings)
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.outlineVariant)
                }
            }
            if (sections.isEmpty()) {
                item(key = "empty") {
                    Text(
                        text = "Every sample is drawn by the font.",
                        modifier = Modifier.fillMaxWidth().padding(32.dp),
                        textAlign = TextAlign.Center,
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun OptionsPanel(
    layout: ComparisonLayout,
    onLayoutChange: (ComparisonLayout) -> Unit,
    fontSize: Float,
    onFontSizeChange: (Float) -> Unit,
    fontWeight: Float,
    onFontWeightChange: (Float) -> Unit,
    isItalic: Boolean,
    onItalicChange: (Boolean) -> Unit,
    showGuides: Boolean,
    onShowGuidesChange: (Boolean) -> Unit,
    isMissingOnly: Boolean?,
    onMissingOnlyChange: (Boolean) -> Unit,
) {
    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            ComparisonLayout.entries.forEachIndexed { index, entry ->
                SegmentedButton(
                    selected = entry == layout,
                    onClick = { onLayoutChange(entry) },
                    shape = SegmentedButtonDefaults.itemShape(index, ComparisonLayout.entries.size),
                    label = { Text(entry.label) },
                )
            }
        }
        LabeledSlider("Size", "${fontSize.roundToInt()} sp", fontSize, onFontSizeChange, 8f..72f)
        LabeledSlider("Weight", "${fontWeight.roundToInt()}", fontWeight, onFontWeightChange, 100f..900f, steps = 7)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = isItalic, onClick = { onItalicChange(!isItalic) }, label = { Text("Italic") })
            FilterChip(selected = showGuides, onClick = { onShowGuidesChange(!showGuides) }, label = { Text("Guides") })
            if (isMissingOnly != null) {
                FilterChip(
                    selected = isMissingOnly,
                    onClick = { onMissingOnlyChange(!isMissingOnly) },
                    label = { Text("Missing glyphs only") },
                )
            }
        }
    }
}

@Composable
private fun LabeledSlider(
    label: String,
    valueText: String,
    value: Float,
    onValueChange: (Float) -> Unit,
    range: ClosedFloatingPointRange<Float>,
    steps: Int = 0,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(label, style = MaterialTheme.typography.labelLarge, modifier = Modifier.width(56.dp))
        Slider(value = value, onValueChange = onValueChange, valueRange = range, steps = steps, modifier = Modifier.weight(1f))
        Text(
            text = valueText,
            style = MaterialTheme.typography.labelLarge,
            textAlign = TextAlign.End,
            modifier = Modifier.width(48.dp),
        )
    }
}

@Composable
private fun Legend(fonts: List<ComparedFont>) {
    Row(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        fonts.forEach { font ->
            Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(10.dp).background(font.color, CircleShape))
                Spacer(modifier = Modifier.width(8.dp))
                Text(font.name, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

@Composable
private fun Summary(isThemeFontBundled: Boolean, coverage: GlyphCoverage?, sections: List<FontSampleSection>, isItalic: Boolean) {
    val colors = MaterialTheme.extendedColorScheme
    val (containerColor, contentColor) = if (isThemeFontBundled) {
        MaterialTheme.colorScheme.surfaceContainerHigh to MaterialTheme.colorScheme.onSurface
    } else {
        colors.warningContainer to colors.onWarningContainer
    }
    Card(
        modifier = Modifier.fillMaxWidth().padding(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 8.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor, contentColor = contentColor),
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            when {
                !isThemeFontBundled -> {
                    Text("Infomaniak Sans isn't bundled on this platform", style = MaterialTheme.typography.titleSmall)
                    Text(
                        "Both columns use the same default font here. Run the Android app to compare them.",
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
                coverage == null -> Text("Reading the font’s character map…", style = MaterialTheme.typography.bodyMedium)
                else -> {
                    val samples = sections.flatMap { it.samples }
                    val fallbackCount = samples.count {
                        coverage.missingCodePoints(it.text, isItalic && it.typographyStyle == null).isNotEmpty()
                    }
                    Text(
                        "${samples.size - fallbackCount} of ${samples.size} samples are fully drawn by the font",
                        style = MaterialTheme.typography.titleSmall,
                    )
                    Text(
                        "Infomaniak Sans maps ${coverage.characterCount} characters. Characters it lacks are drawn by a " +
                            "system fallback font, so samples flagged as missing can't fully match the rest of the text.\n" +
                            "Fully covered samples can still differ in metrics, kerning or emoji presentation: use the guides to " +
                            "compare line boxes and baselines.",
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }
        }
    }
}

@Composable
private fun SectionHeader(section: SectionData, hasCoverage: Boolean) {
    Surface(color = MaterialTheme.colorScheme.surfaceContainer, modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(section.section.title, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                if (hasCoverage) {
                    val fallbackCount = section.rows.count { !it.missingCodePoints.isNullOrEmpty() }
                    Text(
                        text = "$fallbackCount/${section.rows.size} with fallback",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (fallbackCount == 0) {
                            MaterialTheme.extendedColorScheme.success
                        } else {
                            MaterialTheme.extendedColorScheme.warning
                        },
                    )
                }
            }
            Text(
                text = section.section.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun SampleRow(data: SampleRowData, fonts: List<ComparedFont>, settings: ComparisonSettings) {
    val sample = data.sample
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = sample.label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f),
            )
            data.missingCodePoints?.let { CoverageBadge(missingCount = it.size, characterCount = data.characterCount) }
        }
        Spacer(modifier = Modifier.height(8.dp))

        when (settings.layout) {
            ComparisonLayout.SideBySide -> Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                fonts.forEach { ComparisonCell(sample, it, settings, Modifier.weight(1f)) }
            }
            ComparisonLayout.Stacked -> Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                fonts.forEach { ComparisonCell(sample, it, settings, Modifier.fillMaxWidth()) }
            }
            ComparisonLayout.Overlay -> Box {
                fonts.forEach { font ->
                    GuidedText(
                        text = sample.text,
                        style = settings.styleOf(sample, font.typography),
                        textColor = font.color.copy(alpha = 0.75f),
                        guideColor = font.color,
                        showGuides = settings.showGuides,
                    )
                }
            }
        }

        if (!data.missingCodePoints.isNullOrEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = data.missingCodePoints.fallbackDescription(),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun ComparisonCell(sample: FontSample, font: ComparedFont, settings: ComparisonSettings, modifier: Modifier) {
    Box(
        modifier = modifier
            .drawBehind { drawRect(font.color, size = Size(3.dp.toPx(), size.height)) }
            .padding(start = 11.dp),
    ) {
        GuidedText(
            text = sample.text,
            style = settings.styleOf(sample, font.typography),
            textColor = MaterialTheme.colorScheme.onSurface,
            guideColor = font.color,
            showGuides = settings.showGuides,
        )
    }
}

/** Draws the line box and the baselines of the text, to compare the vertical metrics of both fonts. */
@Composable
private fun GuidedText(text: String, style: TextStyle, textColor: Color, guideColor: Color, showGuides: Boolean) {
    var layoutResult by remember { mutableStateOf<TextLayoutResult?>(null) }
    Text(
        text = text,
        style = style,
        color = textColor,
        onTextLayout = { layoutResult = it },
        modifier = Modifier.drawBehind {
            val result = layoutResult ?: return@drawBehind
            if (!showGuides) return@drawBehind
            val strokeWidth = 1.dp.toPx()
            drawRect(
                color = guideColor.copy(alpha = 0.4f),
                size = Size(result.size.width.toFloat(), result.size.height.toFloat()),
                style = Stroke(strokeWidth),
            )
            repeat(result.lineCount) { line ->
                val baseline = result.getLineBaseline(line)
                drawLine(guideColor.copy(alpha = 0.6f), Offset(0f, baseline), Offset(size.width, baseline), strokeWidth)
            }
        },
    )
}

@Composable
private fun CoverageBadge(missingCount: Int, characterCount: Int) {
    val colors = MaterialTheme.extendedColorScheme
    val isCovered = missingCount == 0
    Surface(
        color = if (isCovered) colors.successContainer else colors.warningContainer,
        contentColor = if (isCovered) colors.onSuccessContainer else colors.onWarningContainer,
        shape = MaterialTheme.shapes.small,
    ) {
        Text(
            text = if (isCovered) "In font" else "$missingCount/$characterCount missing",
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
        )
    }
}

private fun List<Int>.fallbackDescription(): String {
    val listed = take(MaxListedMissingCharacters).joinToString(" · ") { "${it.codePointToString()} ${it.toUnicodeNotation()}" }
    val remaining = size - MaxListedMissingCharacters
    return "Falls back: $listed" + if (remaining > 0) " · +$remaining more" else ""
}

private class ComparedFont(val name: String, val typography: Typography, val color: Color)

private class SectionData(val section: FontSampleSection, val rows: List<SampleRowData>)

/** [missingCodePoints] is null when the coverage of the font is unknown. */
private class SampleRowData(val sample: FontSample, val missingCodePoints: List<Int>?) {
    val characterCount: Int = sample.text.drawnCodePoints().size
}

private enum class ComparisonLayout(val label: String) {
    SideBySide("Side by side"),
    Stacked("Stacked"),
    Overlay("Overlay"),
}

private class ComparisonSettings(
    val layout: ComparisonLayout,
    val fontSize: TextUnit,
    val fontWeight: FontWeight,
    val isItalic: Boolean,
    val showGuides: Boolean,
) {
    fun styleOf(sample: FontSample, typography: Typography): TextStyle {
        val style = sample.typographyStyle?.invoke(typography) ?: typography.bodyLarge.copy(
            fontSize = fontSize,
            fontWeight = sample.fontWeight ?: fontWeight,
            fontStyle = if (isItalic) FontStyle.Italic else FontStyle.Normal,
            // Font metrics drive the line height, and letter spacing would disable ligatures.
            lineHeight = TextUnit.Unspecified,
            letterSpacing = 0.sp,
        )
        return sample.fontFeatureSettings?.let { style.copy(fontFeatureSettings = it) } ?: style
    }
}

@Preview
@Composable
private fun FontComparisonScreenPreview() {
    DesignSystemTheme {
        FontComparisonScreen()
    }
}
