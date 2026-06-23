package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "settings")

class SettingsManager(context: Context) {
    private val dataStore = context.dataStore

    companion object {
        val THEME_KEY = stringPreferencesKey("theme_mode")
        val PRECISION_KEY = intPreferencesKey("decimal_precision")
        val HISTORY_ENABLED_KEY = booleanPreferencesKey("history_enabled")
    }

    val themeFlow: Flow<String> = dataStore.data.map { it[THEME_KEY] ?: "System" }
    val precisionFlow: Flow<Int> = dataStore.data.map { it[PRECISION_KEY] ?: 4 }
    val historyEnabledFlow: Flow<Boolean> = dataStore.data.map { it[HISTORY_ENABLED_KEY] ?: true }

    suspend fun setTheme(theme: String) {
        dataStore.edit { it[THEME_KEY] = theme }
    }

    suspend fun setPrecision(precision: Int) {
        dataStore.edit { it[PRECISION_KEY] = precision }
    }

    suspend fun setHistoryEnabled(enabled: Boolean) {
        dataStore.edit { it[HISTORY_ENABLED_KEY] = enabled }
    }
}
