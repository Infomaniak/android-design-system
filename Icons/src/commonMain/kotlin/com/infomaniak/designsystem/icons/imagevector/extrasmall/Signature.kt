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

internal val EsdsIcons.ExtraSmall.Signature: ImageVector
    get() {
        if (_Signature != null) {
            return _Signature!!
        }
        _Signature = ImageVector.Builder(
            name = "ExtraSmall.Signature",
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
                moveTo(9.35f, 21f)
                horizontalLineToRelative(12.734f)
                moveTo(3.719f, 9.849f)
                curveToRelative(-1.134f, -0.97f, -1.632f, -1.562f, -1.78f, -2.986f)
                curveToRelative(-0.14f, -1.348f, 0.486f, -2.74f, 1.427f, -3.45f)
                curveToRelative(1.308f, -0.988f, 2.86f, -0.058f, 3.73f, 1.252f)
                curveToRelative(0.94f, 1.42f, 1.754f, 5.526f, 1.816f, 7.287f)
                curveToRelative(0.071f, 1.999f, -0.254f, 3.815f, -1.09f, 5.552f)
                curveToRelative(-0.574f, 1.192f, -1.422f, 2.597f, -2.55f, 3.073f)
                curveToRelative(-1.023f, 0.431f, -2.134f, 0.27f, -2.34f, -1.189f)
                curveToRelative(-0.252f, -1.788f, 0.443f, -3.53f, 1.203f, -5.008f)
                curveToRelative(1.007f, -1.96f, 2.28f, -3.582f, 4.041f, -4.531f)
                curveToRelative(6.795f, -3.662f, 2.783f, 8.129f, 5.036f, 8.129f)
                reflectiveCurveToRelative(2.399f, -5.792f, 3.979f, -4.867f)
                curveToRelative(1.58f, 0.926f, -1.44f, 6.677f, 4.212f, 3.043f)
            }
        }.build()

        return _Signature!!
    }

@Suppress("ObjectPropertyName")
private var _Signature: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.background(Color.White)) {
        Image(
            imageVector = EsdsIcons.ExtraSmall.Signature,
            contentDescription = null,
            modifier = Modifier.size(PreviewIconSize),
        )
    }
}
