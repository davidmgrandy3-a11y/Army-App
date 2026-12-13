package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.BenefitsAndLifeData
import com.example.model.ArmyBenefit
import com.example.model.BenefitCategory
import com.example.model.PayGradeOption
import com.example.ui.components.BarSegment
import com.example.ui.components.CompensationSegmentColors
import com.example.ui.components.CompensationStackedBar
import com.example.ui.components.EditorialHeroBanner
import com.example.ui.components.IndependentGuideNotice
import com.example.ui.components.SectionHeader
import com.example.ui.components.formatUsd
import com.example.ui.components.guideIconFor
import com.example.viewmodel.ServiceGuideUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BenefitsScreen(
    uiState: ServiceGuideUiState,
    onSelectCategory: (BenefitCategory) -> Unit,
    onSelectPayGrade: (PayGradeOption) -> Unit,
    onSetHasDependents: (Boolean) -> Unit,
    onSetLivesOnBase: (Boolean) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onOpenBenefitDetail: (ArmyBenefit) -> Unit,
    onCloseBenefitDetail: () -> Unit,
    onLaunchDaySimulator: () -> Unit,
    onOpenCivilianCompare: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "hero") {
                EditorialHeroBanner(
                    imageRes = R.drawable.img_hero_benefits,
                    contentDescription = stringResource(R.string.cd_hero_benefits),
                    eyebrow = "U.S. Army Guide",
                    trailingBadge = "10 BENEFITS",
                    title = "Pay & Benefits",
                    subtitle = "Base pay, housing allowances, TRICARE healthcare, GI Bill education, and retirement."
                )
            }

            item(key = "sim_quick_banner") {
                Surface(
                    onClick = onLaunchDaySimulator,
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("launch_day_sim_cta")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "DAILY SCHEDULE",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondaryContainer
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "Walk Through a Day on Post",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "See 06:00 PT, the DFAC, motor pool tasks, and off-duty life hour by hour.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.88f)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = CircleShape,
                            modifier = Modifier.size(44.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.PlayArrow,
                                    contentDescription = "Launch Day Simulator",
                                    tint = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                        }
                    }
                }
            }

            item(key = "estimator") {
                CompensationEstimatorCard(
                    uiState = uiState,
                    onSelectPayGrade = onSelectPayGrade,
                    onSetHasDependents = onSetHasDependents,
                    onSetLivesOnBase = onSetLivesOnBase,
                    onOpenCivilianCompare = onOpenCivilianCompare
                )
            }

            item(key = "benefits_header") {
                SectionHeader(
                    eyebrow = "Benefits Directory",
                    title = "All Benefits",
                    trailingText = "${uiState.filteredBenefits.size} items"
                )
            }

            item(key = "category_filters") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    BenefitCategory.entries.forEach { category ->
                        val isSelected = uiState.selectedCategory == category
                        val label = if (category == BenefitCategory.SAVED && uiState.savedBenefitIds.isNotEmpty()) {
                            "${category.label} (${uiState.savedBenefitIds.size})"
                        } else {
                            category.label
                        }
                        FilterChip(
                            selected = isSelected,
                            onClick = { onSelectCategory(category) },
                            label = {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelLarge
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            modifier = Modifier.testTag("benefit_filter_${category.name.lowercase()}")
                        )
                    }
                }
            }

            if (uiState.filteredBenefits.isEmpty()) {
                item(key = "empty_saved") {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                        ),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.BookmarkBorder,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(40.dp)
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "No Saved Benefits Yet",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Tap the bookmark icon on any benefit to save it to your list.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            Button(
                                onClick = { onSelectCategory(BenefitCategory.ALL) },
                                modifier = Modifier.testTag("show_all_benefits_button")
                            ) {
                                Text("Browse All Benefits")
                            }
                        }
                    }
                }
            } else {
                items(
                    items = uiState.filteredBenefits,
                    key = { it.id }
                ) { benefit ->
                    BenefitCard(
                        benefit = benefit,
                        isSaved = benefit.id in uiState.savedBenefitIds,
                        onToggleBookmark = { onToggleBookmark(benefit.id) },
                        onClick = { onOpenBenefitDetail(benefit) }
                    )
                }
            }

            item(key = "disclaimer") {
                IndependentGuideNotice()
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }

    val activeDetail = uiState.activeBenefitDetail
    if (activeDetail != null) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = onCloseBenefitDetail,
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            BenefitDetailSheetContent(
                benefit = activeDetail,
                isSaved = activeDetail.id in uiState.savedBenefitIds,
                onToggleBookmark = { onToggleBookmark(activeDetail.id) },
                onClose = onCloseBenefitDetail
            )
        }
    }
}

