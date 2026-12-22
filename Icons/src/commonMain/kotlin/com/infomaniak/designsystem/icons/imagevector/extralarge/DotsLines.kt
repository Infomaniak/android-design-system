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

internal val EsdsIcons.ExtraLarge.DotsLines: ImageVector
    get() {
        if (_DotsLines != null) {
            return _DotsLines!!
        }
        _DotsLines = ImageVector.Builder(
            name = "ExtraLarge.DotsLines",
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
                moveTo(3f, 5f)
                horizontalLineToRelative(0.01f)
                moveTo(3f, 12f)
                horizontalLineToRelative(0.01f)
                moveTo(3f, 19f)
                horizontalLineToRelative(0.01f)
                moveTo(8f, 5f)
                horizontalLineToRelative(13f)
                moveTo(8f, 12f)
                horizontalLineToRelative(13f)
                moveTo(8f, 19f)
                horizontalLineToRelative(13f)
            }
        }.build()

        return _DotsLines!!
    }

@Suppress("ObjectPropertyName")
private var _DotsLines: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.background(Color.White)) {
        Image(
            imageVector = EsdsIcons.ExtraLarge.DotsLines,
            contentDescription = null,
            modifier = Modifier.size(PreviewIconSize),
        )
    }
}
