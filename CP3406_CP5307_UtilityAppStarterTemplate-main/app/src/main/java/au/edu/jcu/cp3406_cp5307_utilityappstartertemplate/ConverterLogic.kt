package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate

enum class Category(val displayName: String) {
    LENGTH("Length"),
    WEIGHT("Weight"),
    TEMPERATURE("Temperature"),
    AREA("Area"),
    VOLUME("Volume"),
    TIME("Time"),
    SPEED("Speed"),
    DATA_STORAGE("Data Storage"),
    CURRENCY("Currency")
}

object ConverterLogic {
    fun getUnits(category: Category, currencyList: List<String> = emptyList()): List<String> = when (category) {
        Category.LENGTH -> listOf("Meters", "Kilometers", "Centimeters", "Millimeters", "Miles", "Yards", "Feet", "Inches")
        Category.WEIGHT -> listOf("Kilograms", "Grams", "Milligrams", "Pounds", "Ounces")
        Category.TEMPERATURE -> listOf("Celsius", "Fahrenheit", "Kelvin")
        Category.AREA -> listOf("Square Meters", "Square Kilometers", "Square Feet", "Square Miles", "Acres", "Hectares")
        Category.VOLUME -> listOf("Liters", "Milliliters", "Cubic Meters", "Gallons", "Quarts", "Pints", "Cups")
        Category.TIME -> listOf("Seconds", "Minutes", "Hours", "Days", "Weeks")
        Category.SPEED -> listOf("Meters/Second", "Kilometers/Hour", "Miles/Hour", "Knots")
        Category.DATA_STORAGE -> listOf("Bytes", "Kilobytes", "Megabytes", "Gigabytes", "Terabytes")
        Category.CURRENCY -> currencyList.ifEmpty { listOf("USD", "EUR", "GBP", "JPY", "AUD", "CAD") }
    }

    fun convert(value: Double, from: String, to: String, category: Category, rates: Map<String, Double> = emptyMap()): Double {
        if (from == to) return value
        return when (category) {
            Category.LENGTH -> convertLength(value, from, to)
            Category.WEIGHT -> convertWeight(value, from, to)
            Category.TEMPERATURE -> convertTemperature(value, from, to)
            Category.AREA -> convertArea(value, from, to)
            Category.VOLUME -> convertVolume(value, from, to)
            Category.TIME -> convertTime(value, from, to)
            Category.SPEED -> convertSpeed(value, from, to)
            Category.DATA_STORAGE -> convertData(value, from, to)
            Category.CURRENCY -> convertCurrency(value, from, to, rates)
        }
    }

    private fun convertCurrency(v: Double, f: String, t: String, rates: Map<String, Double>): Double {
        if (rates.isEmpty()) return 0.0
        val fromRate = rates[f] ?: return 0.0
        val toRate = rates[t] ?: return 0.0
        return (v / fromRate) * toRate
    }

    private fun convertLength(v: Double, f: String, t: String): Double {
        val inMeters = when (f) {
            "Kilometers" -> v * 1000.0
            "Centimeters" -> v / 100.0
            "Millimeters" -> v / 1000.0
            "Miles" -> v * 1609.34
            "Yards" -> v * 0.9144
            "Feet" -> v * 0.3048
            "Inches" -> v * 0.0254
            else -> v
        }
        return when (t) {
            "Kilometers" -> inMeters / 1000.0
            "Centimeters" -> inMeters * 100.0
            "Millimeters" -> inMeters * 1000.0
            "Miles" -> inMeters / 1609.34
            "Yards" -> inMeters / 0.9144
            "Feet" -> inMeters / 0.3048
            "Inches" -> inMeters / 0.0254
            else -> inMeters
        }
    }

    private fun convertWeight(v: Double, f: String, t: String): Double {
        val inGrams = when (f) {
            "Kilograms" -> v * 1000.0
            "Milligrams" -> v / 1000.0
            "Pounds" -> v * 453.592
            "Ounces" -> v * 28.3495
            else -> v
        }
        return when (t) {
            "Kilograms" -> inGrams / 1000.0
            "Milligrams" -> inGrams * 1000.0
            "Pounds" -> inGrams / 453.592
            "Ounces" -> inGrams / 28.3495
            else -> inGrams
        }
    }

