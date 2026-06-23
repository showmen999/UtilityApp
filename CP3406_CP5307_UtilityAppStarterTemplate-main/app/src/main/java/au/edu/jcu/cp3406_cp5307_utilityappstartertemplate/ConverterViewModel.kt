package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Locale

class ConverterViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = ConverterRepository(application)

    // UI State
    private val _inputValue = MutableStateFlow("")
    val inputValue = _inputValue.asStateFlow()

    private val _selectedCategory = MutableStateFlow(Category.LENGTH)
    val selectedCategory = _selectedCategory.asStateFlow()

    private val _fromUnit = MutableStateFlow("Meters")
    val fromUnit = _fromUnit.asStateFlow()

    private val _toUnit = MutableStateFlow("Kilometers")
    val toUnit = _toUnit.asStateFlow()

    // Currency Rates
    private val _currencyRates = MutableStateFlow<Map<String, Double>>(emptyMap())
    val currencyUnits = _currencyRates.map { it.keys.toList().sorted() }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

    val precision = repository.precision.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), 4)
    val theme = repository.theme.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), "System")
    val historyEnabled = repository.historyEnabled.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), true)

    val history = repository.history.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

    val result = combine(
        inputValue,
        fromUnit,
        toUnit,
        selectedCategory,
        precision,
        _currencyRates
    ) { args: Array<Any?> ->
        val valStr = args[0] as String
        val from = args[1] as String
        val to = args[2] as String
        val cat = args[3] as Category
        val prec = args[4] as Int
        val rates = args[5] as Map<String, Double>

        val value = valStr.toDoubleOrNull()
        if (value == null) ""
        else {
            val converted = ConverterLogic.convert(value, from, to, cat, rates)
            String.format(Locale.getDefault(), "%.${prec}f", converted)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), "")

    init {
        fetchCurrencyRates()
    }

    private fun fetchCurrencyRates() {
        viewModelScope.launch {
            val rates = repository.getCurrencyRates("USD")
            _currencyRates.value = rates
        }
    }

    fun onInputChange(newValue: String) {
        _inputValue.value = newValue
    }

    fun onCategoryChange(category: Category) {
        _selectedCategory.value = category
        val units = ConverterLogic.getUnits(category, currencyUnits.value)
        _fromUnit.value = units.getOrElse(0) { "" }
        _toUnit.value = units.getOrElse(1) { units.getOrElse(0) { "" } }
    }

    fun onFromUnitChange(unit: String) {
        _fromUnit.value = unit
    }

    fun onToUnitChange(unit: String) {
        _toUnit.value = unit
    }

    fun swapUnits() {
        val temp = _fromUnit.value
        _fromUnit.value = _toUnit.value
        _toUnit.value = temp
    }

    fun clear() {
        _inputValue.value = ""
    }

    fun saveToHistory() {
        val res = result.value
        if (res.isNotEmpty() && historyEnabled.value) {
            viewModelScope.launch {
                repository.saveHistory(
                    ConversionHistory(
                        inputValue = _inputValue.value,
                        fromUnit = _fromUnit.value,
                        toUnit = _toUnit.value,
                        result = res,
                        category = _selectedCategory.value.displayName
                    )
                )
            }
        }
    }

    fun clearHistory() {
        viewModelScope.launch {
            repository.clearHistory()
        }
    }

    fun setTheme(theme: String) {
        viewModelScope.launch { repository.setTheme(theme) }
    }

    fun setPrecision(precision: Int) {
        viewModelScope.launch { repository.setPrecision(precision) }
    }

    fun setHistoryEnabled(enabled: Boolean) {
        viewModelScope.launch { repository.setHistoryEnabled(enabled) }
    }
}
