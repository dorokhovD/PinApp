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
public val ic_kids: ImageVector
    get() {
        if (_child_friendly != null) {
            return _child_friendly!!
        }
        _child_friendly =
            ImageVector.Builder(
                name = "child_friendly",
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
                        moveTo(7.43f, 21.58f)
                        quadTo(7f, 21.15f, 7f, 20.5f)
                        reflectiveQuadTo(7.43f, 19.43f)
                        reflectiveQuadTo(8.5f, 19f)
                        reflectiveQuadToRelative(1.08f, 0.43f)
                        reflectiveQuadTo(10f, 20.5f)
                        reflectiveQuadTo(9.58f, 21.58f)
                        reflectiveQuadTo(8.5f, 22f)
                        reflectiveQuadTo(7.43f, 21.58f)
                        close()
                        moveToRelative(11f, 0f)
                        quadTo(18f, 21.15f, 18f, 20.5f)
                        reflectiveQuadToRelative(0.43f, -1.07f)
                        reflectiveQuadTo(19.5f, 19f)
                        reflectiveQuadToRelative(1.08f, 0.43f)
                        reflectiveQuadTo(21f, 20.5f)
                        reflectiveQuadToRelative(-0.42f, 1.07f)
                        reflectiveQuadTo(19.5f, 22f)
                        reflectiveQuadTo(18.43f, 21.58f)
                        close()
                        moveTo(13.5f, 7.6f)
                        lineTo(9.6f, 2.9f)
                        quadTo(10.5f, 2.45f, 11.55f, 2.22f)
                        reflectiveQuadTo(13.8f, 2f)
                        quadToRelative(1.28f, 0f, 2.44f, 0.36f)
                        reflectiveQuadTo(18.3f, 3.4f)
                        lineTo(13.5f, 7.6f)
                        close()
                        moveTo(12f, 18f)
                        quadTo(9.93f, 18f, 8.46f, 16.54f)
                        reflectiveQuadTo(7f, 13f)
                        verticalLineTo(5.3f)
                        lineTo(6.5f, 4.7f)
                        quadTo(6.15f, 4.27f, 5.91f, 4.14f)
                        reflectiveQuadTo(5.4f, 4f)
                        quadTo(4.8f, 4f, 4.4f, 4.45f)
                        reflectiveQuadTo(4f, 5.5f)
                        horizontalLineTo(2f)
                        quadTo(2f, 4.07f, 2.99f, 3.04f)
                        reflectiveQuadTo(5.4f, 2f)
                        quadTo(6.15f, 2f, 6.78f, 2.35f)
                        reflectiveQuadToRelative(1.28f, 1.1f)
                        lineToRelative(10.7f, 12.9f)
                        quadToRelative(0.43f, 0.5f, 0.16f, 1.07f)
                        reflectiveQuadTo(18f, 18f)
                        horizontalLineTo(12f)
                        close()
                        moveToRelative(0f, -2f)
                        horizontalLineToRelative(3.85f)
                        lineTo(9f, 7.7f)
                        verticalLineTo(13f)
                        quadToRelative(0f, 1.25f, 0.88f, 2.13f)
                        reflectiveQuadTo(12f, 16f)
                        close()
                        moveToRelative(0.43f, -4.15f)
                        close()
                    }
                }
                .build()
        return _child_friendly!!
    }

private var _child_friendly: ImageVector? = null