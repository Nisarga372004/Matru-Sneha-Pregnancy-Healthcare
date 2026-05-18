package com.example.matrusneh.util

import java.util.Calendar
import java.util.concurrent.TimeUnit
import kotlin.math.max
import kotlin.math.min

object PregnancyCalculator {
    /**
     * 1-based pregnancy week from LMP (week 1 starts at LMP; capped at 42).
     */
    fun currentPregnancyWeek(lmpMillis: Long, nowMillis: Long = System.currentTimeMillis()): Int? {
        if (lmpMillis <= 0L || nowMillis < lmpMillis) return null
        val diffDays = TimeUnit.MILLISECONDS.toDays(nowMillis - lmpMillis).toInt()
        val weekNumber = (diffDays / 7) + 1
        return min(42, max(1, weekNumber))
    }

    fun daysUntil(dateMillis: Long, fromMillis: Long = System.currentTimeMillis()): Long {
        val start = startOfDay(fromMillis)
        val target = startOfDay(dateMillis)
        val diff = target - start
        return TimeUnit.MILLISECONDS.toDays(diff)
    }

    private fun startOfDay(millis: Long): Long {
        val c = Calendar.getInstance().apply {
            timeInMillis = millis
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return c.timeInMillis
    }
}
