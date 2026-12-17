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

internal val EsdsIcons.ExtraSmall.StarFilled: ImageVector
    get() {
        if (_StarFilled != null) {
            return _StarFilled!!
        }
        _StarFilled = ImageVector.Builder(
            name = "ExtraSmall.StarFilled",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.196f, 1.139f)
                quadToRelative(0.193f, 0.028f, 0.373f, 0.106f)
                lineToRelative(0.172f, 0.09f)
                lineToRelative(0.159f, 0.116f)
                curveToRelative(0.15f, 0.125f, 0.272f, 0.28f, 0.359f, 0.456f)
                lineToRelative(2.31f, 4.68f)
                arcToRelative(1.25f, 1.25f, 0f, isMoreThanHalf = false, isPositiveArc = false, 0.937f, 0.682f)
                lineToRelative(5.167f, 0.755f)
                arcToRelative(1.4f, 1.4f, 0f, isMoreThanHalf = false, isPositiveArc = true, 1.161f, 1.727f)
                arcToRelative(1.4f, 1.4f, 0f, isMoreThanHalf = false, isPositiveArc = true, -0.383f, 0.669f)
                lineToRelative(-3.737f, 3.639f)
                arcToRelative(1.25f, 1.25f, 0f, isMoreThanHalf = false, isPositiveArc = false, -0.358f, 1.103f)
                lineToRelative(0.881f, 5.14f)
                arcToRelative(1.405f, 1.405f, 0f, isMoreThanHalf = false, isPositiveArc = true, -2.044f, 1.48f)
                lineToRelative(-4.614f, -2.426f)
                arcToRelative(1.25f, 1.25f, 0f, isMoreThanHalf = false, isPositiveArc = false, -1.159f, 0f)
                lineToRelative(-4.615f, 2.426f)
                verticalLineToRelative(0.001f)
                arcToRelative(1.41f, 1.41f, 0f, isMoreThanHalf = false, isPositiveArc = true, -1.484f, -0.105f)
                arcToRelative(1.4f, 1.4f, 0f, isMoreThanHalf = false, isPositiveArc = true, -0.577f, -1.184f)
                lineToRelative(0.02f, -0.195f)
                lineToRelative(0.88f, -5.136f)
                arcToRelative(1.25f, 1.25f, 0f, isMoreThanHalf = false, isPositiveArc = false, -0.358f, -1.104f)
                lineTo(1.55f, 10.422f)
                verticalLineToRelative(-0.001f)
                arcToRelative(1.4f, 1.4f, 0f, isMoreThanHalf = false, isPositiveArc = true, -0.358f, -1.44f)
                lineToRelative(0.074f, -0.183f)
                curveToRelative(0.086f, -0.176f, 0.207f, -0.333f, 0.358f, -0.46f)
                lineToRelative(0.16f, -0.115f)
                curveToRelative(0.165f, -0.104f, 0.352f, -0.173f, 0.547f, -0.2f)
                lineToRelative(5.161f, -0.754f)
                lineToRelative(0.001f, -0.001f)
                arcToRelative(1.25f, 1.25f, 0f, isMoreThanHalf = false, isPositiveArc = false, 0.939f, -0.681f)
                lineToRelative(2.308f, -4.68f)
                arcToRelative(1.4f, 1.4f, 0f, isMoreThanHalf = false, isPositiveArc = true, 0.519f, -0.571f)
                lineToRelative(0.173f, -0.09f)
                curveToRelative(0.178f, -0.08f, 0.372f, -0.121f, 0.568f, -0.121f)
                close()
            }
        }.build()

        return _StarFilled!!
    }

@Suppress("ObjectPropertyName")
private var _StarFilled: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.background(Color.White)) {
        Image(
            imageVector = EsdsIcons.ExtraSmall.StarFilled,
            contentDescription = null,
            modifier = Modifier.size(PreviewIconSize),
        )
    }
}
