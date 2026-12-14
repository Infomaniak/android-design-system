package com.infomaniak.designsystem.icons.imagevector.extralarge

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

internal val EsdsIcons.ExtraLarge.ClockFilled: ImageVector
    get() {
        if (_ClockFilled != null) {
            return _ClockFilled!!
        }
        _ClockFilled = ImageVector.Builder(
            name = "ExtraLarge.ClockFilled",
            defaultWidth = 40.dp,
            defaultHeight = 40.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 1.125f)
                curveToRelative(6.006f, 0f, 10.875f, 4.869f, 10.875f, 10.875f)
                reflectiveCurveTo(18.006f, 22.875f, 12f, 22.875f)
                reflectiveCurveTo(1.125f, 18.006f, 1.125f, 12f)
                reflectiveCurveTo(5.994f, 1.125f, 12f, 1.125f)
                moveToRelative(0f, 4f)
                arcToRelative(0.875f, 0.875f, 0f, isMoreThanHalf = false, isPositiveArc = false, -0.875f, 0.875f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.331f, 0.187f, 0.634f, 0.483f, 0.782f)
                lineToRelative(4f, 2f)
                arcToRelative(0.875f, 0.875f, 0f, isMoreThanHalf = false, isPositiveArc = false, 0.784f, -1.564f)
                lineToRelative(-3.517f, -1.759f)
                verticalLineTo(6f)
                arcTo(0.875f, 0.875f, 0f, isMoreThanHalf = false, isPositiveArc = false, 12f, 5.125f)
            }
        }.build()

        return _ClockFilled!!
    }

@Suppress("ObjectPropertyName")
private var _ClockFilled: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.background(Color.White)) {
        Image(
            imageVector = EsdsIcons.ExtraLarge.ClockFilled,
            contentDescription = null,
            modifier = Modifier.size(PreviewIconSize),
        )
    }
}
