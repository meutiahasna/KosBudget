package app.project.kel3.ui.components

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
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Custom House + Wallet logo mark matching the KosBudget brand identity.
 */
@Composable
fun KosBudgetLogoMark(
    modifier: Modifier = Modifier,
    size: Dp = 96.dp,
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height

        // Sparkles
        drawSparkle(Offset(w * 0.14f, h * 0.44f), w * 0.055f, Color(0xFFFACC15))
        drawSparkle(Offset(w * 0.87f, h * 0.56f), w * 0.055f, Color(0xFFFACC15))

        // House wall outline
        val wallPath = Path().apply {
            moveTo(w * 0.23f, h * 0.43f)
            lineTo(w * 0.23f, h * 0.84f)
            lineTo(w * 0.77f, h * 0.84f)
            lineTo(w * 0.77f, h * 0.43f)
        }
        drawPath(
            path = wallPath,
            color = Color(0xFF5B44D6),
            style = Stroke(width = w * 0.065f, cap = StrokeCap.Round, join = StrokeJoin.Round),
        )

        // House roof
        val roofPath = Path().apply {
            moveTo(w * 0.13f, h * 0.47f)
            lineTo(w * 0.50f, h * 0.17f)
            lineTo(w * 0.87f, h * 0.47f)
        }
        drawPath(
            path = roofPath,
            color = Color(0xFF5B44D6),
            style = Stroke(width = w * 0.08f, cap = StrokeCap.Round, join = StrokeJoin.Round),
        )

        // Green cash bill peeking from wallet
        rotate(degrees = -12f, pivot = Offset(w * 0.52f, h * 0.49f)) {
            drawRoundRect(
                color = Color(0xFF4ADE80),
                topLeft = Offset(w * 0.37f, h * 0.38f),
                size = Size(w * 0.28f, h * 0.18f),
                cornerRadius = CornerRadius(w * 0.03f, w * 0.03f),
            )
            drawRoundRect(
                color = Color(0xFF16A34A),
                topLeft = Offset(w * 0.41f, h * 0.41f),
                size = Size(w * 0.20f, h * 0.10f),
                cornerRadius = CornerRadius(w * 0.02f, w * 0.02f),
                style = Stroke(width = w * 0.018f),
            )
        }

        // Wallet body
        drawRoundRect(
            color = Color(0xFF8B74F9),
            topLeft = Offset(w * 0.29f, h * 0.47f),
            size = Size(w * 0.42f, h * 0.31f),
            cornerRadius = CornerRadius(w * 0.06f, w * 0.06f),
        )
        drawRoundRect(
            color = Color(0xFF4630B8),
            topLeft = Offset(w * 0.29f, h * 0.47f),
            size = Size(w * 0.42f, h * 0.31f),
            cornerRadius = CornerRadius(w * 0.06f, w * 0.06f),
            style = Stroke(width = w * 0.03f),
        )

        // Wallet clasp strap
        drawRoundRect(
            color = Color(0xFF5B44D6),
            topLeft = Offset(w * 0.56f, h * 0.56f),
            size = Size(w * 0.19f, h * 0.13f),
            cornerRadius = CornerRadius(w * 0.05f, w * 0.05f),
        )
        drawCircle(
            color = Color(0xFFEDE7FF),
            radius = w * 0.028f,
            center = Offset(w * 0.625f, h * 0.625f),
        )
    }
}

/**
 * Cute friendly student character with smartphone for Splash Screen.
 */
