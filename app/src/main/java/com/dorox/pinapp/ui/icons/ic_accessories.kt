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
public val ic_accessories: ImageVector
    get() {
        if (_eyeglasses != null) {
            return _eyeglasses!!
        }
        _eyeglasses =
            ImageVector.Builder(
                name = "eyeglasses",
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
                        moveTo(6.85f, 15f)
                        quadToRelative(0.77f, 0f, 1.39f, -0.45f)
                        reflectiveQuadTo(9.1f, 13.38f)
                        lineTo(9.48f, 12.23f)
                        quadToRelative(0.4f, -1.2f, -0.2f, -2.21f)
                        reflectiveQuadTo(7.55f, 9f)
                        horizontalLineTo(4.03f)
                        lineTo(4.5f, 12.93f)
                        quadTo(4.63f, 13.8f, 5.29f, 14.4f)
                        reflectiveQuadTo(6.85f, 15f)
                        close()
                        moveToRelative(10.3f, 0f)
                        quadToRelative(0.9f, 0f, 1.56f, -0.6f)
                        reflectiveQuadTo(19.5f, 12.93f)
                        lineTo(19.98f, 9f)
                        horizontalLineToRelative(-3.5f)
                        quadToRelative(-1.13f, 0f, -1.73f, 1.02f)
                        reflectiveQuadToRelative(-0.2f, 2.23f)
                        lineToRelative(0.35f, 1.13f)
                        quadToRelative(0.25f, 0.72f, 0.86f, 1.17f)
                        reflectiveQuadTo(17.15f, 15f)
                        close()
                        moveTo(6.85f, 17f)
                        quadTo(5.2f, 17f, 3.96f, 15.91f)
                        reflectiveQuadTo(2.53f, 13.18f)
                        lineTo(2f, 9f)
                        horizontalLineTo(1f)
                        verticalLineTo(7f)
                        horizontalLineTo(7.55f)
                        quadToRelative(1.1f, 0f, 2.01f, 0.54f)
                        reflectiveQuadTo(11f, 9f)
                        horizontalLineToRelative(2.03f)
                        quadTo(13.55f, 8.07f, 14.46f, 7.54f)
                        reflectiveQuadTo(16.48f, 7f)
                        horizontalLineTo(23f)
                        verticalLineTo(9f)
                        horizontalLineTo(22f)
                        lineToRelative(-0.52f, 4.17f)
                        quadToRelative(-0.2f, 1.65f, -1.44f, 2.74f)
                        reflectiveQuadTo(17.15f, 17f)
                        quadToRelative(-1.43f, 0f, -2.56f, -0.81f)
                        reflectiveQuadTo(13f, 14.02f)
                        lineTo(12.63f, 12.9f)
                        quadToRelative(-0.05f, -0.17f, -0.1f, -0.36f)
                        reflectiveQuadTo(12.43f, 12f)
                        horizontalLineTo(11.58f)
                        quadToRelative(-0.05f, 0.3f, -0.1f, 0.49f)
                        reflectiveQuadToRelative(-0.1f, 0.36f)
                        lineTo(11f, 14f)
                        quadToRelative(-0.45f, 1.35f, -1.59f, 2.18f)
                        quadTo(8.28f, 17f, 6.85f, 17f)
                        close()
                    }
                }
                .build()
        return _eyeglasses!!
    }

private var _eyeglasses: ImageVector? = null