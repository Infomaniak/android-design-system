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

internal val EsdsIcons.ExtraSmall.LinesAlignRight: ImageVector
    get() {
        if (_LinesAlignRight != null) {
            return _LinesAlignRight!!
        }
        _LinesAlignRight = ImageVector.Builder(
            name = "ExtraSmall.LinesAlignRight",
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
                moveTo(21f, 5f)
                horizontalLineTo(3f)
                moveToRelative(18f, 7f)
                horizontalLineTo(9f)
                moveToRelative(12f, 7f)
                horizontalLineTo(7f)
            }
        }.build()

        return _LinesAlignRight!!
    }

@Suppress("ObjectPropertyName")
private var _LinesAlignRight: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.background(Color.White)) {
        Image(
            imageVector = EsdsIcons.ExtraSmall.LinesAlignRight,
            contentDescription = null,
            modifier = Modifier.size(PreviewIconSize),
        )
    }
}
