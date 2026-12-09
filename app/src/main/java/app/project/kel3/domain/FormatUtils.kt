package app.project.kel3.domain

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

object CurrencyFormatter {
    private val indonesianSymbols = DecimalFormatSymbols(Locale.forLanguageTag("id-ID")).apply {
        groupingSeparator = '.'
        decimalSeparator = ','
    }
    private val numberFormat = DecimalFormat("#,###", indonesianSymbols)

    fun formatRupiah(amount: Long): String {
        val absValue = kotlin.math.abs(amount)
        val formatted = numberFormat.format(absValue)
        return if (amount < 0) "-Rp$formatted" else "Rp$formatted"
    }

    fun formatPlainNumber(amount: Long): String {
        return if (amount <= 0L) "" else numberFormat.format(amount)
    }

    fun parseDigitsToLong(input: String): Long {
        val digits = input.filter { it.isDigit() }
        return digits.toLongOrNull() ?: 0L
    }
}

object DateUtils {
    private val fullMonths = arrayOf(
        "Januari", "Februari", "Maret", "April", "Mei", "Juni",
        "Juli", "Agustus", "September", "Oktober", "November", "Desember"
    )
    private val shortMonths = arrayOf(
        "Jan", "Feb", "Mar", "Apr", "Mei", "Jun",
        "Jul", "Agu", "Sep", "Okt", "Nov", "Des"
    )

    fun todayUtcMidnightMillis(): Long {
        val local = Calendar.getInstance()
        return utcMidnightMillis(
            year = local.get(Calendar.YEAR),
            monthZeroBased = local.get(Calendar.MONTH),
            dayOfMonth = local.get(Calendar.DAY_OF_MONTH),
        )
    }

    fun endOfCurrentMonthUtcMillis(): Long {
        val local = Calendar.getInstance()
        val lastDay = local.getActualMaximum(Calendar.DAY_OF_MONTH)
        return utcMidnightMillis(
            year = local.get(Calendar.YEAR),
            monthZeroBased = local.get(Calendar.MONTH),
            dayOfMonth = lastDay,
        )
    }

    fun utcMidnightMillis(year: Int, monthZeroBased: Int, dayOfMonth: Int): Long {
        val utc = Calendar.getInstance(TimeZone.getTimeZone("UTC"))
        utc.clear()
        utc.set(year, monthZeroBased, dayOfMonth, 0, 0, 0)
        utc.set(Calendar.MILLISECOND, 0)
        return utc.timeInMillis
    }

    fun normalizeUtcMidnight(millis: Long): Long {
        val utc = Calendar.getInstance(TimeZone.getTimeZone("UTC"))
        utc.timeInMillis = millis
        utc.set(Calendar.HOUR_OF_DAY, 0)
        utc.set(Calendar.MINUTE, 0)
        utc.set(Calendar.SECOND, 0)
        utc.set(Calendar.MILLISECOND, 0)
        return utc.timeInMillis
    }

    fun formatFullIndonesianDate(utcMillis: Long): String {
        val utc = Calendar.getInstance(TimeZone.getTimeZone("UTC"))
        utc.timeInMillis = utcMillis
        val day = String.format(Locale.US, "%02d", utc.get(Calendar.DAY_OF_MONTH))
        val month = fullMonths[utc.get(Calendar.MONTH).coerceIn(0, 11)]
        val year = utc.get(Calendar.YEAR)
        return "$day $month $year"
    }

    fun formatShortIndonesianDate(utcMillis: Long): String {
        val utc = Calendar.getInstance(TimeZone.getTimeZone("UTC"))
        utc.timeInMillis = utcMillis
        val day = String.format(Locale.US, "%02d", utc.get(Calendar.DAY_OF_MONTH))
        val month = shortMonths[utc.get(Calendar.MONTH).coerceIn(0, 11)]
        val year = utc.get(Calendar.YEAR)
        return "$day $month $year"
    }
}
