/*
  Do not edit directly, this file was auto-generated.
*/

package com.infomaniak.designsystem.core.tokens

import androidx.compose.animation.core.FiniteAnimationSpec
import com.infomaniak.designsystem.core.model.Transition

internal data class TransitionImpl(
    val slow: Transition,
    val fast: Transition,
) : TransitionTokens {
    override fun <T> slow(): FiniteAnimationSpec<T> = slow.toTween()
    override fun <T> fast(): FiniteAnimationSpec<T> = fast.toTween()
}
