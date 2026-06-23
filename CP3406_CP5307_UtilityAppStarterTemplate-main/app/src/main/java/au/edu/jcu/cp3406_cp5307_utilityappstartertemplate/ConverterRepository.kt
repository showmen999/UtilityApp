package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate

import android.content.Context
import kotlinx.coroutines.flow.Flow
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ConverterRepository(context: Context) {
    private val db = AppDatabase.getDatabase(context)
    private val historyDao = db.historyDao()
    private val settingsManager = SettingsManager(context)

    private val api = Retrofit.Builder()
        .baseUrl("https://api.frankfurter.app/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(CurrencyApi::class.java)

    // History
    val history: Flow<List<ConversionHistory>> = historyDao.getAllHistory()
    suspend fun saveHistory(item: ConversionHistory) = historyDao.insert(item)
    suspend fun clearHistory() = historyDao.clearHistory()

    // Settings
    val theme: Flow<String> = settingsManager.themeFlow
    val precision: Flow<Int> = settingsManager.precisionFlow
    val historyEnabled: Flow<Boolean> = settingsManager.historyEnabledFlow

    suspend fun setTheme(theme: String) = settingsManager.setTheme(theme)
    suspend fun setPrecision(precision: Int) = settingsManager.setPrecision(precision)
    suspend fun setHistoryEnabled(enabled: Boolean) = settingsManager.setHistoryEnabled(enabled)

    // Networking
    suspend fun getCurrencyRates(base: String): Map<String, Double> {
        return try {
            val response = api.getLatestRates(base)
            response.rates + (base to 1.0)
        } catch (e: Exception) {
            emptyMap()
        }
    }
}
