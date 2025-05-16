package org.app.rewheel.components.coupons


import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathOperation
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection


class TicketShape(
    private val notchRadius: Dp
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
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

        return Outline.Generic(finalPath)
    }
}