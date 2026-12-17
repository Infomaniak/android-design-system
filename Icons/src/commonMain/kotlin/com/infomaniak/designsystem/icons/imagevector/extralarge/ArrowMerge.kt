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

internal val EsdsIcons.ExtraLarge.ArrowMerge: ImageVector
    get() {
        if (_ArrowMerge != null) {
            return _ArrowMerge!!
        }
        _ArrowMerge = ImageVector.Builder(
            name = "ExtraLarge.ArrowMerge",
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
                moveToRelative(16f, 7f)
                lineToRelative(-4f, -4f)
                lineToRelative(-4f, 4f)
                moveToRelative(4f, -4f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 2.761f, -2.761f, 5f, -5f, 5f)
                horizontalLineTo(3f)
                moveToRelative(11.73f, -0.545f)
                arcTo(5f, 5f, 0f, isMoreThanHalf = false, isPositiveArc = false, 17f, 21f)
                horizontalLineToRelative(4f)
            }
        }.build()

        return _ArrowMerge!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMerge: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.background(Color.White)) {
        Image(
            imageVector = EsdsIcons.ExtraLarge.ArrowMerge,
            contentDescription = null,
            modifier = Modifier.size(PreviewIconSize),
        )
    }
}
