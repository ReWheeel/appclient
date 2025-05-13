package org.app.rewheel.components


import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathOperation
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection


class TicketShape(
    private val notchRadius: Dp
) : androidx.compose.ui.graphics.Shape {
    override fun createOutline(
        size: androidx.compose.ui.geometry.Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): androidx.compose.ui.graphics.Outline {
        val notchRadiusPx = with(density) { notchRadius.toPx() }

        // Cuerpo del ticket
        val rectPath = Path().apply {
            addRoundRect(
                RoundRect(
                    rect = Rect(0f, 0f, size.width, size.height),
                    cornerRadius = CornerRadius(12f, 12f)
                )
            )
        }

        // Círculos recortados en los lados
        val notchPath = Path().apply {
            // Izquierda
            addOval(
                Rect(
                    left = -notchRadiusPx,
                    top = size.height / 2 - notchRadiusPx,
                    right = notchRadiusPx,
                    bottom = size.height / 2 + notchRadiusPx
                )
            )
            // Derecha
            addOval(
                Rect(
                    left = size.width - notchRadiusPx,
                    top = size.height / 2 - notchRadiusPx,
                    right = size.width + notchRadiusPx,
                    bottom = size.height / 2 + notchRadiusPx
                )
            )
        }

        // Resta los circulos al rectángulo
        val finalPath = Path.combine(
            PathOperation.Difference,
            rectPath,
            notchPath
        )

        return androidx.compose.ui.graphics.Outline.Generic(finalPath)
    }
}