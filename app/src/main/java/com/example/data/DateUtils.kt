package com.example.data

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

object DateUtils {
    fun formatTodayDdMmmYyyy(): String {
        val sdf = SimpleDateFormat("dd MMM yyyy", Locale.US)
        return sdf.format(Calendar.getInstance().time)
    }

    fun formatCurrentTimeHhMmA(): String {
        val sdf = SimpleDateFormat("hh:mm a", Locale.US)
        return sdf.format(Calendar.getInstance().time)
    }

    fun formatIsoDate(year: Int, month1Based: Int, dayOfMonth: Int): String {
        return String.format(Locale.US, "%04d-%02d-%02d", year, month1Based, dayOfMonth)
    }

    fun dayOfWeekSundayZero(year: Int, month1Based: Int, dayOfMonth: Int): Int {
        val cal = Calendar.getInstance().apply {
            clear()
            set(year, month1Based - 1, dayOfMonth)
        }
        return cal.get(Calendar.DAY_OF_WEEK) - 1 // Calendar.SUNDAY == 1 -> 0, SATURDAY == 7 -> 6
    }

    fun daysInMonth(year: Int, month1Based: Int): Int {
        val cal = Calendar.getInstance().apply {
            clear()
            set(year, month1Based - 1, 1)
        }
        return cal.getActualMaximum(Calendar.DAY_OF_MONTH)
    }

    fun isoDateRangeExcludingSundays(
        endYear: Int,
        endMonth1Based: Int,
        endDay: Int,
        daysBack: Int
    ): List<String> {
        val result = mutableListOf<String>()
        val cal = Calendar.getInstance().apply {
            clear()
            set(endYear, endMonth1Based - 1, endDay)
            add(Calendar.DAY_OF_YEAR, -daysBack)
        }
        val endCal = Calendar.getInstance().apply {
            clear()
            set(endYear, endMonth1Based - 1, endDay)
        }
        while (!cal.after(endCal)) {
            if (cal.get(Calendar.DAY_OF_WEEK) != Calendar.SUNDAY) {
                result.add(
                    formatIsoDate(
                        cal.get(Calendar.YEAR),
                        cal.get(Calendar.MONTH) + 1,
                        cal.get(Calendar.DAY_OF_MONTH)
                    )
                )
            }
            cal.add(Calendar.DAY_OF_YEAR, 1)
        }
        return result
    }
}
