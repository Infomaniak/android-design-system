# Android Design System

## Structure

The library exposes two module types for consumption:

- **Foundation** — Core theme infrastructure with token definitions and `EsdsTheme.Values` composition
- **Theme*** — Theme implementations (e.g. `ThemeMail`, `ThemeCalendar`) that provide themed `EsdsTheme.Values` instances that can
  be consumed through composition local by providing it through `LocalEsdsTheme`
- **Icons** — Non-themable icons accessible through `EsdsIcons`. Each icon comes in multiple sizes to account of optical sizing.
  More details in icon's [README.md](Icons/README.md)

## Typography

Foundation bundles the variable **Infomaniak Sans** font (from `@infomaniak-design-system/fonts`, see
[`package-versions.json`](package-versions.json)) and exposes it as `InfomaniakSans`. Every `EsdsTheme.Values` provides a Material 3
`materialTypography` whose 15 styles use it, so pass it to `MaterialTheme` alongside the color scheme:

```kotlin
MaterialTheme(
    colorScheme = esdsTheme.materialColorScheme,
    typography = esdsTheme.materialTypography,
    content = content,
)
```

Text that doesn't read `MaterialTheme.typography` (e.g. `BasicText`, Views, WebViews) won't use the font. The desktop target keeps
the default font.

Compose only drives the font's weight and italic axes. Its optical size axis (`opsz`) stays at its default value (14) for every
style, headings included.

To avoid decompressing the font at its first use, consuming apps should keep it uncompressed in their APK:

```kotlin
android {
    androidResources { noCompress += "ttf" }
}
```

The font files aren't generated. To update them, copy `infomaniak_sans.ttf` and `infomaniak_sans_italic.ttf` from the new
`@infomaniak-design-system/fonts` release into `Foundation/src/androidMain/res/font/`, keeping these names, then bump its version
in [`package-versions.json`](package-versions.json).

## Material tokens

The README for the material tokens generator script can be found in [`scripts/README.md`](scripts/README.md).

These colors must be consumed to support material functionalities such as accessibility settings for contrasts or user's system
colors.

## Post-generation setup

Tokens are generated through PRs automatically opened on this repo, but those PRs are incomplete and can't be consumed as-is.

The generated code only produces internal instances for the classes defined in
the [tokens](Foundation/src/main/kotlin/com/infomaniak/designsystem/core/tokens) folder.

Each theme module also needs a **public `EsdsTheme.Values` instance** that groups those internal tokens together. One instance
must be created manually per exposed theme (light, dark, etc.).

The different dimensions for light/dark/etc. should be the following and will be used according to the user's accessibility
settings:

* Light
* LightMediumContrast
* LightHighContrast
* Dark
* DarkMediumContrast
* DarkHighContrast

The new instances are stored at the module's root level like the other token instances.

### Example

`MailLightTheme` should look like:

```kotlin
val MailLightTheme: EsdsTheme.Values = EsdsTheme.Values(
    icon = MailLightIconTokens,
    spacing = MailLightSpacingTokens,
    radius = MailLightRadiusTokens,
    materialColorScheme = LightScheme,
)
```