    private fun convertTemperature(v: Double, f: String, t: String): Double {
        val inCelsius = when (f) {
            "Fahrenheit" -> (v - 32) * 5 / 9
            "Kelvin" -> v - 273.15
            else -> v
        }
        return when (t) {
            "Fahrenheit" -> (inCelsius * 9 / 5) + 32
            "Kelvin" -> inCelsius + 273.15
            else -> inCelsius
        }
    }

    private fun convertArea(v: Double, f: String, t: String): Double {
        val inSqMeters = when (f) {
            "Square Kilometers" -> v * 1_000_000.0
            "Square Feet" -> v * 0.092903
            "Square Miles" -> v * 2_589_988.11
            "Acres" -> v * 4046.86
            "Hectares" -> v * 10000.0
            else -> v
        }
        return when (t) {
            "Square Kilometers" -> inSqMeters / 1_000_000.0
            "Square Feet" -> inSqMeters / 0.092903
            "Square Miles" -> inSqMeters / 2_589_988.11
            "Acres" -> inSqMeters / 4046.86
            "Hectares" -> inSqMeters / 10000.0
            else -> inSqMeters
        }
    }

    private fun convertVolume(v: Double, f: String, t: String): Double {
        val inLiters = when (f) {
            "Milliliters" -> v / 1000.0
            "Cubic Meters" -> v * 1000.0
            "Gallons" -> v * 3.78541
            "Quarts" -> v * 0.946353
            "Pints" -> v * 0.473176
            "Cups" -> v * 0.236588
            else -> v
        }
        return when (t) {
            "Milliliters" -> inLiters * 1000.0
            "Cubic Meters" -> inLiters / 1000.0
            "Gallons" -> inLiters / 3.78541
            "Quarts" -> inLiters / 0.946353
            "Pints" -> inLiters / 0.473176
            "Cups" -> inLiters / 0.236588
            else -> inLiters
        }
    }

    private fun convertTime(v: Double, f: String, t: String): Double {
        val inSeconds = when (f) {
            "Minutes" -> v * 60.0
            "Hours" -> v * 3600.0
            "Days" -> v * 86400.0
            "Weeks" -> v * 604800.0
            else -> v
        }
        return when (t) {
            "Minutes" -> inSeconds / 60.0
            "Hours" -> inSeconds / 3600.0
            "Days" -> inSeconds / 86400.0
            "Weeks" -> inSeconds / 604800.0
            else -> inSeconds
        }
    }

    private fun convertSpeed(v: Double, f: String, t: String): Double {
        val inMps = when (f) {
            "Kilometers/Hour" -> v / 3.6
            "Miles/Hour" -> v * 0.44704
            "Knots" -> v * 0.514444
            else -> v
        }
        return when (t) {
            "Kilometers/Hour" -> inMps * 3.6
            "Miles/Hour" -> inMps / 0.44704
            "Knots" -> inMps / 0.514444
            else -> inMps
        }
    }

    private fun convertData(v: Double, f: String, t: String): Double {
        val inBytes = when (f) {
            "Kilobytes" -> v * 1024.0
            "Megabytes" -> v * 1024.0 * 1024.0
            "Gigabytes" -> v * 1024.0.pow(3)
            "Terabytes" -> v * 1024.0.pow(4)
            else -> v
        }
        return when (t) {
            "Kilobytes" -> inBytes / 1024.0
            "Megabytes" -> inBytes / (1024.0 * 1024.0)
            "Gigabytes" -> inBytes / 1024.0.pow(3)
            "Terabytes" -> inBytes / 1024.0.pow(4)
            else -> inBytes
        }
    }

    private fun Double.pow(n: Int): Double = Math.pow(this, n.toDouble())
}
