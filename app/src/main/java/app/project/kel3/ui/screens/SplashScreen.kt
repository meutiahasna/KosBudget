package app.project.kel3.ui.screens

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.project.kel3.ui.components.KosBudgetLogoMark
import app.project.kel3.ui.components.PrimaryPillButton
import app.project.kel3.ui.components.SplashStudentIllustration
import app.project.kel3.ui.theme.PastelLavenderWave
import app.project.kel3.ui.theme.PastelPurpleBg

@Composable
fun SplashScreen(
    onStartClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    val scale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.92f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "splash_scale",
    )
    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "splash_alpha",
    )

    val waveColor = PastelLavenderWave
    val bgColor = PastelPurpleBg

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxSize()
            .drawBehind {
                drawRect(color = bgColor)

                // Top-left decorative pastel wave
                val topLeftWave = Path().apply {
                    moveTo(0f, 0f)
                    lineTo(size.width * 0.58f, 0f)
                    cubicTo(
                        size.width * 0.42f, size.height * 0.14f,
                        size.width * 0.16f, size.height * 0.12f,
                        0f, size.height * 0.28f,
                    )
                    close()
                }
                drawPath(topLeftWave, color = waveColor.copy(alpha = 0.75f))

                // Top-right soft wave
                val topRightWave = Path().apply {
                    moveTo(size.width, 0f)
                    lineTo(size.width, size.height * 0.24f)
                    cubicTo(
                        size.width * 0.80f, size.height * 0.18f,
                        size.width * 0.72f, size.height * 0.06f,
                        size.width * 0.82f, 0f,
                    )
                    close()
                }
                drawPath(topRightWave, color = waveColor.copy(alpha = 0.6f))

                // Bottom soft wave behind illustration
                val bottomWave = Path().apply {
                    moveTo(0f, size.height * 0.68f)
                    cubicTo(
                        size.width * 0.28f, size.height * 0.60f,
                        size.width * 0.70f, size.height * 0.78f,
                        size.width, size.height * 0.66f,
                    )
                    lineTo(size.width, size.height)
                    lineTo(0f, size.height)
                    close()
                }
                drawPath(bottomWave, color = waveColor.copy(alpha = 0.85f))
            },
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 520.dp)
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 28.dp)
                .alpha(alpha)
                .scale(scale),
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                KosBudgetLogoMark(size = 118.dp)
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "KosBudget",
                    style = MaterialTheme.typography.displayLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Atur uang kos,\nlebih tenang setiap hari!",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            }

            Box(
                contentAlignment = Alignment.BottomCenter,
                modifier = Modifier.fillMaxWidth(),
            ) {
                SplashStudentIllustration(
                    modifier = Modifier
                        .padding(bottom = 30.dp)
                        .size(width = 240.dp, height = 220.dp),
                )

                PrimaryPillButton(
                    text = "Mulai Sekarang",
                    onClick = onStartClick,
                    testTag = "splash_start_button",
                    modifier = Modifier.fillMaxWidth(),
                    trailingContent = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                        )
                    },
                )
            }
        }
    }
}
