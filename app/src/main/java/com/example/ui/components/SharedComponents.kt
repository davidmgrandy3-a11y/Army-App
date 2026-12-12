package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.BeachAccess
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.DirectionsRun
import androidx.compose.material.icons.rounded.Flight
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LocalHospital
import androidx.compose.material.icons.rounded.MilitaryTech
import androidx.compose.material.icons.rounded.NightsStay
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.RealEstateAgent
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Savings
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.SportsBasketball
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.WorkOutline
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.GuideIconType
import com.example.ui.theme.BurnishedBrass
import com.example.ui.theme.GarrisonOlive
import com.example.ui.theme.HeritageSlate
import com.example.ui.theme.MetricBalance
import com.example.ui.theme.MetricFitness
import java.text.NumberFormat
import java.util.Locale

private val rotatedHeroDrawables: List<Int> by lazy {
    listOf(
        R.drawable.parachute,
        R.drawable.halo,
        R.drawable.wallclimb,
        R.drawable.boots
    ).shuffled()
}

@DrawableRes
private fun resolveHeroDrawable(@DrawableRes requestedRes: Int): Int {
    val slot = when (requestedRes) {
        R.drawable.img_hero_benefits -> 0
        R.drawable.img_day_simulator -> 1
        R.drawable.img_base_community -> 2
        R.drawable.img_after_service -> 3
        else -> return requestedRes
    }
    return rotatedHeroDrawables[slot]
}

fun formatUsd(amount: Int): String {
    return NumberFormat.getCurrencyInstance(Locale.US).apply {
        maximumFractionDigits = 0
    }.format(amount)
}

fun guideIconFor(type: GuideIconType): ImageVector = when (type) {
    GuideIconType.PAY -> Icons.Rounded.Payments
    GuideIconType.HOUSING -> Icons.Rounded.Home
    GuideIconType.FOOD -> Icons.Rounded.Restaurant
    GuideIconType.EDUCATION -> Icons.Rounded.School
    GuideIconType.CERTIFICATION -> Icons.Rounded.Badge
    GuideIconType.HEALTHCARE -> Icons.Rounded.LocalHospital
    GuideIconType.RETIREMENT -> Icons.Rounded.Savings
    GuideIconType.LEAVE -> Icons.Rounded.BeachAccess
    GuideIconType.SHIELD -> Icons.Rounded.Shield
    GuideIconType.TRAVEL -> Icons.Rounded.Flight
    GuideIconType.FORMATION -> Icons.Rounded.Groups
    GuideIconType.FITNESS -> Icons.Rounded.DirectionsRun
    GuideIconType.WRENCH -> Icons.Rounded.Build
    GuideIconType.LEADERSHIP -> Icons.Rounded.MilitaryTech
    GuideIconType.NIGHT_LIFE -> Icons.Rounded.NightsStay
    GuideIconType.STORE -> Icons.Rounded.Storefront
    GuideIconType.RECREATION -> Icons.Rounded.SportsBasketball
    GuideIconType.COMMUNITY -> Icons.Rounded.AccountBalance
    GuideIconType.CAREER -> Icons.Rounded.WorkOutline
    GuideIconType.HOME_LOAN -> Icons.Rounded.RealEstateAgent
}

@Composable
fun EditorialHeroBanner(
    @DrawableRes imageRes: Int,
    contentDescription: String,
    eyebrow: String,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    trailingBadge: String? = null
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(216.dp)
            .clip(MaterialTheme.shapes.large)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outlineVariant,
                shape = MaterialTheme.shapes.large
            )
    ) {
        Image(
            painter = painterResource(id = resolveHeroDrawable(imageRes)),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.22f),
                            Color.Black.copy(alpha = 0.45f),
                            Color(0xFF101811).copy(alpha = 0.88f)
                        )
                    )
                )
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = Color(0xFF1A261C).copy(alpha = 0.82f),
                    shape = RoundedCornerShape(50),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        Color(0xFFE7BC62).copy(alpha = 0.55f)
                    )
                ) {
                    Text(
                        text = eyebrow.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFF6DC9A),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
                if (trailingBadge != null) {
                    Surface(
                        color = Color(0xFFE7BC62),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = trailingBadge,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1C1606),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.displayMedium,
                    color = Color(0xFFFDFBF6)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFFE2E6DF)
                )
            }
        }
    }
}

