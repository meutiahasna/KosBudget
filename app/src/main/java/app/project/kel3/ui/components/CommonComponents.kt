package app.project.kel3.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import app.project.kel3.ui.theme.PastelAmberBg
import app.project.kel3.ui.theme.PastelBlueBg
import app.project.kel3.ui.theme.PastelCyanBg
import app.project.kel3.ui.theme.PastelGreenBg
import app.project.kel3.ui.theme.PastelLavenderCard
import app.project.kel3.ui.theme.PastelPeachBg
import app.project.kel3.ui.theme.PrimaryPurple
import app.project.kel3.ui.theme.SkyBlue
import app.project.kel3.ui.theme.SuccessGreen
import app.project.kel3.ui.theme.TealCyan
import app.project.kel3.ui.theme.WarmAmber
import app.project.kel3.ui.theme.WarmOrange


@Composable
fun PrimaryPillButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    testTag: String = "primary_pill_button",
    trailingContent: (@Composable RowScope.() -> Unit)? = null,
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            disabledContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
            disabledContentColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f),
        ),
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp)
            .testTag(testTag),
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium,
        )
        if (trailingContent != null) {
            Spacer(modifier = Modifier.width(8.dp))
            trailingContent()
        }
    }
}

@Composable
fun KosTopBar(
    title: String,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    backTestTag: String = "back_button",
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 8.dp),
    ) {
        IconButton(
            onClick = onBackClick,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .minimumInteractiveComponentSize()
                .testTag(backTestTag),
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Kembali",
                tint = MaterialTheme.colorScheme.onBackground,
            )
        }
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.align(Alignment.Center),
        )
    }
}

data class CategoryVisual(
    val icon: ImageVector,
    val backgroundColor: Color,
    val iconTint: Color,
    val label: String,
)

fun categoryVisualFor(key: String): CategoryVisual {
    return when (key.lowercase()) {
        "kos" -> CategoryVisual(Icons.Filled.Home, PastelGreenBg, SuccessGreen, "Biaya Kos")
        "listrik" -> CategoryVisual(Icons.Filled.Bolt, PastelAmberBg, WarmAmber, "Listrik")
        "internet" -> CategoryVisual(Icons.Filled.Wifi, PastelBlueBg, SkyBlue, "Internet")
        "air" -> CategoryVisual(Icons.Filled.WaterDrop, PastelCyanBg, TealCyan, "Air")
        "makan" -> CategoryVisual(Icons.Filled.Restaurant, PastelLavenderCard, PrimaryPurple, "Makan")
        "transport" -> CategoryVisual(Icons.Filled.DirectionsBus, PastelBlueBg, SkyBlue, "Transport")
        "belanja" -> CategoryVisual(Icons.Filled.ShoppingBag, PastelPeachBg, WarmOrange, "Belanja")
        "hiburan" -> CategoryVisual(Icons.Filled.Movie, PastelAmberBg, WarmAmber, "Hiburan")
        else -> CategoryVisual(Icons.Filled.Category, PastelAmberBg, WarmAmber, "Lainnya")
    }
}

@Composable
fun CategoryIconBadge(
    categoryKey: String,
    modifier: Modifier = Modifier,
    size: Dp = 42.dp,
    iconSize: Dp = 22.dp,
) {
    val visual = categoryVisualFor(categoryKey)
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(visual.backgroundColor),
    ) {
        Icon(
            imageVector = visual.icon,
            contentDescription = visual.label,
            tint = visual.iconTint,
            modifier = Modifier.size(iconSize),
        )
    }
}

/**
 * Formats plain digits like "2000000" into "2.000.000" with Indonesian dot grouping
 * while preserving exact cursor mapping.
 */
class RupiahThousandVisualTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val original = text.text
        if (original.isEmpty()) {
            return TransformedText(AnnotatedString(""), OffsetMapping.Identity)
        }

        val sb = StringBuilder()
        val origToTrans = IntArray(original.length + 1)
        val transToOrig = mutableListOf<Int>()

        for (i in original.indices) {
            origToTrans[i] = sb.length
            sb.append(original[i])
            transToOrig.add(i)

            val remaining = original.length - 1 - i
            if (remaining > 0 && remaining % 3 == 0) {
                sb.append('.')
                transToOrig.add(i + 1)
            }
        }
        origToTrans[original.length] = sb.length
        transToOrig.add(original.length)

        val transformed = sb.toString()
        val offsetMapping = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int {
                return origToTrans[offset.coerceIn(0, original.length)]
            }

            override fun transformedToOriginal(offset: Int): Int {
                val safeOffset = offset.coerceIn(0, transformed.length)
                return transToOrig[safeOffset].coerceIn(0, original.length)
            }
        }

        return TransformedText(AnnotatedString(transformed), offsetMapping)
    }
}