@Composable
fun SplashStudentIllustration(
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Soft lavender aura behind character
        drawCircle(
            color = Color(0xFFE7DFFF),
            radius = w * 0.36f,
            center = Offset(w * 0.46f, h * 0.56f),
        )

        // Hoodie shoulders & torso
        val torsoPath = Path().apply {
            moveTo(w * 0.18f, h * 0.98f)
            quadraticTo(w * 0.22f, h * 0.68f, w * 0.45f, h * 0.68f)
            quadraticTo(w * 0.68f, h * 0.68f, w * 0.72f, h * 0.98f)
            close()
        }
        drawPath(torsoPath, color = Color(0xFFA794F8))
        drawPath(
            torsoPath,
            color = Color(0xFF4630B8),
            style = Stroke(width = w * 0.015f, join = StrokeJoin.Round),
        )

        // Hoodie strings
        drawLine(
            color = Color.White,
            start = Offset(w * 0.39f, h * 0.72f),
            end = Offset(w * 0.38f, h * 0.86f),
            strokeWidth = w * 0.016f,
            cap = StrokeCap.Round,
        )
        drawLine(
            color = Color.White,
            start = Offset(w * 0.50f, h * 0.72f),
            end = Offset(w * 0.51f, h * 0.86f),
            strokeWidth = w * 0.016f,
            cap = StrokeCap.Round,
        )

        // Hair back
        drawCircle(
            color = Color(0xFF4C332D),
            radius = w * 0.19f,
            center = Offset(w * 0.44f, h * 0.40f),
        )
        drawOval(
            color = Color(0xFF4C332D),
            topLeft = Offset(w * 0.24f, h * 0.38f),
            size = Size(w * 0.40f, h * 0.36f),
        )

        // Face
        drawCircle(
            color = Color(0xFFFFDFC8),
            radius = w * 0.145f,
            center = Offset(w * 0.44f, h * 0.44f),
        )

        // Bangs
        val bangsPath = Path().apply {
            moveTo(w * 0.29f, h * 0.40f)
            quadraticTo(w * 0.38f, h * 0.27f, w * 0.49f, h * 0.31f)
            quadraticTo(w * 0.57f, h * 0.34f, w * 0.59f, h * 0.42f)
            quadraticTo(w * 0.50f, h * 0.37f, w * 0.44f, h * 0.39f)
            quadraticTo(w * 0.37f, h * 0.36f, w * 0.29f, h * 0.40f)
            close()
        }
        drawPath(bangsPath, color = Color(0xFF4C332D))

        // Happy closed eyes (smiling arcs)
        drawArc(
            color = Color(0xFF3E2723),
            startAngle = 195f,
            sweepAngle = 150f,
            useCenter = false,
            topLeft = Offset(w * 0.35f, h * 0.42f),
            size = Size(w * 0.055f, h * 0.035f),
            style = Stroke(width = w * 0.012f, cap = StrokeCap.Round),
        )
        drawArc(
            color = Color(0xFF3E2723),
            startAngle = 195f,
            sweepAngle = 150f,
            useCenter = false,
            topLeft = Offset(w * 0.47f, h * 0.42f),
            size = Size(w * 0.055f, h * 0.035f),
            style = Stroke(width = w * 0.012f, cap = StrokeCap.Round),
        )

        // Rosy cheeks
        drawCircle(
            color = Color(0xFFFCA5A5).copy(alpha = 0.65f),
            radius = w * 0.025f,
            center = Offset(w * 0.34f, h * 0.48f),
        )
        drawCircle(
            color = Color(0xFFFCA5A5).copy(alpha = 0.65f),
            radius = w * 0.025f,
            center = Offset(w * 0.54f, h * 0.48f),
        )

        // Smile
        drawArc(
            color = Color(0xFF3E2723),
            startAngle = 15f,
            sweepAngle = 150f,
            useCenter = false,
            topLeft = Offset(w * 0.415f, h * 0.475f),
            size = Size(w * 0.055f, h * 0.035f),
            style = Stroke(width = w * 0.011f, cap = StrokeCap.Round),
        )

        // Smartphone held on the right
        rotate(degrees = 14f, pivot = Offset(w * 0.71f, h * 0.66f)) {
            drawRoundRect(
                color = Color(0xFF2E2A4A),
                topLeft = Offset(w * 0.63f, h * 0.52f),
                size = Size(w * 0.16f, h * 0.27f),
                cornerRadius = CornerRadius(w * 0.03f, w * 0.03f),
            )
            drawRoundRect(
                color = Color(0xFFEDE7FF),
                topLeft = Offset(w * 0.648f, h * 0.545f),
                size = Size(w * 0.124f, h * 0.21f),
                cornerRadius = CornerRadius(w * 0.02f, w * 0.02f),
            )
            // Mini chart bars on phone screen
            drawRoundRect(
                color = Color(0xFF5B44D6),
                topLeft = Offset(w * 0.665f, h * 0.66f),
                size = Size(w * 0.022f, h * 0.07f),
                cornerRadius = CornerRadius(4f, 4f),
            )
            drawRoundRect(
                color = Color(0xFF22A06B),
                topLeft = Offset(w * 0.698f, h * 0.62f),
                size = Size(w * 0.022f, h * 0.11f),
                cornerRadius = CornerRadius(4f, 4f),
            )
            drawRoundRect(
                color = Color(0xFFF59E0B),
                topLeft = Offset(w * 0.731f, h * 0.64f),
                size = Size(w * 0.022f, h * 0.09f),
                cornerRadius = CornerRadius(4f, 4f),
            )
        }

        // Accent burst lines near phone
        drawLine(
            color = Color(0xFFEA580C),
            start = Offset(w * 0.80f, h * 0.39f),
            end = Offset(w * 0.84f, h * 0.35f),
            strokeWidth = w * 0.015f,
            cap = StrokeCap.Round,
        )
        drawLine(
            color = Color(0xFFEA580C),
            start = Offset(w * 0.83f, h * 0.45f),
            end = Offset(w * 0.88f, h * 0.44f),
            strokeWidth = w * 0.015f,
            cap = StrokeCap.Round,
        )
        drawSparkle(Offset(w * 0.22f, h * 0.56f), w * 0.032f, Color(0xFFFACC15))
    }
}

