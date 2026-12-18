package com.infomaniak.designsystem.core.model

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.TweenSpec
import androidx.compose.animation.core.tween
import kotlin.time.Duration

internal data class Transition(
    val duration: Duration,
    val delay: Duration,
    val timingFunction: CubicBezierEasing,
) {
    fun <T> toTween(): TweenSpec<T> = tween(
        durationMillis = duration.inWholeMilliseconds.toInt(),
        delayMillis = delay.inWholeMilliseconds.toInt(),
        easing = timingFunction,
    )
}
