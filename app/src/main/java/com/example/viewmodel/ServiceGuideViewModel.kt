package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.BenefitsAndLifeData
import com.example.data.DaySimulatorData
import com.example.data.UserPrefsRepository
import com.example.model.ActivityInfoPopup
import com.example.model.ArmyBenefit
import com.example.model.BaseFacility
import com.example.model.BenefitCategory
import com.example.model.DayChapter
import com.example.model.DayChoice
import com.example.model.MosTrack
import com.example.model.PayGradeOption
import com.example.model.VeteranBenefit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CompensationBreakdown(
    val monthlyBasePay: Int,
    val monthlyHousingValue: Int,
    val monthlyFoodValue: Int,
    val monthlyHealthcareValue: Int,
    val monthlyRetirementEducationValue: Int,
    val isBarracksHousing: Boolean
) {
    val totalMonthlyPackage: Int
        get() = monthlyBasePay + monthlyHousingValue + monthlyFoodValue +
            monthlyHealthcareValue + monthlyRetirementEducationValue

    val estimatedAnnualCivilianEquivalent: Int
        get() {
            // Tax-free allowances (housing + food) are worth roughly 1.22x in pre-tax civilian income
            val preTaxAllowanceBoost = ((monthlyHousingValue + monthlyFoodValue) * 0.22).toInt()
            return (totalMonthlyPackage + preTaxAllowanceBoost) * 12
        }
}

data class DaySimState(
    val selectedTrack: MosTrack = MosTrack.INFANTRY,
    val currentChapterIndex: Int = 0,
    val selectedChoicesByChapter: Map<String, DayChoice> = emptyMap(),
    val inspectedPopupIds: Set<String> = emptySet(),
    val activeInfoPopup: ActivityInfoPopup? = null,
    val fitnessScore: Int = 50,
    val camaraderieScore: Int = 50,
    val careerScore: Int = 50,
    val balanceScore: Int = 50,
    val isDebriefVisible: Boolean = false,
    val hasCompletedPreviously: Boolean = false
) {
    val chapters: List<DayChapter> get() = DaySimulatorData.chapters
    val currentChapter: DayChapter get() = chapters[currentChapterIndex.coerceIn(0, chapters.lastIndex)]
    val currentSelection: DayChoice? get() = selectedChoicesByChapter[currentChapter.id]
    val completedCount: Int get() = selectedChoicesByChapter.size
    val totalPopupCount: Int get() = chapters.sumOf { it.infoPopups.size }
}

data class ServiceGuideUiState(
    // Benefits Tab
    val selectedCategory: BenefitCategory = BenefitCategory.ALL,
    val savedBenefitIds: Set<String> = emptySet(),
    val selectedPayGrade: PayGradeOption = BenefitsAndLifeData.payGrades[2], // E-4 default
    val hasDependents: Boolean = false,
    val livesOnBaseBarracks: Boolean = true,
    val activeBenefitDetail: ArmyBenefit? = null,

    // Day Simulator Tab
    val daySim: DaySimState = DaySimState(),

    // Base Life Tab
    val selectedHousingIndex: Int = 0,
    val activeFacilityDetail: BaseFacility? = null,

    // After Service Tab
    val expandedMilestoneId: String? = "m_18",
    val selectedCareerMosCode: String = "11B",
    val activeVeteranBenefit: VeteranBenefit? = null,

    // Global Disclaimer Dialog
    val showAboutDialog: Boolean = false
) {
    val filteredBenefits: List<ArmyBenefit>
        get() = when (selectedCategory) {
            BenefitCategory.ALL -> BenefitsAndLifeData.benefits
            BenefitCategory.SAVED -> BenefitsAndLifeData.benefits.filter { it.id in savedBenefitIds }
            else -> BenefitsAndLifeData.benefits.filter { it.category == selectedCategory }
        }

    val compensationBreakdown: CompensationBreakdown
        get() {
            val grade = selectedPayGrade
            val useBarracks = livesOnBaseBarracks && !hasDependents && !grade.isOfficer && grade.code in setOf("E-1", "E-2", "E-3", "E-4")
            val housingVal = when {
                hasDependents -> grade.monthlyBahDependents
                useBarracks -> (grade.monthlyBahSingle * 0.85).toInt() // Imputed zero-rent/utilities value
                else -> grade.monthlyBahSingle
            }
            val healthcareVal = if (hasDependents) 1450 else 650
            val tspAndEduVal = (grade.monthlyBasePay * 0.05).toInt() + 375 // 5% BRS match + $4,500/yr TA prorated
            return CompensationBreakdown(
                monthlyBasePay = grade.monthlyBasePay,
                monthlyHousingValue = housingVal,
                monthlyFoodValue = grade.monthlyBas,
                monthlyHealthcareValue = healthcareVal,
                monthlyRetirementEducationValue = tspAndEduVal,
                isBarracksHousing = useBarracks
            )
        }
}

