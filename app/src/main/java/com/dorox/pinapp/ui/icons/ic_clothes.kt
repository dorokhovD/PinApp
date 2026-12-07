package com.dorox.pinapp.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

@Suppress("CheckReturnValue")
public val ic_clothes: ImageVector
    get() {
        if (_apparel != null) {
            return _apparel!!
        }
        _apparel =
            ImageVector.Builder(
                name = "apparel",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f,
            )
                .apply {
                    path(
                        fill = SolidColor(Color.Black),
                        fillAlpha = 1f,
                        stroke = null,
                        strokeAlpha = 1f,
                        strokeLineWidth = 1f,
                        strokeLineCap = StrokeCap.Butt,
                        strokeLineJoin = StrokeJoin.Bevel,
                        strokeLineMiter = 1f,
                        pathFillType = PathFillType.Companion.NonZero,
                    ) {
                        moveTo(6f, 10.95f)
                        lineTo(5f, 11.5f)
                        quadTo(4.65f, 11.7f, 4.25f, 11.6f)
                        reflectiveQuadTo(3.65f, 11.15f)
                        lineToRelative(-2f, -3.5f)
                        quadTo(1.45f, 7.3f, 1.55f, 6.9f)
                        reflectiveQuadTo(2f, 6.3f)
                        lineTo(7.75f, 3f)
                        horizontalLineTo(9.5f)
                        quadTo(9.73f, 3f, 9.86f, 3.14f)
                        reflectiveQuadTo(10f, 3.5f)
                        verticalLineTo(4f)
                        quadToRelative(0f, 0.82f, 0.59f, 1.41f)
                        reflectiveQuadTo(12f, 6f)
                        reflectiveQuadTo(13.41f, 5.41f)
                        reflectiveQuadTo(14f, 4f)
                        verticalLineTo(3.5f)
                        quadTo(14f, 3.27f, 14.14f, 3.14f)
                        reflectiveQuadTo(14.5f, 3f)
                        horizontalLineToRelative(1.75f)
                        lineTo(22f, 6.3f)
                        quadToRelative(0.35f, 0.2f, 0.45f, 0.6f)
                        reflectiveQuadToRelative(-0.1f, 0.75f)
                        lineToRelative(-2f, 3.5f)
                        quadToRelative(-0.2f, 0.35f, -0.59f, 0.44f)
                        quadTo(19.38f, 11.68f, 19f, 11.48f)
                        lineToRelative(-1f, -0.5f)
                        verticalLineTo(20f)
                        quadToRelative(0f, 0.43f, -0.29f, 0.71f)
                        reflectiveQuadTo(17f, 21f)
                        horizontalLineTo(7f)
                        quadTo(6.58f, 21f, 6.29f, 20.71f)
                        quadTo(6f, 20.43f, 6f, 20f)
                        verticalLineTo(10.95f)
                        close()
                        moveTo(8f, 7.6f)
                        verticalLineTo(19f)
                        horizontalLineToRelative(8f)
                        verticalLineTo(7.6f)
                        lineToRelative(3.1f, 1.7f)
                        lineTo(20.15f, 7.55f)
                        lineToRelative(-4.3f, -2.5f)
                        quadTo(15.48f, 6.32f, 14.44f, 7.16f)
                        reflectiveQuadTo(12f, 8f)
                        reflectiveQuadTo(9.56f, 7.16f)
                        quadTo(8.53f, 6.32f, 8.15f, 5.05f)
                        lineToRelative(-4.3f, 2.5f)
                        lineTo(4.9f, 9.3f)
                        lineTo(8f, 7.6f)
                        close()
                        moveToRelative(4f, 4.43f)
                        close()
                    }
                }
                .build()
        return _apparel!!
    }

private var _apparel: ImageVector? = null