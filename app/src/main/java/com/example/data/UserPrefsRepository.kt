package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.serviceGuideDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "service_guide_prefs"
)

data class PersistedUserPrefs(
    val savedBenefitIds: Set<String> = emptySet(),
    val selectedPayGradeCode: String = "E-4",
    val selectedMosCode: String = "11B",
    val hasCompletedDaySim: Boolean = false
)

class UserPrefsRepository(private val context: Context) {

    private object Keys {
        val SAVED_BENEFIT_IDS = stringSetPreferencesKey("saved_benefit_ids")
        val SELECTED_PAY_GRADE = stringPreferencesKey("selected_pay_grade")
        val SELECTED_MOS_CODE = stringPreferencesKey("selected_mos_code")
        val COMPLETED_DAY_SIM = booleanPreferencesKey("completed_day_sim")
    }

    val userPrefsFlow: Flow<PersistedUserPrefs> = context.serviceGuideDataStore.data.map { prefs ->
        PersistedUserPrefs(
            savedBenefitIds = prefs[Keys.SAVED_BENEFIT_IDS] ?: emptySet(),
            selectedPayGradeCode = prefs[Keys.SELECTED_PAY_GRADE] ?: "E-4",
            selectedMosCode = prefs[Keys.SELECTED_MOS_CODE] ?: "11B",
            hasCompletedDaySim = prefs[Keys.COMPLETED_DAY_SIM] ?: false
        )
    }

    suspend fun toggleSavedBenefit(benefitId: String) {
        context.serviceGuideDataStore.edit { prefs ->
            val current = prefs[Keys.SAVED_BENEFIT_IDS] ?: emptySet()
            prefs[Keys.SAVED_BENEFIT_IDS] = if (benefitId in current) {
                current - benefitId
            } else {
                current + benefitId
            }
        }
    }

    suspend fun setSelectedPayGrade(code: String) {
        context.serviceGuideDataStore.edit { prefs ->
            prefs[Keys.SELECTED_PAY_GRADE] = code
        }
    }

    suspend fun setSelectedMosCode(code: String) {
        context.serviceGuideDataStore.edit { prefs ->
            prefs[Keys.SELECTED_MOS_CODE] = code
        }
    }

    suspend fun markDaySimCompleted() {
        context.serviceGuideDataStore.edit { prefs ->
            prefs[Keys.COMPLETED_DAY_SIM] = true
        }
    }
}
