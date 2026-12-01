package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = GarrisonOlive,
    onPrimary = OnGarrisonOlive,
    primaryContainer = GarrisonOliveContainer,
    onPrimaryContainer = OnGarrisonOliveContainer,
    secondary = BurnishedBrass,
    onSecondary = OnBurnishedBrass,
    secondaryContainer = BurnishedBrassContainer,
    onSecondaryContainer = OnBurnishedBrassContainer,
    tertiary = HeritageSlate,
    onTertiary = OnHeritageSlate,
    tertiaryContainer = HeritageSlateContainer,
    onTertiaryContainer = OnHeritageSlateContainer,
    background = WarmParchment,
    onBackground = DeepCharcoalInk,
    surface = WarmParchment,
    onSurface = DeepCharcoalInk,
    surfaceVariant = ParchmentContainer,
    onSurfaceVariant = MutedOliveInk,
    surfaceContainerLowest = WarmParchment,
    surfaceContainerLow = ParchmentContainerLow,
    surfaceContainer = ParchmentContainer,
    surfaceContainerHigh = ParchmentContainerHigh,
    outline = TacticalOutline,
    outlineVariant = TacticalOutlineVariant,
    error = AlertCrimson,
    onError = OnAlertCrimson
)

private val DarkColorScheme = darkColorScheme(
    primary = SageLuminous,
    onPrimary = OnSageLuminous,
    primaryContainer = SageContainerDark,
    onPrimaryContainer = OnSageContainerDark,
    secondary = GoldWarm,
    onSecondary = OnGoldWarm,
    secondaryContainer = GoldContainerDark,
    onSecondaryContainer = OnGoldContainerDark,
    tertiary = SteelBlueLight,
    onTertiary = OnSteelBlueLight,
    tertiaryContainer = SteelContainerDark,
    onTertiaryContainer = OnSteelContainerDark,
    background = NightOpsSurface,
    onBackground = NightOpsInk,
    surface = NightOpsSurface,
    onSurface = NightOpsInk,
    surfaceVariant = NightOpsContainer,
    onSurfaceVariant = NightOpsMutedInk,
    surfaceContainerLowest = NightOpsSurface,
    surfaceContainerLow = NightOpsContainerLow,
    surfaceContainer = NightOpsContainer,
    surfaceContainerHigh = NightOpsContainerHigh,
    outline = NightOpsOutline,
    outlineVariant = NightOpsOutlineVariant,
    error = AlertCrimson,
    onError = OnAlertCrimson
)

val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun ServiceGuideTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
