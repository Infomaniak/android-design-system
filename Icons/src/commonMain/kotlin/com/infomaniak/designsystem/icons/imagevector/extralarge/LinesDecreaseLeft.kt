package com.infomaniak.designsystem.icons.imagevector.extralarge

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

internal val EsdsIcons.ExtraLarge.LinesDecreaseLeft: ImageVector
    get() {
        if (_LinesDecreaseLeft != null) {
            return _LinesDecreaseLeft!!
        }
        _LinesDecreaseLeft = ImageVector.Builder(
            name = "ExtraLarge.LinesDecreaseLeft",
            defaultWidth = 40.dp,
            defaultHeight = 40.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.35f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(15f, 12f)
                horizontalLineTo(3f)
                moveToRelative(0f, -7f)
                horizontalLineToRelative(18f)
                moveTo(9f, 19f)
                horizontalLineTo(3f)
            }
        }.build()

        return _LinesDecreaseLeft!!
    }

@Suppress("ObjectPropertyName")
private var _LinesDecreaseLeft: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.background(Color.White)) {
        Image(
            imageVector = EsdsIcons.ExtraLarge.LinesDecreaseLeft,
            contentDescription = null,
            modifier = Modifier.size(PreviewIconSize),
        )
    }
}
