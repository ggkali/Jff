package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.TikTokCyan
import com.example.ui.theme.TikTokPink

@Composable
fun WhatsAppBrandIcon(
    modifier: Modifier = Modifier,
    color: Color = Color.White,
    iconSize: Dp = 26.dp
) {
    Canvas(modifier = modifier.size(iconSize)) {
        val w = size.width
        val h = size.height
        val strokeW = w * 0.10f
        val center = Offset(w * 0.52f, h * 0.48f)
        val radius = w * 0.36f

        drawCircle(
            color = color,
            radius = radius,
            center = center,
            style = Stroke(width = strokeW)
        )

        val tailPath = Path().apply {
            moveTo(w * 0.25f, h * 0.68f)
            lineTo(w * 0.15f, h * 0.87f)
            lineTo(w * 0.36f, h * 0.78f)
            close()
        }
        drawPath(tailPath, color = color)

        val handset = Path().apply {
            moveTo(w * 0.40f, h * 0.34f)
            quadraticTo(w * 0.37f, h * 0.48f, w * 0.48f, h * 0.58f)
            quadraticTo(w * 0.57f, h * 0.65f, w * 0.65f, h * 0.60f)
        }
        drawPath(
            path = handset,
            color = color,
            style = Stroke(width = strokeW * 1.15f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
    }
}

@Composable
fun InstagramBrandIcon(
    modifier: Modifier = Modifier,
    color: Color = Color.White,
    iconSize: Dp = 26.dp
) {
    Canvas(modifier = modifier.size(iconSize)) {
        val w = size.width
        val h = size.height
        val strokeW = w * 0.095f
        val inset = w * 0.14f

        drawRoundRect(
            color = color,
            topLeft = Offset(inset, inset),
            size = Size(w - inset * 2, h - inset * 2),
            cornerRadius = CornerRadius(w * 0.22f, w * 0.22f),
            style = Stroke(width = strokeW)
        )
        drawCircle(
            color = color,
            radius = w * 0.18f,
            center = Offset(w / 2f, h / 2f),
            style = Stroke(width = strokeW)
        )
        drawCircle(
            color = color,
            radius = w * 0.055f,
            center = Offset(w * 0.71f, h * 0.29f)
        )
    }
}

@Composable
fun TikTokBrandIcon(
    modifier: Modifier = Modifier,
    iconSize: Dp = 26.dp
) {
    Canvas(modifier = modifier.size(iconSize)) {
        val w = size.width
        val h = size.height
        val strokeW = w * 0.11f

        fun drawNote(dx: Float, dy: Float, tint: Color) {
            val path = Path().apply {
                moveTo(w * 0.58f + dx, h * 0.18f + dy)
                lineTo(w * 0.58f + dx, h * 0.64f + dy)
                cubicTo(
                    w * 0.58f + dx, h * 0.77f + dy,
                    w * 0.44f + dx, h * 0.83f + dy,
                    w * 0.35f + dx, h * 0.77f + dy
                )
                cubicTo(
                    w * 0.26f + dx, h * 0.71f + dy,
                    w * 0.29f + dx, h * 0.55f + dy,
                    w * 0.43f + dx, h * 0.55f + dy
                )
            }
            drawPath(
                path = path,
                color = tint,
                style = Stroke(width = strokeW, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
            val flag = Path().apply {
                moveTo(w * 0.58f + dx, h * 0.20f + dy)
                quadraticTo(w * 0.65f + dx, h * 0.34f + dy, w * 0.78f + dx, h * 0.36f + dy)
            }
            drawPath(
                path = flag,
                color = tint,
                style = Stroke(width = strokeW, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
        }

        drawNote(-w * 0.035f, -h * 0.025f, TikTokCyan)
        drawNote(w * 0.035f, h * 0.025f, TikTokPink)
        drawNote(0f, 0f, Color.White)
    }
}
