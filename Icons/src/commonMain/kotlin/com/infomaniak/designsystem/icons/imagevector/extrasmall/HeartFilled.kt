package com.infomaniak.designsystem.icons.imagevector.extrasmall

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.infomaniak.designsystem.icons.EsdsIcons
import com.infomaniak.designsystem.icons.PreviewIconSize

internal val EsdsIcons.ExtraSmall.HeartFilled: ImageVector
    get() {
        if (_HeartFilled != null) {
            return _HeartFilled!!
        }
        _HeartFilled = ImageVector.Builder(
            name = "ExtraSmall.HeartFilled",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(15.005f, 3.29f)
                arcToRelative(6.365f, 6.365f, 0f, isMoreThanHalf = false, isPositiveArc = true, 7.87f, 6.21f)
                lineToRelative(-0.005f, 0.25f)
                curveToRelative(-0.105f, 2.559f, -1.81f, 4.427f, -3.25f, 5.868f)
                lineToRelative(-0.012f, 0.011f)
                lineToRelative(-5.477f, 5.297f)
                arcToRelative(2.9f, 2.9f, 0f, isMoreThanHalf = false, isPositiveArc = true, -0.932f, 0.687f)
                arcToRelative(2.88f, 2.88f, 0f, isMoreThanHalf = false, isPositiveArc = true, -3.31f, -0.662f)
                lineToRelative(-5.497f, -5.323f)
                lineToRelative(-0.011f, -0.01f)
                curveToRelative(-1.487f, -1.486f, -3.256f, -3.42f, -3.256f, -6.118f)
                arcToRelative(6.377f, 6.377f, 0f, isMoreThanHalf = false, isPositiveArc = true, 7.868f, -6.198f)
                arcTo(6.37f, 6.37f, 0f, isMoreThanHalf = false, isPositiveArc = true, 12f, 4.985f)
                arcToRelative(6.37f, 6.37f, 0f, isMoreThanHalf = false, isPositiveArc = true, 3.006f, -1.696f)
            }
        }.build()

        return _HeartFilled!!
    }

@Suppress("ObjectPropertyName")
private var _HeartFilled: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.background(Color.White)) {
        Image(
            imageVector = EsdsIcons.ExtraSmall.HeartFilled,
            contentDescription = null,
            modifier = Modifier.size(PreviewIconSize),
        )
    }
}