@Composable
fun SectionHeader(
    eyebrow: String,
    title: String,
    modifier: Modifier = Modifier,
    trailingText: String? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = eyebrow.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        if (trailingText != null) {
            Text(
                text = trailingText,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }
    }
}

data class BarSegment(
    val label: String,
    val amount: Int,
    val color: Color
)

@Composable
fun CompensationStackedBar(
    segments: List<BarSegment>,
    modifier: Modifier = Modifier
) {
    val total = segments.sumOf { it.amount }.coerceAtLeast(1)
    Column(modifier = modifier.fillMaxWidth()) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(16.dp)
                .clip(RoundedCornerShape(8.dp))
        ) {
            val gapPx = 3.dp.toPx()
            val totalGaps = gapPx * (segments.size - 1).coerceAtLeast(0)
            val usableWidth = (size.width - totalGaps).coerceAtLeast(1f)
            var currentX = 0f
            segments.forEach { seg ->
                val segWidth = (seg.amount.toFloat() / total.toFloat()) * usableWidth
                if (segWidth > 0f) {
                    drawRoundRect(
                        color = seg.color,
                        topLeft = Offset(currentX, 0f),
                        size = Size(segWidth, size.height),
                        cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
                    )
                    currentX += segWidth + gapPx
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            segments.forEach { seg ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(seg.color)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = seg.label,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = "${formatUsd(seg.amount)}/mo",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
fun IndependentGuideNotice(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = MaterialTheme.shapes.small,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Rounded.Info,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = stringResource(R.string.disclaimer_short),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun AboutDisclaimerDialog(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                imageVector = Icons.Rounded.Info,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        },
        title = {
            Text(
                text = stringResource(R.string.disclaimer_title),
                style = MaterialTheme.typography.headlineSmall
            )
        },
        text = {
            Text(
                text = stringResource(R.string.disclaimer_body),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        },
        confirmButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.testTag("about_dialog_dismiss_button")
            ) {
                Text(stringResource(R.string.action_got_it))
            }
        }
    )
}

object CompensationSegmentColors {
    val basePay = GarrisonOlive
    val housing = BurnishedBrass
    val food = MetricFitness
    val healthcare = HeritageSlate
    val retirementEdu = MetricBalance
}package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.BeachAccess
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.DirectionsRun
import androidx.compose.material.icons.rounded.Flight
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LocalHospital
import androidx.compose.material.icons.rounded.MilitaryTech
import androidx.compose.material.icons.rounded.NightsStay
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.RealEstateAgent
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Savings
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.SportsBasketball
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.WorkOutline
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.GuideIconType
import com.example.ui.theme.BurnishedBrass
import com.example.ui.theme.GarrisonOlive
import com.example.ui.theme.HeritageSlate
import com.example.ui.theme.MetricBalance
import com.example.ui.theme.MetricFitness
import java.text.NumberFormat
import java.util.Locale

private val rotatedHeroDrawables: List<Int> by lazy {
    listOf(
        R.drawable.parachute,
        R.drawable.halo,
        R.drawable.wallclimb,
        R.drawable.boots
    ).shuffled()
}

@DrawableRes
private fun resolveHeroDrawable(@DrawableRes requestedRes: Int): Int {
    val slot = when (requestedRes) {
        R.drawable.img_hero_benefits -> 0
        R.drawable.img_day_simulator -> 1
        R.drawable.img_base_community -> 2
        R.drawable.img_after_service -> 3
        else -> return requestedRes
    }
    return rotatedHeroDrawables[slot]
}

fun formatUsd(amount: Int): String {
    return NumberFormat.getCurrencyInstance(Locale.US).apply {
        maximumFractionDigits = 0
    }.format(amount)
}

fun guideIconFor(type: GuideIconType): ImageVector = when (type) {
    GuideIconType.PAY -> Icons.Rounded.Payments
    GuideIconType.HOUSING -> Icons.Rounded.Home
    GuideIconType.FOOD -> Icons.Rounded.Restaurant
    GuideIconType.EDUCATION -> Icons.Rounded.School
    GuideIconType.CERTIFICATION -> Icons.Rounded.Badge
    GuideIconType.HEALTHCARE -> Icons.Rounded.LocalHospital
    GuideIconType.RETIREMENT -> Icons.Rounded.Savings
    GuideIconType.LEAVE -> Icons.Rounded.BeachAccess
    GuideIconType.SHIELD -> Icons.Rounded.Shield
    GuideIconType.TRAVEL -> Icons.Rounded.Flight
    GuideIconType.FORMATION -> Icons.Rounded.Groups
    GuideIconType.FITNESS -> Icons.Rounded.DirectionsRun
    GuideIconType.WRENCH -> Icons.Rounded.Build
    GuideIconType.LEADERSHIP -> Icons.Rounded.MilitaryTech
    GuideIconType.NIGHT_LIFE -> Icons.Rounded.NightsStay
    GuideIconType.STORE -> Icons.Rounded.Storefront
    GuideIconType.RECREATION -> Icons.Rounded.SportsBasketball
    GuideIconType.COMMUNITY -> Icons.Rounded.AccountBalance
    GuideIconType.CAREER -> Icons.Rounded.WorkOutline
    GuideIconType.HOME_LOAN -> Icons.Rounded.RealEstateAgent
}

@Composable
fun EditorialHeroBanner(
    @DrawableRes imageRes: Int,
    contentDescription: String,
    eyebrow: String,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    trailingBadge: String? = null
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(216.dp)
            .clip(MaterialTheme.shapes.large)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outlineVariant,
                shape = MaterialTheme.shapes.large
            )
    ) {
        Image(
            painter = painterResource(id = resolveHeroDrawable(imageRes)),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.22f),
                            Color.Black.copy(alpha = 0.45f),
                            Color(0xFF101811).copy(alpha = 0.88f)
                        )
                    )
                )
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = Color(0xFF1A261C).copy(alpha = 0.82f),
                    shape = RoundedCornerShape(50),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        Color(0xFFE7BC62).copy(alpha = 0.55f)
                    )
                ) {
                    Text(
                        text = eyebrow.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFF6DC9A),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
                if (trailingBadge != null) {
                    Surface(
                        color = Color(0xFFE7BC62),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = trailingBadge,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1C1606),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.displayMedium,
                    color = Color(0xFFFDFBF6)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFFE2E6DF)
                )
            }
        }
    }
}