@Composable
private fun CompensationEstimatorCard(
    uiState: ServiceGuideUiState,
    onSelectPayGrade: (PayGradeOption) -> Unit,
    onSetHasDependents: (Boolean) -> Unit,
    onSetLivesOnBase: (Boolean) -> Unit,
    onOpenCivilianCompare: () -> Unit
) {
    val breakdown = uiState.compensationBreakdown
    val grade = uiState.selectedPayGrade
    val canChooseBarracks = !uiState.hasDependents && !grade.isOfficer &&
        grade.code in setOf("E-1", "E-2", "E-3", "E-4")

    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "PAY & ALLOWANCE ESTIMATOR",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "${grade.code} · ${grade.title}",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = "Typical experience: ${grade.typicalYears}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = MaterialTheme.shapes.small
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalAlignment = Alignment.End
                    ) {
                        Text(
                            text = "EST. CIVILIAN EQUIV.",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            text = "${formatUsd(breakdown.estimatedAnnualCivilianEquivalent)}/yr",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "Select Rank / Pay Grade",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                BenefitsAndLifeData.payGrades.forEach { option ->
                    FilterChip(
                        selected = option.code == grade.code,
                        onClick = { onSelectPayGrade(option) },
                        label = {
                            Text(
                                text = option.code,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        modifier = Modifier.testTag("paygrade_chip_${option.code.lowercase()}")
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Family / Dependents",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Text(
                        text = "Includes higher BAH & family TRICARE value",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Switch(
                    checked = uiState.hasDependents,
                    onCheckedChange = onSetHasDependents,
                    modifier = Modifier.testTag("dependents_switch")
                )
            }

            if (canChooseBarracks) {
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "On-Base Barracks ($0 Rent)",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = "Standard for single E-1 to E-4 Soldiers",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(
                        checked = uiState.livesOnBaseBarracks,
                        onCheckedChange = onSetLivesOnBase,
                        modifier = Modifier.testTag("barracks_switch")
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(14.dp))

            CompensationStackedBar(
                segments = listOf(
                    BarSegment(
                        label = "Taxable Base Pay",
                        amount = breakdown.monthlyBasePay,
                        color = CompensationSegmentColors.basePay
                    ),
                    BarSegment(
                        label = if (breakdown.isBarracksHousing) "On-Base Barracks Value ($0 Rent)" else "Tax-Free Housing (BAH Estimate)",
                        amount = breakdown.monthlyHousingValue,
                        color = CompensationSegmentColors.housing
                    ),
                    BarSegment(
                        label = if (breakdown.isBarracksHousing) "DFAC Meals / BAS Value" else "Tax-Free Food Allowance (BAS)",
                        amount = breakdown.monthlyFoodValue,
                        color = CompensationSegmentColors.food
                    ),
                    BarSegment(
                        label = "TRICARE Medical & Dental Value",
                        amount = breakdown.monthlyHealthcareValue,
                        color = CompensationSegmentColors.healthcare
                    ),
                    BarSegment(
                        label = "5% TSP Match + Tuition Assistance",
                        amount = breakdown.monthlyRetirementEducationValue,
                        color = CompensationSegmentColors.retirementEdu
                    )
                )
            )

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Rough estimate combining base pay, average U.S. BAH, and estimated medical/education value. Actual BAH varies by ZIP code.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))
            OutlinedButton(
                onClick = onOpenCivilianCompare,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("open_civilian_compare_button")
            ) {
                Text("Compare Side-by-Side (E-1 to E-8)")
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.Rounded.ChevronRight,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun BenefitCard(
    benefit: ArmyBenefit,
    isSaved: Boolean,
    onToggleBookmark: () -> Unit,
    onClick: () -> Unit
) {
    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick)
            .testTag("benefit_card_${benefit.id}")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = MaterialTheme.shapes.small,
                    modifier = Modifier.size(44.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = guideIconFor(benefit.iconType),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = benefit.shortBadge,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = benefit.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                IconButton(
                    onClick = onToggleBookmark,
                    modifier = Modifier.testTag("bookmark_benefit_${benefit.id}")
                ) {
                    Icon(
                        imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = stringResource(
                            if (isSaved) R.string.cd_bookmark_remove else R.string.cd_bookmark_add
                        ),
                        tint = if (isSaved) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = benefit.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = benefit.headlineMetric,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Details",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Icon(
                        imageVector = Icons.Rounded.ChevronRight,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun BenefitDetailSheetContent(
    benefit: ArmyBenefit,
    isSaved: Boolean,
    onToggleBookmark: () -> Unit,
    onClose: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
            .padding(bottom = 32.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = guideIconFor(benefit.iconType),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = benefit.shortBadge,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = benefit.title,
                    style = MaterialTheme.typography.headlineSmall
                )
            }
            IconButton(
                onClick = onToggleBookmark,
                modifier = Modifier.testTag("sheet_bookmark_button")
            ) {
                Icon(
                    imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                    contentDescription = stringResource(
                        if (isSaved) R.string.cd_bookmark_remove else R.string.cd_bookmark_add
                    ),
                    tint = if (isSaved) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Surface(
            color = MaterialTheme.colorScheme.secondaryContainer,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = "HOW THIS ADDS UP · ${benefit.headlineMetric.uppercase()}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = benefit.realWorldValue,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Who Qualifies",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = benefit.eligibility,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Key Details",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(8.dp))
        benefit.keyHighlights.forEach { item ->
            Row(
                modifier = Modifier.padding(bottom = 8.dp),
                verticalAlignment = Alignment.Top
            ) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .size(18.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = item,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))
        Surface(
            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f),
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.Top
            ) {
                Icon(
                    imageVector = Icons.Rounded.Lightbulb,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = "NOTE",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = benefit.proTip,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))
        Button(
            onClick = onClose,
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("benefit_sheet_close_button")
        ) {
            Text(stringResource(R.string.action_close))
        }
    }
}
