package com.shishusneh.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.sp

data class ChartPoint(val label: String, val value: Double)

@Composable
fun GrowthChart(
    data: List<ChartPoint>,
    modifier: Modifier = Modifier
) {
    val textMeasurer = rememberTextMeasurer()
    val pink = Color(0xFFFF80AB)
    val gridColor = Color(0x33AAAAAA)

    Canvas(modifier = modifier.fillMaxSize()) {
        if (data.size < 2) {
            return@Canvas
        }

        val leftPad = 48f
        val rightPad = 16f
        val topPad = 16f
        val bottomPad = 40f
        val w = size.width - leftPad - rightPad
        val h = size.height - topPad - bottomPad

        val minVal = data.minOf { it.value }
        val maxVal = data.maxOf { it.value }
        val range = (maxVal - minVal).coerceAtLeast(0.5)

        fun xFor(i: Int) = leftPad + i * (w / (data.size - 1))
        fun yFor(v: Double) = topPad + h - ((v - minVal) / range * h).toFloat()

        // Grid lines
        for (i in 0..4) {
            val y = topPad + (h / 4f) * i
            drawLine(gridColor, Offset(leftPad, y), Offset(size.width - rightPad, y), strokeWidth = 1f)
        }

        // Area path
        val areaPath = Path().apply {
            moveTo(xFor(0), yFor(data[0].value))
            for (i in 1 until data.size) lineTo(xFor(i), yFor(data[i].value))
            lineTo(xFor(data.size - 1), topPad + h)
            lineTo(xFor(0), topPad + h)
            close()
        }
        drawPath(
            path = areaPath,
            brush = Brush.verticalGradient(
                colors = listOf(pink.copy(alpha = 0.35f), pink.copy(alpha = 0f)),
                startY = topPad,
                endY = topPad + h
            )
        )

        // Line
        val linePath = Path().apply {
            moveTo(xFor(0), yFor(data[0].value))
            for (i in 1 until data.size) lineTo(xFor(i), yFor(data[i].value))
        }
        drawPath(linePath, color = pink, style = Stroke(width = 3f, cap = StrokeCap.Round))

        // Data points
        for (i in data.indices) {
            drawCircle(Color.White, radius = 5f, center = Offset(xFor(i), yFor(data[i].value)))
            drawCircle(pink, radius = 3.5f, center = Offset(xFor(i), yFor(data[i].value)))
        }

        // X-axis labels (show first, last, and every other)
        val labelStyle = TextStyle(fontSize = 9.sp, color = Color(0xFF888888))
        for (i in data.indices) {
            if (data.size <= 6 || i % (data.size / 4).coerceAtLeast(1) == 0 || i == data.size - 1) {
                val measured = textMeasurer.measure(data[i].label, labelStyle)
                drawText(
                    textMeasurer,
                    data[i].label,
                    topLeft = Offset(
                        xFor(i) - measured.size.width / 2f,
                        topPad + h + 6f
                    ),
                    style = labelStyle
                )
            }
        }
    }
}
