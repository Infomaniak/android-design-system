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

internal val EsdsIcons.ExtraSmall.TriangleExclamationMarkFilled: ImageVector
    get() {
        if (_TriangleExclamationMarkFilled != null) {
            return _TriangleExclamationMarkFilled!!
        }
        _TriangleExclamationMarkFilled = ImageVector.Builder(
            name = "ExtraSmall.TriangleExclamationMarkFilled",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(11.99f, 2.111f)
                arcToRelative(2.88f, 2.88f, 0f, isMoreThanHalf = false, isPositiveArc = true, 2.5f, 1.455f)
                lineToRelative(7.998f, 13.997f)
                lineToRelative(0.089f, 0.167f)
                arcTo(2.875f, 2.875f, 0f, isMoreThanHalf = false, isPositiveArc = true, 20f, 21.875f)
                lineTo(4f, 21.875f)
                arcToRelative(2.875f, 2.875f, 0f, isMoreThanHalf = false, isPositiveArc = true, -2.508f, -4.312f)
                lineTo(9.49f, 3.566f)
                arcToRelative(2.88f, 2.88f, 0f, isMoreThanHalf = false, isPositiveArc = true, 2.5f, -1.455f)
                moveTo(12f, 16.125f)
                arcToRelative(0.876f, 0.876f, 0f, isMoreThanHalf = false, isPositiveArc = false, 0f, 1.75f)
                horizontalLineToRelative(0.01f)
                arcToRelative(0.875f, 0.875f, 0f, isMoreThanHalf = false, isPositiveArc = false, 0f, -1.75f)
                close()
                moveTo(12f, 8.125f)
                arcToRelative(0.876f, 0.876f, 0f, isMoreThanHalf = false, isPositiveArc = false, -0.875f, 0.875f)
                verticalLineToRelative(4f)
                arcToRelative(0.875f, 0.875f, 0f, isMoreThanHalf = false, isPositiveArc = false, 1.75f, 0f)
                lineTo(12.875f, 9f)
                arcTo(0.875f, 0.875f, 0f, isMoreThanHalf = false, isPositiveArc = false, 12f, 8.125f)
            }
        }.build()

        return _TriangleExclamationMarkFilled!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleExclamationMarkFilled: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.background(Color.White)) {
        Image(
            imageVector = EsdsIcons.ExtraSmall.TriangleExclamationMarkFilled,
            contentDescription = null,
            modifier = Modifier.size(PreviewIconSize),
        )
    }
}
