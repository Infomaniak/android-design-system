package com.infomaniak.designsystem.catalog.typography

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight

internal class FontSampleSection(val title: String, val description: String, val samples: List<FontSample>)

internal class FontSample(
    val label: String,
    val text: String,
    val fontFeatureSettings: String? = null,
    /** Overrides the weight chosen on the screen. */
    val fontWeight: FontWeight? = null,
    /** Renders the sample with this Material style as is, ignoring the size, weight and italic chosen on the screen. */
    val typographyStyle: ((Typography) -> TextStyle)? = null,
)

private const val FeatureSampleText = "0123456789 1/2 (H) aegjlqty ilI1 @&"

internal val FontSampleSections: List<FontSampleSection> = listOf(
    FontSampleSection(
        title = "Latin basics",
        description = "Letters, digits and ASCII punctuation every screen relies on.",
        samples = listOf(
            FontSample("Uppercase", "ABCDEFGHIJKLMNOPQRSTUVWXYZ"),
            FontSample("Lowercase", "abcdefghijklmnopqrstuvwxyz"),
            FontSample("Digits", "0123456789"),
            FontSample("ASCII punctuation", "!\"#\$%&'()*+,-./:;<=>?@[\\]^_`{|}~"),
            FontSample("Look-alikes", "Il1| O0o · rn m · cl d · vv w · 5S 2Z 8B 6G"),
            FontSample("Pangram EN", "The quick brown fox jumps over the lazy dog."),
            FontSample("Pangram FR", "Portez ce vieux whisky au juge blond qui fume."),
            FontSample("Pangram DE", "Victor jagt zwölf Boxkämpfer quer über den großen Sylter Deich."),
            FontSample("Pangram IT", "Quel vituperabile xenofobo zelante assaggia il whisky ed esclama: alleluja!"),
        ),
    ),
    FontSampleSection(
        title = "Accented Latin",
        description = "Languages of Switzerland, Europe and beyond.",
        samples = listOf(
            FontSample("French", "àâæçéèêëîïôœùûüÿ ÀÂÆÇÉÈÊËÎÏÔŒÙÛÜŸ"),
            FontSample("German", "äöüß ÄÖÜẞ"),
            FontSample("Italian", "àèéìíîòóù ÀÈÉÌÒÙ"),
            FontSample("Spanish & Portuguese", "áéíñóúü ¿¡ ãõâêôç ÑÃÕ"),
            FontSample("Nordic", "åæø ÅÆØ ðþ ÐÞ"),
            FontSample("Polish & Czech", "ąćęłńóśźż ĄĆĘŁŃÓŚŹŻ čďěňřšťůž ČĎĚŇŘŠŤŮŽ"),
            FontSample("Hungarian & Romanian", "őű ŐŰ ăâîșț ĂÂÎȘȚ · cedilla şţ vs comma șț"),
            FontSample("Turkish", "ğĞ şŞ · I ı İ i"),
            FontSample("Baltic", "āēīū ļņķģ ėįų"),
            FontSample("Vietnamese", "Tiếng Việt: ằẳẵặ ềểễệ ổỗộ ửữự ỳỷỹỵ"),
            FontSample("IPA", "ə ɛ ɔ ʃ ʒ θ ð ŋ ɲ ʔ ˈ ː"),
        ),
    ),
    FontSampleSection(
        title = "Diacritics & vertical metrics",
        description = "Stacked marks and tall glyphs that may be clipped or collide between lines.",
        samples = listOf(
            FontSample("Capitals with marks", "ÅÉÎÕÜ ǺǼ Ṏ Ẫ Ậ Ể Ỗ Ữ"),
            FontSample("Descenders", "gjpqy ÇŞŢ ąęį Ųų"),
            FontSample("Line spacing", "Ẫ Ể Ỗ ÅÊ gjpqy\nẪ Ể Ỗ ÅÊ gjpqy\nẪ Ể Ỗ ÅÊ gjpqy"),
            FontSample("Precomposed vs combining", "é e\u0301 · ñ n\u0303 · ü u\u0308 · ǻ a\u030A\u0301"),
            FontSample("Marks on unusual bases", "x\u0301 q\u0308 ŋ\u030A ʃ\u0303 w\u0323"),
            FontSample(
                "Zalgo",
                "Z\u0324\u0354\u0367\u0311\u0313a\u0356\u032D\u0308\u0307l\u036E\u0312\u036Bg\u030C\u0317\u035A\u031Ao\u0319\u0314\u036E\u0307\u0350\u0307",
            ),
        ),
    ),
    FontSampleSection(
        title = "Greek & Cyrillic",
        description = "Italic Cyrillic has different letterforms, try the italic toggle.",
        samples = listOf(
            FontSample("Greek alphabet", "ΑΒΓΔΕΖΗΘΙΚΛΜΝΞΟΠΡΣΤΥΦΧΨΩ αβγδεζηθικλμνξοπρσςτυφχψω"),
            FontSample("Greek text", "Ξεσκεπάζω την ψυχοφθόρα βδελυγμία."),
            FontSample("Polytonic Greek", "ἀἁἂἃ ὠὡ ᾳ ῥ"),
            FontSample("Cyrillic alphabet", "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ абвгдеёжзийклмнопрстуфхцчшщъыьэюя"),
            FontSample("Cyrillic text", "Съешь же ещё этих мягких французских булок, да выпей чаю."),
            FontSample("Ukrainian & Serbian", "ґєії ҐЄІЇ · ђјљњћџ ЂЈЉЊЋЏ · бгдпт"),
        ),
    ),
    FontSampleSection(
        title = "Numbers",
        description = "Figures, fractions and everyday numeric formats.",
        samples = listOf(
            FontSample("Prices", "CHF 1’234.50 · 1\u202F234,50\u00A0€ · \$1,234.50"),
            FontSample("Dates & times", "03.12.2026 17:01 · 2026-12-03T17:01:45+01:00 · 9:30 AM"),
            FontSample("Phone number", "+41 22 820 35 44"),
            FontSample("Fractions", "½ ¼ ¾ ⅓ ⅔ ⅛ ⅞ ⅟"),
            FontSample("Superscripts", "x² y³ 10⁻⁶ ⁰¹²³⁴⁵⁶⁷⁸⁹ ⁿ"),
            FontSample("Subscripts", "H₂O CO₂ ₀₁₂₃₄₅₆₇₈₉"),
            FontSample("Ordinals", "1st 2nd 1er 2e 1ᵉʳ 2ᵉ nº 1ª №"),
            FontSample("Roman numerals", "Ⅰ Ⅱ Ⅲ Ⅳ Ⅻ ⅰ ⅱ ⅲ"),
            FontSample("Circled", "① ② ③ ⑨ ⑩ ⑳"),
        ),
    ),
    FontSampleSection(
        title = "Punctuation & spaces",
        description = "Typographic punctuation, and spaces shown between brackets to compare their widths.",
        samples = listOf(
            FontSample("Quotes", "«Bonjour» ‹oui› „Hallo“ ‚ja‘ “Hello” ‘hi’"),
            FontSample("Dashes", "- ‐ ‑ ‒ – — ― −"),
            FontSample("Misc", "… · • ‣ ※ † ‡ § ¶ ‰ ‱ ′ ″ ‴ ¿ ¡ ‽ ⁂"),
            FontSample("Legal", "© ® ™ ℗ ℠ ° ℮"),
            FontSample("Brackets", "( ) [ ] { } ⟨ ⟩ ⟦ ⟧ ⁅ ⁆"),
            FontSample(
                "Space, NBSP, thin, narrow NBSP, en, em, hair",
                "[ ] [\u00A0] [\u2009] [\u202F] [\u2002] [\u2003] [\u200A]",
            ),
            FontSample("French spacing", "Ça va\u202F? Oui\u202F! «\u202FMerci\u202F» — 10\u202F%"),
            FontSample("Zero-width, should all read “ab”", "a\u200Bb a\u00ADb a\u200Cb a\u200Db a\u2060b"),
        ),
    ),
    FontSampleSection(
        title = "Currencies",
        description = "Currency symbols and Swiss amount formats.",
        samples = listOf(
            FontSample("Symbols", "\$ € £ ¥ ¢ ₣ ₤ ₩ ₪ ₫ ₭ ₱ ₹ ₺ ₽ ₿ ₴ ₸ ₼ ₾ ฿"),
            FontSample("Swiss formats", "Fr. 12.– · CHF 1’000.– · 0.05 CHF"),
        ),
    ),
    FontSampleSection(
        title = "Symbols, arrows & math",
        description = "Symbols often used as text icons.",
        samples = listOf(
            FontSample("Math", "+ − × ÷ = ≠ ≈ ≤ ≥ ± ∞ √ ∑ ∏ ∫ ∂ ∆ ∇ µ π Ω"),
            FontSample("Sets & logic", "∈ ∉ ⊂ ⊃ ∩ ∪ ∅ ∧ ∨ ¬ ∀ ∃"),
            FontSample("Arrows", "← ↑ → ↓ ↔ ↕ ↖ ↗ ⇐ ⇒ ⇔ ↩ ↪ ↺ ↻ ⟶"),
            FontSample("Keyboard", "⌘ ⌥ ⇧ ⌃ ⌫ ⌦ ⏎ ⎋ ⇥ ␣"),
            FontSample("Shapes", "■ □ ▪ ▲ △ ▶ ▷ ▼ ◀ ◆ ◇ ○ ● ◯ ★ ☆"),
            FontSample("Checks & cards", "✓ ✔ ✗ ✘ ♠ ♣ ♥ ♦ ♡ ♪ ♫ ☀ ☼ ⚠"),
            FontSample("Enclosed", "Ⓐ Ⓑ Ⓒ 🄰 🄱 🅐 🅰"),
            FontSample("Box drawing", "┌─┬─┐\n│ │ │\n└─┴─┘"),
        ),
    ),
    FontSampleSection(
        title = "Ligatures, kerning & OpenType",
        description = "Both columns use the same feature, compare with the first row to spot its effect.",
        samples = listOf(
            FontSample("No feature", FeatureSampleText),
            FontSample("Ligatures", "fi fl ff ffi ffl ft fj · office affluent fjord"),
            FontSample("liga 0 · ligatures off", "fi fl ff ffi ffl ft fj · office affluent fjord", fontFeatureSettings = "liga 0"),
            FontSample("Kerning", "AV AW AY Ta Te To Tr Yo LT P. F, V. WAVE AVATAR"),
            FontSample("Code", "if (a != b && c >= d) { x -> y } // <= => === ::"),
            FontSample("tnum · tabular figures", "1111.11\n8888.88\n2026.07", fontFeatureSettings = "tnum"),
            FontSample("zero · slashed zero", "0 O 2026 0x00", fontFeatureSettings = "zero"),
            FontSample("frac · fractions", "1/2 3/4 15/16", fontFeatureSettings = "frac"),
            FontSample("case · case-sensitive forms", "(H) [H] {H} H-H H:H ¿H? «H»", fontFeatureSettings = "case"),
            FontSample("sups · superscripts", "x2 m3 E=mc2", fontFeatureSettings = "sups"),
            FontSample("ordn · ordinals", "1o 2a No", fontFeatureSettings = "ordn"),
        ) + (1..8).map { FontSample("ss0$it · stylistic set", FeatureSampleText, fontFeatureSettings = "ss0$it") },
    ),
    FontSampleSection(
        title = "Emoji",
        description = "Color emoji must keep working, and symbols drawn by the font must not steal emoji presentation.",
        samples = listOf(
            FontSample("Faces", "😀 😂 🥲 😍 🤔 🫠 🫨"),
            FontSample("Inline with text", "Merci 🙏 à tous ! Let’s ship 🚀 today."),
            FontSample("Skin tones", "👍 👍🏻 👍🏼 👍🏽 👍🏾 👍🏿"),
            FontSample(
                "ZWJ sequences",
                "👨\u200D👩\u200D👧\u200D👦 👩\u200D💻 🧑🏽\u200D🚀 🏳\uFE0F\u200D🌈 🏳\uFE0F\u200D⚧\uFE0F 🐻\u200D❄\uFE0F",
            ),
            FontSample(
                "Flags",
                "🇨🇭 🇫🇷 🇩🇪 🇮🇹 🇯🇵 🇺🇦 \uD83C\uDFF4\uDB40\uDC67\uDB40\uDC62\uDB40\uDC73\uDB40\uDC63\uDB40\uDC74\uDB40\uDC7F",
            ),
            FontSample("Keycaps", "1\uFE0F\u20E3 #\uFE0F\u20E3 *\uFE0F\u20E3"),
            FontSample(
                "Text by default, emoji with VS16",
                "❤ ❤\uFE0F · ☀ ☀\uFE0F · ⚠ ⚠\uFE0F · ↩ ↩\uFE0F · ▶ ▶\uFE0F · ⬆ ⬆\uFE0F",
            ),
            FontSample("Emoji by default, text with VS15", "⬜ ⬜\uFE0E · ⭐ ⭐\uFE0E · ✅ ✅\uFE0E · ⌚ ⌚\uFE0E"),
            FontSample("Recent emoji", "🫎 🪿 🙂\u200D↔\uFE0F 🐦\u200D🔥 🍋\u200D🟩"),
        ),
    ),
    FontSampleSection(
        title = "Right-to-left",
        description = "Arabic and Hebrew, alone and mixed with Latin text.",
        samples = listOf(
            FontSample("Arabic", "مرحبا بالعالم"),
            FontSample("Arabic-Indic digits", "٠١٢٣٤٥٦٧٨٩"),
            FontSample("Hebrew", "שלום עולם"),
            FontSample("Mixed directions", "Hello שלום 123 مرحبا world!"),
        ),
    ),
    FontSampleSection(
        title = "Chinese, Japanese & Korean",
        description = "CJK glyphs mixed with Latin should share a baseline and a line height.",
        samples = listOf(
            FontSample("Japanese", "日本語のテキストを表示します。"),
            FontSample("Kana", "ひらがな カタカナ ｶﾀｶﾅ"),
            FontSample("Japanese mixed with Latin", "Infomaniakのメールは2026年12月3日に届きました。"),
            FontSample("Simplified Chinese", "简体中文：你好，世界！"),
            FontSample("Traditional Chinese", "繁體中文：你好，世界！"),
            FontSample("Korean", "한국어: 안녕하세요, 세계!"),
            FontSample("Full-width forms", "ＡＢＣ ａｂｃ １２３ ！？（）"),
            FontSample("CJK punctuation", "「」『』【】〔〕、。・ー〜"),
        ),
    ),
    FontSampleSection(
        title = "Other scripts",
        description = "Complex scripts that rely on shaping.",
        samples = listOf(
            FontSample("Hindi", "नमस्ते दुनिया · क्ष त्र ज्ञ"),
            FontSample("Bengali", "হ্যালো বিশ্ব"),
            FontSample("Tamil", "வணக்கம் உலகம்"),
            FontSample("Thai", "สวัสดีชาวโลก · ปั้ญู"),
            FontSample("Khmer", "សួស្តីពិភពលោក"),
            FontSample("Georgian", "გამარჯობა მსოფლიო"),
            FontSample("Armenian", "Բարեւ աշխարհ"),
            FontSample("Ethiopic", "ሰላም ልዑል"),
        ),
    ),
    FontSampleSection(
        title = "Edge cases",
        description = "Wrapping, mixed content and code points apps rarely expect.",
        samples = listOf(
            FontSample("Long word", "Donaudampfschifffahrtsgesellschaftskapitänsmützenabzeichen"),
            FontSample("URL & email", "https://www.infomaniak.com/fr/kdrive?ref=42&lang=fr · support@infomaniak.com"),
            FontSample("Letterlike", "℃ ℉ K Å Ω ℓ ℮ ⅍"),
            FontSample("Mixed scripts", "Infomaniak · Ελλάδα · Россия · 日本 · العربية · 🇨🇭"),
            FontSample("Private use area", "[\uE000] [\uE001] [\uE200] [\uF8FF]"),
            FontSample("Replacement & unassigned", "[\uFFFD] [\u0378] [\u2FE0]"),
            FontSample(
                "Paragraph",
                "Les données de nos clients sont hébergées en Suisse, dans nos propres centres de données. " +
                    "Nous développons des solutions éthiques, respectueuses de la vie privée et qui valorisent l’écologie.",
            ),
        ),
    ),
    FontSampleSection(
        title = "Weights",
        description = "Every weight of the variable font, ignoring the weight chosen above.",
        samples = listOf(
            100 to "Thin",
            200 to "ExtraLight",
            300 to "Light",
            400 to "Regular",
            500 to "Medium",
            600 to "SemiBold",
            700 to "Bold",
            800 to "ExtraBold",
            900 to "Black",
        ).map { (weight, name) -> FontSample("$weight · $name", "Hamburgefonstiv 0123 Ågy €", fontWeight = FontWeight(weight)) },
    ),
    FontSampleSection(
        title = "Type scale",
        description = "Each Material style as is, with its own size, weight, line height and tracking.",
        samples = listOf(
            "displayLarge" to Typography::displayLarge,
            "displayMedium" to Typography::displayMedium,
            "displaySmall" to Typography::displaySmall,
            "headlineLarge" to Typography::headlineLarge,
            "headlineMedium" to Typography::headlineMedium,
            "headlineSmall" to Typography::headlineSmall,
            "titleLarge" to Typography::titleLarge,
            "titleMedium" to Typography::titleMedium,
            "titleSmall" to Typography::titleSmall,
            "bodyLarge" to Typography::bodyLarge,
            "bodyMedium" to Typography::bodyMedium,
            "bodySmall" to Typography::bodySmall,
            "labelLarge" to Typography::labelLarge,
            "labelMedium" to Typography::labelMedium,
            "labelSmall" to Typography::labelSmall,
        ).map { (name, style) -> FontSample(name, "Hamburgefonstiv Ågy 123", typographyStyle = style) },
    ),
)
