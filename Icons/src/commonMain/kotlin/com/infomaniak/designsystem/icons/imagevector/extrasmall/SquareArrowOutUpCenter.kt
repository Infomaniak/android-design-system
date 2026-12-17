package com.infomaniak.designsystem.icons.imagevector.extrasmall

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.infomaniak.designsystem.icons.EsdsIcons
import com.infomaniak.designsystem.icons.PreviewIconSize

internal val EsdsIcons.ExtraSmall.SquareArrowOutUpCenter: ImageVector
    get() {
        if (_SquareArrowOutUpCenter != null) {
            return _SquareArrowOutUpCenter!!
        }
        _SquareArrowOutUpCenter = ImageVector.Builder(
            name = "ExtraSmall.SquareArrowOutUpCenter",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.25f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(16.2f, 9f)
                horizontalLineToRelative(1.2f)
                arcToRelative(1.2f, 1.2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 1.2f, 1.2f)
                verticalLineToRelative(9.6f)
                arcToRelative(1.2f, 1.2f, 0f, isMoreThanHalf = false, isPositiveArc = true, -1.2f, 1.2f)
                horizontalLineTo(6.6f)
                arcToRelative(1.2f, 1.2f, 0f, isMoreThanHalf = false, isPositiveArc = true, -1.2f, -1.2f)
                verticalLineToRelative(-9.6f)
                arcTo(1.2f, 1.2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 6.6f, 9f)
                horizontalLineToRelative(1.2f)
                moveTo(12f, 3f)
                verticalLineToRelative(8.4f)
                moveTo(15f, 6f)
                lineToRelative(-3f, -3f)
                lineToRelative(-3f, 3f)
            }
        }.build()

        return _SquareArrowOutUpCenter!!
    }

@Suppress("ObjectPropertyName")
private var _SquareArrowOutUpCenter: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.background(Color.White)) {
        Image(
            imageVector = EsdsIcons.ExtraSmall.SquareArrowOutUpCenter,
            contentDescription = null,
            modifier = Modifier.size(PreviewIconSize),
        )
    }
}
