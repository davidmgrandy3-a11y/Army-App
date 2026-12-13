package com.example.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Apartment
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.rounded.Apartment
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.R
import com.example.ui.components.AboutDisclaimerDialog
import com.example.ui.screens.AfterServiceScreen
import com.example.ui.screens.BaseLifeScreen
import com.example.ui.screens.BenefitsScreen
import com.example.ui.screens.CivilianComparisonScreen
import com.example.ui.screens.CreditsScreen
import com.example.ui.screens.DaySimulatorScreen
import com.example.viewmodel.ServiceGuideViewModel

const val ROUTE_BENEFITS = "benefits"
const val ROUTE_DAY_SIM = "day_sim"
const val ROUTE_BASE_LIFE = "base_life"
const val ROUTE_AFTER_SERVICE = "after_service"
const val ROUTE_CREDITS = "credits"
const val ROUTE_CIVILIAN_COMPARE = "civilian_compare"

private data class GuideDestination(
    val route: String,
    @StringRes val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val guideDestinations = listOf(
    GuideDestination(
        route = ROUTE_BENEFITS,
        labelRes = R.string.nav_benefits,
        selectedIcon = Icons.Rounded.Shield,
        unselectedIcon = Icons.Outlined.Shield,
        testTag = "nav_tab_benefits"
    ),
    GuideDestination(
        route = ROUTE_DAY_SIM,
        labelRes = R.string.nav_day_sim,
        selectedIcon = Icons.Rounded.Explore,
        unselectedIcon = Icons.Outlined.Explore,
        testTag = "nav_tab_day_sim"
    ),
    GuideDestination(
        route = ROUTE_BASE_LIFE,
        labelRes = R.string.nav_base_life,
        selectedIcon = Icons.Rounded.Apartment,
        unselectedIcon = Icons.Outlined.Apartment,
        testTag = "nav_tab_base_life"
    ),
    GuideDestination(
        route = ROUTE_AFTER_SERVICE,
        labelRes = R.string.nav_after_service,
        selectedIcon = Icons.Rounded.School,
        unselectedIcon = Icons.Outlined.School,
        testTag = "nav_tab_after_service"
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ServiceGuideApp(
    viewModel: ServiceGuideViewModel
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: ROUTE_BENEFITS

    val navigateToTab: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            topBar = {
                TopAppBar(
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = stringResource(R.string.app_name).uppercase(),
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer,
                                shape = MaterialTheme.shapes.extraSmall
                            ) {
                                Text(
                                    text = "ARMY EDITION",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                )
                            }
                        }
                    },
                    actions = {
                        TextButton(
                            onClick = {
                                navController.navigate(ROUTE_CREDITS) {
                                    launchSingleTop = true
                                }
                            },
                            contentPadding = PaddingValues(horizontal = 8.dp),
                            modifier = Modifier.testTag("top_bar_credits_button")
                        ) {
                            Text(
                                text = "Credits",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                        IconButton(
                            onClick = { viewModel.setAboutDialogVisible(true) },
                            modifier = Modifier.testTag("top_bar_about_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Info,
                                contentDescription = stringResource(R.string.cd_info_button),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        scrolledContainerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    )
                )
            },
            bottomBar = {
                if (!useNavigationRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        tonalElevation = 2.dp
                    ) {
                        guideDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
                            val label = stringResource(dest.labelRes)
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1
                                    )
                                },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavigationRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    ) {
                        guideDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
                            val label = stringResource(dest.labelRes)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1
                                    )
                                },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = ROUTE_BENEFITS,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(ROUTE_BENEFITS) {
                        BenefitsScreen(
                            uiState = uiState,
                            onSelectCategory = viewModel::selectBenefitCategory,
                            onSelectPayGrade = viewModel::selectPayGrade,
                            onSetHasDependents = viewModel::setHasDependents,
                            onSetLivesOnBase = viewModel::setLivesOnBaseBarracks,
                            onToggleBookmark = viewModel::toggleBookmark,
                            onOpenBenefitDetail = viewModel::openBenefitDetail,
                            onCloseBenefitDetail = viewModel::closeBenefitDetail,
                            onLaunchDaySimulator = { navigateToTab(ROUTE_DAY_SIM) },
                            onOpenCivilianCompare = {
                                navController.navigate(ROUTE_CIVILIAN_COMPARE) {
                                    launchSingleTop = true
                                }
                            }
                        )
                    }
                    composable(ROUTE_DAY_SIM) {
                        DaySimulatorScreen(
                            simState = uiState.daySim,
                            onSelectMosTrack = viewModel::selectMosTrack,
                            onJumpToChapter = viewModel::jumpToChapter,
                            onOpenInfoPopup = viewModel::openInfoPopup,
                            onDismissInfoPopup = viewModel::dismissInfoPopup,
                            onSelectChoice = viewModel::selectDayChoice,
                            onAdvanceNext = viewModel::advanceToNextChapter,
                            onRestart = viewModel::restartDaySimulator
                        )
                    }
                    composable(ROUTE_BASE_LIFE) {
                        BaseLifeScreen(
                            selectedHousingIndex = uiState.selectedHousingIndex,
                            activeFacilityDetail = uiState.activeFacilityDetail,
                            onSelectHousingOption = viewModel::selectHousingOption,
                            onOpenFacilityDetail = viewModel::openFacilityDetail,
                            onCloseFacilityDetail = viewModel::closeFacilityDetail
                        )
                    }
                    composable(ROUTE_AFTER_SERVICE) {
                        AfterServiceScreen(
                            expandedMilestoneId = uiState.expandedMilestoneId,
                            selectedCareerMosCode = uiState.selectedCareerMosCode,
                            activeVeteranBenefit = uiState.activeVeteranBenefit,
                            onToggleMilestone = viewModel::toggleMilestone,
                            onSelectCareerMos = viewModel::selectCareerMos,
                            onOpenVeteranBenefit = viewModel::openVeteranBenefit,
                            onCloseVeteranBenefit = viewModel::closeVeteranBenefit
                        )
                    }
                    composable(ROUTE_CREDITS) {
                        CreditsScreen(
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable(ROUTE_CIVILIAN_COMPARE) {
                        CivilianComparisonScreen(
                            uiState = uiState,
                            onSelectPayGrade = viewModel::selectPayGrade,
                            onSetHasDependents = viewModel::setHasDependents,
                            onSetLivesOnBase = viewModel::setLivesOnBaseBarracks,
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }

    if (uiState.showAboutDialog) {
        AboutDisclaimerDialog(
            onDismiss = { viewModel.setAboutDialogVisible(false) }
        )
    }
}
