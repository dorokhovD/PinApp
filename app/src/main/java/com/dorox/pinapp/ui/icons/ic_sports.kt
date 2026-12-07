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
public val ic_sports: ImageVector
    get() {
        if (_sports_soccer != null) {
            return _sports_soccer!!
        }
        _sports_soccer =
            ImageVector.Builder(
                name = "sports_soccer",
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
                        moveTo(12f, 22f)
                        quadTo(9.93f, 22f, 8.1f, 21.21f)
                        quadTo(6.28f, 20.43f, 4.93f, 19.08f)
                        quadTo(3.58f, 17.73f, 2.79f, 15.9f)
                        reflectiveQuadTo(2f, 12f)
                        quadTo(2f, 9.92f, 2.79f, 8.1f)
                        quadTo(3.58f, 6.27f, 4.93f, 4.93f)
                        quadTo(6.28f, 3.57f, 8.1f, 2.79f)
                        quadTo(9.93f, 2f, 12f, 2f)
                        reflectiveQuadToRelative(3.9f, 0.79f)
                        reflectiveQuadToRelative(3.17f, 2.14f)
                        quadToRelative(1.35f, 1.35f, 2.14f, 3.17f)
                        quadTo(22f, 9.92f, 22f, 12f)
                        reflectiveQuadToRelative(-0.79f, 3.9f)
                        reflectiveQuadToRelative(-2.14f, 3.17f)
                        quadToRelative(-1.35f, 1.35f, -3.17f, 2.14f)
                        reflectiveQuadTo(12f, 22f)
                        close()
                        moveTo(17f, 9.5f)
                        lineTo(18.35f, 9.05f)
                        lineTo(18.75f, 7.7f)
                        quadTo(17.95f, 6.5f, 16.83f, 5.64f)
                        reflectiveQuadTo(14.35f, 4.35f)
                        lineTo(13f, 5.3f)
                        verticalLineTo(6.7f)
                        lineToRelative(4f, 2.8f)
                        close()
                        moveTo(7f, 9.5f)
                        lineTo(11f, 6.7f)
                        verticalLineTo(5.3f)
                        lineTo(9.65f, 4.35f)
                        quadTo(8.3f, 4.77f, 7.18f, 5.64f)
                        reflectiveQuadTo(5.25f, 7.7f)
                        lineToRelative(0.4f, 1.35f)
                        lineTo(7f, 9.5f)
                        close()
                        moveTo(5.95f, 17.2f)
                        lineTo(7.1f, 17.1f)
                        lineTo(7.85f, 15.75f)
                        lineTo(6.4f, 11.4f)
                        lineTo(5f, 10.9f)
                        lineTo(4f, 11.65f)
                        quadToRelative(0f, 1.63f, 0.45f, 2.96f)
                        reflectiveQuadToRelative(1.5f, 2.59f)
                        close()
                        moveToRelative(7.33f, 2.7f)
                        quadTo(13.9f, 19.8f, 14.5f, 19.6f)
                        lineToRelative(0.7f, -1.5f)
                        lineTo(14.55f, 17f)
                        horizontalLineTo(9.45f)
                        lineTo(8.8f, 18.1f)
                        lineToRelative(0.7f, 1.5f)
                        quadToRelative(0.6f, 0.2f, 1.23f, 0.3f)
                        reflectiveQuadTo(12f, 20f)
                        reflectiveQuadToRelative(1.28f, -0.1f)
                        close()
                        moveTo(9.75f, 15f)
                        horizontalLineToRelative(4.5f)
                        lineToRelative(1.4f, -4f)
                        lineTo(12f, 8.45f)
                        lineTo(8.4f, 11f)
                        lineToRelative(1.35f, 4f)
                        close()
                        moveToRelative(8.3f, 2.2f)
                        quadToRelative(1.05f, -1.25f, 1.5f, -2.59f)
                        reflectiveQuadTo(20f, 11.65f)
                        lineToRelative(-1f, -0.7f)
                        lineTo(17.6f, 11.4f)
                        lineToRelative(-1.45f, 4.35f)
                        lineTo(16.9f, 17.1f)
                        lineToRelative(1.15f, 0.1f)
                        close()
                    }
                }
                .build()
        return _sports_soccer!!
    }

private var _sports_soccer: ImageVector? = null