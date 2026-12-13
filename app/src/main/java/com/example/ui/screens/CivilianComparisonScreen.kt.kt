package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.BenefitsAndLifeData
import com.example.model.PayGradeOption
import com.example.ui.components.IndependentGuideNotice
import com.example.ui.components.formatUsd
import com.example.viewmodel.ServiceGuideUiState

private data class RankComparisonRow(
    val grade: PayGradeOption,
    val basePayYr: Int,
    val housingYr: Int,
    val foodYr: Int,
    val healthYr: Int,
    val retEduYr: Int,
    val taxGrossUpYr: Int,
    val isBarracks: Boolean
) {
    val armyPackageYr: Int get() = basePayYr + housingYr + foodYr + healthYr + retEduYr
    val civilianNeededYr: Int get() = armyPackageYr + taxGrossUpYr
    val savingsAndCoveredMo: Int get() = (housingYr + foodYr + healthYr + retEduYr + taxGrossUpYr) / 12
}

private fun buildComparisonRow(
    grade: PayGradeOption,
    hasDependents: Boolean,
    livesOnBaseBarracks: Boolean
): RankComparisonRow {
    val useBarracks = livesOnBaseBarracks && !hasDependents &&
        grade.code in setOf("E-1", "E-2", "E-3", "E-4")
    val housingMo = when {
        hasDependents -> grade.monthlyBahDependents
        useBarracks -> (grade.monthlyBahSingle * 0.85).toInt()
        else -> grade.monthlyBahSingle
    }
    val foodMo = grade.monthlyBas
    val healthMo = if (hasDependents) 1450 else 650
    val retEduMo = (grade.monthlyBasePay * 0.05).toInt() + 375
    val taxBoostMo = ((housingMo + foodMo) * 0.22).toInt()

    return RankComparisonRow(
        grade = grade,
        basePayYr = grade.monthlyBasePay * 12,
        housingYr = housingMo * 12,
        foodYr = foodMo * 12,
        healthYr = healthMo * 12,
        retEduYr = retEduMo * 12,
        taxGrossUpYr = taxBoostMo * 12,
        isBarracks = useBarracks
    )
}