class ServiceGuideViewModel(
    private val prefsRepository: UserPrefsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ServiceGuideUiState())
    val uiState: StateFlow<ServiceGuideUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            prefsRepository.userPrefsFlow.collect { prefs ->
                val matchedGrade = BenefitsAndLifeData.payGrades.find { it.code == prefs.selectedPayGradeCode }
                    ?: BenefitsAndLifeData.payGrades[2]
                val matchedTrack = MosTrack.entries.find { it.code == prefs.selectedMosCode }
                    ?: MosTrack.INFANTRY
                _uiState.update { state ->
                    state.copy(
                        savedBenefitIds = prefs.savedBenefitIds,
                        selectedPayGrade = matchedGrade,
                        daySim = state.daySim.copy(
                            selectedTrack = matchedTrack,
                            hasCompletedPreviously = prefs.hasCompletedDaySim
                        )
                    )
                }
            }
        }
    }

    // --- Benefits Actions ---
    fun selectBenefitCategory(category: BenefitCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun selectPayGrade(grade: PayGradeOption) {
        _uiState.update { state ->
            val canLiveInBarracks = !grade.isOfficer && grade.code in setOf("E-1", "E-2", "E-3", "E-4")
            state.copy(
                selectedPayGrade = grade,
                livesOnBaseBarracks = if (canLiveInBarracks && !state.hasDependents) state.livesOnBaseBarracks else false
            )
        }
        viewModelScope.launch { prefsRepository.setSelectedPayGrade(grade.code) }
    }

    fun setHasDependents(hasDependents: Boolean) {
        _uiState.update { state ->
            state.copy(
                hasDependents = hasDependents,
                livesOnBaseBarracks = if (hasDependents) false else state.livesOnBaseBarracks
            )
        }
    }

    fun setLivesOnBaseBarracks(onBase: Boolean) {
        _uiState.update { it.copy(livesOnBaseBarracks = onBase) }
    }

    fun toggleBookmark(benefitId: String) {
        viewModelScope.launch { prefsRepository.toggleSavedBenefit(benefitId) }
    }

    fun openBenefitDetail(benefit: ArmyBenefit) {
        _uiState.update { it.copy(activeBenefitDetail = benefit) }
    }

    fun closeBenefitDetail() {
        _uiState.update { it.copy(activeBenefitDetail = null) }
    }

    // --- Interactive Day Simulator Actions ---
    fun selectMosTrack(track: MosTrack) {
        _uiState.update { state ->
            state.copy(daySim = state.daySim.copy(selectedTrack = track))
        }
        viewModelScope.launch { prefsRepository.setSelectedMosCode(track.code) }
    }

    fun jumpToChapter(index: Int) {
        val safeIndex = index.coerceIn(0, DaySimulatorData.chapters.lastIndex)
        _uiState.update { state ->
            state.copy(
                daySim = state.daySim.copy(
                    currentChapterIndex = safeIndex,
                    isDebriefVisible = false
                )
            )
        }
    }

    fun openInfoPopup(popup: ActivityInfoPopup) {
        _uiState.update { state ->
            state.copy(
                daySim = state.daySim.copy(
                    activeInfoPopup = popup,
                    inspectedPopupIds = state.daySim.inspectedPopupIds + popup.id
                )
            )
        }
    }

    fun dismissInfoPopup() {
        _uiState.update { state ->
            state.copy(daySim = state.daySim.copy(activeInfoPopup = null))
        }
    }

    fun selectDayChoice(chapterId: String, choice: DayChoice) {
        _uiState.update { state ->
            val updatedChoices = state.daySim.selectedChoicesByChapter + (chapterId to choice)
            val scores = recalculateScores(updatedChoices.values)
            state.copy(
                daySim = state.daySim.copy(
                    selectedChoicesByChapter = updatedChoices,
                    fitnessScore = scores.first,
                    camaraderieScore = scores.second,
                    careerScore = scores.third,
                    balanceScore = scores.fourth
                )
            )
        }
    }

    fun advanceToNextChapter() {
        val sim = _uiState.value.daySim
        if (sim.currentChapterIndex < sim.chapters.lastIndex) {
            _uiState.update { state ->
                state.copy(
                    daySim = state.daySim.copy(
                        currentChapterIndex = sim.currentChapterIndex + 1
                    )
                )
            }
        } else {
            _uiState.update { state ->
                state.copy(
                    daySim = state.daySim.copy(
                        isDebriefVisible = true,
                        hasCompletedPreviously = true
                    )
                )
            }
            viewModelScope.launch { prefsRepository.markDaySimCompleted() }
        }
    }

    fun restartDaySimulator() {
        _uiState.update { state ->
            state.copy(
                daySim = DaySimState(
                    selectedTrack = state.daySim.selectedTrack,
                    hasCompletedPreviously = state.daySim.hasCompletedPreviously
                )
            )
        }
    }

    private data class Quad(val first: Int, val second: Int, val third: Int, val fourth: Int)

    private fun recalculateScores(choices: Collection<DayChoice>): Quad {
        var fitness = 42
        var camaraderie = 42
        var career = 42
        var balance = 42
        for (c in choices) {
            fitness += c.fitnessDelta
            camaraderie += c.camaraderieDelta
            career += c.careerDelta
            balance += c.balanceDelta
        }
        return Quad(
            fitness.coerceIn(0, 100),
            camaraderie.coerceIn(0, 100),
            career.coerceIn(0, 100),
            balance.coerceIn(0, 100)
        )
    }

    // --- Base Life Actions ---
    fun selectHousingOption(index: Int) {
        _uiState.update { it.copy(selectedHousingIndex = index) }
    }

    fun openFacilityDetail(facility: BaseFacility) {
        _uiState.update { it.copy(activeFacilityDetail = facility) }
    }

    fun closeFacilityDetail() {
        _uiState.update { it.copy(activeFacilityDetail = null) }
    }

    // --- After Service Actions ---
    fun toggleMilestone(milestoneId: String) {
        _uiState.update { state ->
            state.copy(
                expandedMilestoneId = if (state.expandedMilestoneId == milestoneId) null else milestoneId
            )
        }
    }

    fun selectCareerMos(mosCode: String) {
        _uiState.update { it.copy(selectedCareerMosCode = mosCode) }
    }

    fun openVeteranBenefit(benefit: VeteranBenefit) {
        _uiState.update { it.copy(activeVeteranBenefit = benefit) }
    }

    fun closeVeteranBenefit() {
        _uiState.update { it.copy(activeVeteranBenefit = null) }
    }

    // --- Global About / Disclaimer ---
    fun setAboutDialogVisible(visible: Boolean) {
        _uiState.update { it.copy(showAboutDialog = visible) }
    }

    class Factory(private val prefsRepository: UserPrefsRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return ServiceGuideViewModel(prefsRepository) as T
        }
    }
}
