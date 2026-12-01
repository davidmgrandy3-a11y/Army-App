package com.example.model

enum class BenefitCategory(val label: String) {
    ALL("All"),
    PAY("Pay & Allowances"),
    EDUCATION("Education"),
    HEALTHCARE("Healthcare"),
    FAMILY("Housing & Family"),
    RETIREMENT("Retirement"),
    SAVED("Saved")
}

enum class GuideIconType {
    PAY,
    HOUSING,
    FOOD,
    EDUCATION,
    CERTIFICATION,
    HEALTHCARE,
    RETIREMENT,
    LEAVE,
    SHIELD,
    TRAVEL,
    FORMATION,
    FITNESS,
    WRENCH,
    LEADERSHIP,
    NIGHT_LIFE,
    STORE,
    RECREATION,
    COMMUNITY,
    CAREER,
    HOME_LOAN
}

data class ArmyBenefit(
    val id: String,
    val title: String,
    val shortBadge: String,
    val category: BenefitCategory,
    val headlineMetric: String,
    val summary: String,
    val eligibility: String,
    val realWorldValue: String,
    val keyHighlights: List<String>,
    val proTip: String,
    val iconType: GuideIconType
)

data class PayGradeOption(
    val code: String,
    val title: String,
    val typicalYears: String,
    val monthlyBasePay: Int,
    val monthlyBas: Int,
    val monthlyBahSingle: Int,
    val monthlyBahDependents: Int,
    val isOfficer: Boolean = false
)

enum class MosTrack(
    val code: String,
    val title: String,
    val shortLabel: String,
    val summary: String
) {
    INFANTRY(
        code = "11B",
        title = "Infantryman",
        shortLabel = "11B Infantry",
        summary = "Tactical readiness, field leadership, squad maneuvers, and weapons mastery."
    ),
    MEDIC(
        code = "68W",
        title = "Combat Medic Specialist",
        shortLabel = "68W Medic",
        summary = "Emergency trauma care, troop medical clinic rotations, and EMT certification."
    ),
    CYBER(
        code = "17C",
        title = "Cyber Operations Specialist",
        shortLabel = "17C Cyber",
        summary = "Network defense, mission cyber analysis, and high-clearance tech operations."
    )
}

data class ActivityInfoPopup(
    val id: String,
    val triggerLabel: String,
    val title: String,
    val categoryTag: String,
    val keyStat: String,
    val militaryPurpose: String,
    val personalBenefit: String,
    val insiderTip: String
)

data class DayChoice(
    val id: String,
    val title: String,
    val subtitle: String,
    val outcomeNarrative: String,
    val fitnessDelta: Int,
    val camaraderieDelta: Int,
    val careerDelta: Int,
    val balanceDelta: Int
)

data class DayChapter(
    val id: String,
    val stepNumber: Int,
    val militaryTime: String,
    val timeRangeLabel: String,
    val title: String,
    val location: String,
    val sceneNarrative: String,
    val mosFlavorByTrack: Map<MosTrack, String>,
    val iconType: GuideIconType,
    val infoPopups: List<ActivityInfoPopup>,
    val choices: List<DayChoice>
)

data class BaseFacility(
    val id: String,
    val title: String,
    val tag: String,
    val costSummary: String,
    val shortSummary: String,
    val detailedOverview: String,
    val whatToExpect: List<String>,
    val insiderTip: String,
    val iconType: GuideIconType
)

data class HousingOption(
    val id: String,
    val title: String,
    val whoLivesHere: String,
    val outOfPocketCost: String,
    val livingSpace: String,
    val highlights: List<String>,
    val tradeoffs: List<String>
)

data class TransitionMilestone(
    val id: String,
    val timelineLabel: String,
    val title: String,
    val summary: String,
    val whyItMatters: String,
    val actionItems: List<String>
)

data class VeteranBenefit(
    val id: String,
    val title: String,
    val headlineValue: String,
    val shortSummary: String,
    val eligibility: String,
    val details: List<String>,
    val proTip: String,
    val iconType: GuideIconType
)

data class CareerTranslation(
    val mosCode: String,
    val armyTitle: String,
    val civilianRoles: List<String>,
    val credentialsEarned: List<String>,
    val salaryContext: String,
    val translationTip: String
)