@Composable
fun CivilianComparisonScreen(
    uiState: ServiceGuideUiState,
    onSelectPayGrade: (PayGradeOption) -> Unit,
    onSetHasDependents: (Boolean) -> Unit,
    onSetLivesOnBase: (Boolean) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val enlistedGrades = BenefitsAndLifeData.payGrades.filter { !it.isOfficer }
    val selectedEnlisted = enlistedGrades.find { it.code == uiState.selectedPayGrade.code }
        ?: enlistedGrades.firstOrNull { it.code == "E-4" }
        ?: enlistedGrades.first()

    val rows = enlistedGrades.map { grade ->
        buildComparisonRow(
            grade = grade,
            hasDependents = uiState.hasDependents,
            livesOnBaseBarracks = uiState.livesOnBaseBarracks
        )
    }
    val activeRow = rows.find { it.grade.code == selectedEnlisted.code } ?: rows.first()
    val canChooseBarracks = !uiState.hasDependents &&
        selectedEnlisted.code in setOf("E-1", "E-2", "E-3", "E-4")

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Back"
                )
            }
            Text(
                text = "Enlisted vs. Civilian Pay (E-1–E-8)",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "intro_and_toggles") {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    ),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "See what a civilian job has to pay before taxes to match an enlisted Soldier's housing, meals, medical care, and retirement.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Family / Dependents", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    "Applies dependent BAH & family TRICARE",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Switch(
                                checked = uiState.hasDependents,
                                onCheckedChange = onSetHasDependents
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
                                    Text("On-Base Barracks ($0 Rent)", style = MaterialTheme.typography.titleSmall)
                                    Text(
                                        "Applies to single E-1 through E-4",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Switch(
                                    checked = uiState.livesOnBaseBarracks,
                                    onCheckedChange = onSetLivesOnBase
                                )
                            }
                        }
                    }
                }
            }

            item(key = "rank_chips") {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "SELECT RANK TO COMPARE",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        enlistedGrades.forEach { option ->
                            FilterChip(
                                selected = option.code == activeRow.grade.code,
                                onClick = { onSelectPayGrade(option) },
                                label = {
                                    Text(
                                        text = option.code,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            )
                        }
                    }
                }
            }

            item(key = "side_by_side_detail") {
                SideBySideDetailCard(row = activeRow)
            }

            item(key = "all_ranks_header") {
                Text(
                    text = "ALL RANKS SIDE-BY-SIDE (E-1 TO E-8)",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            items(rows, key = { it.grade.code }) { row ->
                val isSelected = row.grade.code == activeRow.grade.code
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) {
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                        } else {
                            MaterialTheme.colorScheme.surfaceContainerLow
                        }
                    ),
                    border = BorderStroke(
                        width = if (isSelected) 1.5.dp else 1.dp,
                        color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(MaterialTheme.shapes.medium)
                        .clickable { onSelectPayGrade(row.grade) }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1.1f)) {
                            Text(
                                text = "${row.grade.code} · ${row.grade.title}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Base: ${formatUsd(row.grade.monthlyBasePay)}/mo",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Column(
                            modifier = Modifier.weight(0.95f),
                            horizontalAlignment = Alignment.End
                        ) {
                            Text(
                                text = "Army Value",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "${formatUsd(row.armyPackageYr)}/yr",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(
                            modifier = Modifier.weight(1f),
                            horizontalAlignment = Alignment.End
                        ) {
                            Text(
                                text = "Civilian Needed",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "${formatUsd(row.civilianNeededYr)}/yr",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            item(key = "footer_notice") {
                IndependentGuideNotice()
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun SideBySideDetailCard(row: RankComparisonRow) {
    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "${row.grade.code} · ${row.grade.title}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Typical time in service: ${row.grade.typicalYears}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Side-by-side column headers
            Row(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "CATEGORY",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "ARMY (${row.grade.code})",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.End,
                    modifier = Modifier.weight(0.9f)
                )
                Text(
                    text = "CIVILIAN JOB",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary,
                    textAlign = TextAlign.End,
                    modifier = Modifier.weight(0.9f)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            CompareLineItem(
                label = "Base Pay / Salary",
                armyText = "${formatUsd(row.basePayYr)}/yr",
                civilianText = "Must cover all bills below"
            )
            CompareLineItem(
                label = if (row.isBarracks) "Housing (Barracks)" else "Housing (Tax-Free BAH)",
                armyText = "+${formatUsd(row.housingYr)} covered",
                civilianText = "Paid post-tax"
            )
            CompareLineItem(
                label = if (row.isBarracks) "Meals (DFAC / BAS)" else "Food (Tax-Free BAS)",
                armyText = "+${formatUsd(row.foodYr)} covered",
                civilianText = "Paid post-tax"
            )
            CompareLineItem(
                label = "Medical & Dental",
                armyText = "+${formatUsd(row.healthYr)} ($0 cost)",
                civilianText = "Premiums + copays"
            )
            CompareLineItem(
                label = "5% TSP + Tuition Asst.",
                armyText = "+${formatUsd(row.retEduYr)}",
                civilianText = "Out-of-pocket / 401k"
            )
            CompareLineItem(
                label = "Tax Savings on Allowances",
                armyText = "$0 extra tax",
                civilianText = "+${formatUsd(row.taxGrossUpYr)} extra tax"
            )

            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "TOTAL ARMY PACKAGE",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "${formatUsd(row.armyPackageYr)}/yr",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "CIVILIAN SALARY NEEDED",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "${formatUsd(row.civilianNeededYr)}/yr",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Covered housing, food, medical, and tax-free allowances save roughly ${formatUsd(row.savingsAndCoveredMo)}/mo (${formatUsd(row.savingsAndCoveredMo * 12)}/yr) compared to paying those bills on a civilian paycheck.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun CompareLineItem(
    label: String,
    armyText: String,
    civilianText: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = armyText,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(0.9f)
        )
        Text(
            text = civilianText,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(0.9f)
        )
    }
    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
}