@Composable
fun SectionHeader(
    eyebrow: String,
    title: String,
    modifier: Modifier = Modifier,
    trailingText: String? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = eyebrow.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        if (trailingText != null) {
            Text(
                text = trailingText,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }
    }
}

data class BarSegment(
    val label: String,
    val amount: Int,
    val color: Color
)

@Composable
fun CompensationStackedBar(
    segments: List<BarSegment>,
    modifier: Modifier = Modifier
) {
    val total = segments.sumOf { it.amount }.coerceAtLeast(1)
    Column(modifier = modifier.fillMaxWidth()) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(16.dp)
                .clip(RoundedCornerShape(8.dp))
        ) {
            val gapPx = 3.dp.toPx()
            val totalGaps = gapPx * (segments.size - 1).coerceAtLeast(0)
            val usableWidth = (size.width - totalGaps).coerceAtLeast(1f)
            var currentX = 0f
            segments.forEach { seg ->
                val segWidth = (seg.amount.toFloat() / total.toFloat()) * usableWidth
                if (segWidth > 0f) {
                    drawRoundRect(
                        color = seg.color,
                        topLeft = Offset(currentX, 0f),
                        size = Size(segWidth, size.height),
                        cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
                    )
                    currentX += segWidth + gapPx
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            segments.forEach { seg ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(seg.color)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = seg.label,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = "${formatUsd(seg.amount)}/mo",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
fun IndependentGuideNotice(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = MaterialTheme.shapes.small,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Rounded.Info,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = stringResource(R.string.disclaimer_short),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun AboutDisclaimerDialog(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                imageVector = Icons.Rounded.Info,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        },
        title = {
            Text(
                text = stringResource(R.string.disclaimer_title),
                style = MaterialTheme.typography.headlineSmall
            )
        },
        text = {
            Text(
                text = stringResource(R.string.disclaimer_body),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        },
        confirmButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.testTag("about_dialog_dismiss_button")
            ) {
                Text(stringResource(R.string.action_got_it))
            }
        }
    )
}

object CompensationSegmentColors {
    val basePay = GarrisonOlive
    val housing = BurnishedBrass
    val food = MetricFitness
    val healthcare = HeritageSlate
    val retirementEdu = MetricBalance
}
