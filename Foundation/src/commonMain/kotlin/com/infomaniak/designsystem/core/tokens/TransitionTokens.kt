/*
  Do not edit directly, this file was auto-generated.
*/

package com.infomaniak.designsystem.core.tokens

import androidx.compose.runtime.Immutable
import com.infomaniak.designsystem.core.model.Transition
import androidx.compose.animation.core.FiniteAnimationSpec

@Immutable
data class TransitionTokens(
  val fast: Transition,
) : TransitionScheme {
  override fun <T> fast(): FiniteAnimationSpec<T> = fast.toTween()    
}

interface TransitionScheme {
  fun <T> fast(): FiniteAnimationSpec<T>
}