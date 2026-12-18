/*
  Do not edit directly, this file was auto-generated.
*/

package com.infomaniak.designsystem.core.defaultvalues.internal

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.graphics.Shape
import com.infomaniak.designsystem.core.model.Transition
import com.infomaniak.designsystem.primitivetokens.*
import kotlin.time.Duration.Companion.milliseconds

internal object IntermediateDefault {
  /*
    Extra-small icon size for dense, inline iconography.
   */
  val IconSizeXs: Dp = Scale16
  /*
    Small icon size for compact UI icons.
   */
  val IconSizeSm: Dp = Scale20
  /*
    Medium (default) icon size for standard UI icons.
   */
  val IconSizeMd: Dp = Scale24
  /*
    Large icon size for emphasized or feature icons.
   */
  val IconSizeLg: Dp = Scale32
  /*
    Extra-large icon size for prominent display icons.
   */
  val IconSizeXl: Dp = Scale40
  /*
    Fully transparent; invisible element.
   */
  val OpacityNone: Float = Opacity0
  /*
    Near-transparent ghost used for faint hints.
   */
  val OpacityGhost: Float = Opacity5
  /*
    Subtle opacity for barely-visible overlays.
   */
  val OpacitySubtle: Float = Opacity10
  /*
    Soft opacity for light overlays and washes.
   */
  val OpacitySoft: Float = Opacity25
  /*
    Medium opacity for balanced translucency.
   */
  val OpacityMedium: Float = Opacity50
  /*
    Strong opacity for prominent but translucent elements.
   */
  val OpacityStrong: Float = Opacity75
  /*
    Heavy opacity for near-opaque elements.
   */
  val OpacityHeavy: Float = Opacity90
  /*
    Fully opaque; no translucency.
   */
  val OpacityFull: Float = Opacity100
  /*
    No corner radius; sharp corners.
   */
  val RadiusNone: Shape = Radius0
  /*
    Extra-small radius for subtle rounding.
   */
  val RadiusXs: Shape = Radius2
  /*
    Small radius for slightly rounded corners.
   */
  val RadiusSm: Shape = Radius4
  /*
    Medium radius for default rounded corners.
   */
  val RadiusMd: Shape = Radius6
  /*
    Large radius for comfortably rounded corners.
   */
  val RadiusLg: Shape = Radius8
  /*
    Extra-large radius for prominently rounded corners.
   */
  val RadiusXl: Shape = Radius12
  /*
    2x-large radius for very rounded corners.
   */
  val Radius2xl: Shape = Radius16
  /*
    3x-large radius for heavily rounded corners.
   */
  val Radius3xl: Shape = Radius24
  /*
    4x-large radius for extremely rounded corners.
   */
  val Radius4xl: Shape = Radius32
  /*
    Fully rounded radius for pill and circular shapes.
   */
  val RadiusFull: Shape = Radius1000
  /*
    No spacing; zero gap.
   */
  val SpacingNone: Dp = Spacing0
  /*
    2x-small spacing for tight, dense layouts.
   */
  val Spacing2xs: Dp = Spacing2
  /*
    Extra-small spacing for compact groupings.
   */
  val SpacingXs: Dp = Spacing4
  /*
    Small spacing for closely related elements.
   */
  val SpacingSm: Dp = Spacing6
  /*
    Medium spacing for default gaps between elements.
   */
  val SpacingMd: Dp = Spacing8
  /*
    Large spacing for relaxed groupings.
   */
  val SpacingLg: Dp = Spacing12
  /*
    Extra-large spacing for distinct sections.
   */
  val SpacingXl: Dp = Spacing16
  /*
    2x-large spacing for separated sections.
   */
  val Spacing2xl: Dp = Spacing20
  /*
    3x-large spacing for clearly separated blocks.
   */
  val Spacing3xl: Dp = Spacing24
  /*
    4x-large spacing for major layout separation.
   */
  val Spacing4xl: Dp = Spacing32
  /*
    5x-large spacing for large layout gaps.
   */
  val Spacing5xl: Dp = Spacing40
  /*
    6x-large spacing for very large layout gaps.
   */
  val Spacing6xl: Dp = Spacing48
  /*
    7x-large spacing for major page-level separation.
   */
  val Spacing7xl: Dp = Spacing64
  /*
    8x-large spacing for the largest layout gaps.
   */
  val Spacing8xl: Dp = Spacing100
  val slow = Transition(
      duration = 300.milliseconds,
      delay = 10.milliseconds,
      timingFunction = CubicBezierEasing(0f, 0f, 0f, 0f),
  )
  val fast = Transition(
      duration = 300.milliseconds,
      delay = 10.milliseconds,
      timingFunction = CubicBezierEasing(0f, 0f, 0f, 0f),
  )
}