/**
 * Pastel envelope with green cash bills for Input Uang Bulanan screen.
 */
@Composable
fun EnvelopeMoneyIllustration(
    modifier: Modifier = Modifier,
    size: Dp = 128.dp,
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height

        drawSparkle(Offset(w * 0.14f, h * 0.55f), w * 0.055f, Color(0xFFFACC15))
        drawLine(
            color = Color(0xFF816CEB),
            start = Offset(w * 0.86f, h * 0.36f),
            end = Offset(w * 0.93f, h * 0.30f),
            strokeWidth = w * 0.025f,
            cap = StrokeCap.Round,
        )
        drawLine(
            color = Color(0xFF816CEB),
            start = Offset(w * 0.88f, h * 0.46f),
            end = Offset(w * 0.96f, h * 0.46f),
            strokeWidth = w * 0.025f,
            cap = StrokeCap.Round,
        )

        rotate(degrees = -7f, pivot = Offset(w * 0.5f, h * 0.55f)) {
            // Green money bills sticking out
            drawRoundRect(
                color = Color(0xFF6EE7B7),
                topLeft = Offset(w * 0.28f, h * 0.18f),
                size = Size(w * 0.44f, h * 0.40f),
                cornerRadius = CornerRadius(w * 0.04f, w * 0.04f),
            )
            drawRoundRect(
                color = Color(0xFF34D399),
                topLeft = Offset(w * 0.33f, h * 0.23f),
                size = Size(w * 0.34f, h * 0.28f),
                cornerRadius = CornerRadius(w * 0.03f, w * 0.03f),
                style = Stroke(width = w * 0.02f),
            )
            drawCircle(
                color = Color(0xFFA7F3D0),
                radius = w * 0.055f,
                center = Offset(w * 0.50f, h * 0.34f),
            )

            // Envelope back & body
            drawRoundRect(
                color = Color(0xFFC4B5FD),
                topLeft = Offset(w * 0.20f, h * 0.38f),
                size = Size(w * 0.60f, h * 0.42f),
                cornerRadius = CornerRadius(w * 0.06f, w * 0.06f),
            )
            drawRoundRect(
                color = Color(0xFF5B44D6),
                topLeft = Offset(w * 0.20f, h * 0.38f),
                size = Size(w * 0.60f, h * 0.42f),
                cornerRadius = CornerRadius(w * 0.06f, w * 0.06f),
                style = Stroke(width = w * 0.025f),
            )

            // Envelope V-flap
            val flapPath = Path().apply {
                moveTo(w * 0.21f, h * 0.40f)
                lineTo(w * 0.50f, h * 0.60f)
                lineTo(w * 0.79f, h * 0.40f)
            }
            drawPath(
                flapPath,
                color = Color(0xFF5B44D6),
                style = Stroke(width = w * 0.025f, cap = StrokeCap.Round, join = StrokeJoin.Round),
            )
        }
    }
}

/**
 * Pastel receipt note with gold coin for Input Pengeluaran Harian screen.
 */
@Composable
fun ReceiptCoinIllustration(
    modifier: Modifier = Modifier,
    size: Dp = 128.dp,
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height

        drawSparkle(Offset(w * 0.16f, h * 0.60f), w * 0.05f, Color(0xFF816CEB))
        drawLine(
            color = Color(0xFF816CEB),
            start = Offset(w * 0.84f, h * 0.34f),
            end = Offset(w * 0.91f, h * 0.28f),
            strokeWidth = w * 0.025f,
            cap = StrokeCap.Round,
        )
        drawLine(
            color = Color(0xFF816CEB),
            start = Offset(w * 0.86f, h * 0.44f),
            end = Offset(w * 0.94f, h * 0.44f),
            strokeWidth = w * 0.025f,
            cap = StrokeCap.Round,
        )

        rotate(degrees = -8f, pivot = Offset(w * 0.47f, h * 0.50f)) {
            drawRoundRect(
                color = Color(0xFFD8CCFF),
                topLeft = Offset(w * 0.24f, h * 0.18f),
                size = Size(w * 0.48f, h * 0.60f),
                cornerRadius = CornerRadius(w * 0.06f, w * 0.06f),
            )
            drawRoundRect(
                color = Color(0xFF5B44D6),
                topLeft = Offset(w * 0.24f, h * 0.18f),
                size = Size(w * 0.48f, h * 0.60f),
                cornerRadius = CornerRadius(w * 0.06f, w * 0.06f),
                style = Stroke(width = w * 0.025f),
            )
            // Receipt text lines
            drawLine(
                color = Color(0xFF5B44D6),
                start = Offset(w * 0.34f, h * 0.34f),
                end = Offset(w * 0.62f, h * 0.34f),
                strokeWidth = w * 0.03f,
                cap = StrokeCap.Round,
            )
            drawLine(
                color = Color(0xFF5B44D6),
                start = Offset(w * 0.34f, h * 0.46f),
                end = Offset(w * 0.58f, h * 0.46f),
                strokeWidth = w * 0.03f,
                cap = StrokeCap.Round,
            )
            drawLine(
                color = Color(0xFF5B44D6),
                start = Offset(w * 0.34f, h * 0.58f),
                end = Offset(w * 0.52f, h * 0.58f),
                strokeWidth = w * 0.03f,
                cap = StrokeCap.Round,
            )
        }

        // Gold coin badge on bottom-right
        drawCircle(
            color = Color(0xFFFBBF24),
            radius = w * 0.145f,
            center = Offset(w * 0.67f, h * 0.65f),
        )
        drawCircle(
            color = Color(0xFFD97706),
            radius = w * 0.145f,
            center = Offset(w * 0.67f, h * 0.65f),
            style = Stroke(width = w * 0.022f),
        )
        drawCircle(
            color = Color(0xFFFDE68A),
            radius = w * 0.095f,
            center = Offset(w * 0.67f, h * 0.65f),
            style = Stroke(width = w * 0.015f),
        )
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawSparkle(
    center: Offset,
    radius: Float,
    color: Color,
) {
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        quadraticTo(center.x, center.y, center.x + radius, center.y)
        quadraticTo(center.x, center.y, center.x, center.y + radius)
        quadraticTo(center.x, center.y, center.x - radius, center.y)
        quadraticTo(center.x, center.y, center.x, center.y - radius)
        close()
    }
    drawPath(path, color = color)
}
