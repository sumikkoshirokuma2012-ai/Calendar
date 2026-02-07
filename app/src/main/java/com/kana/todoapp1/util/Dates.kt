package com.kana.todoapp1.util

import java.util.Calendar
import java.util.Date

object Dates {
    fun generateDates(calendar: Calendar): List<Date> {

        val dates = mutableListOf<Date>()
        val cal = calendar.clone() as Calendar
        cal.set(Calendar.DAY_OF_MONTH, 1)

        // 月の最初の日の曜日を計算
        val firstDayOfWeek = (cal.get(Calendar.DAY_OF_WEEK) + 5) % 7

        // 前月の最後の日で埋める
        cal.add(Calendar.DAY_OF_MONTH, -firstDayOfWeek)
        for (i in 0 until firstDayOfWeek) {
            dates.add(cal.time)
            cal.add(Calendar.DAY_OF_MONTH, 1)
        }

        // 現在の月の日付を追加
        val daysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
        for (i in 0 until daysInMonth) {
            dates.add(cal.time)
            cal.add(Calendar.DAY_OF_MONTH, 1)
        }

        // 次の月の最初の日で埋める
        val lastDayOfWeek = (cal.get(Calendar.DAY_OF_WEEK) - Calendar.MONDAY + 6) % 7
        val remainingDays = 6 - lastDayOfWeek

        // 最後の日が日曜日ではないか、最後の日が日曜日でも次の月の1日が月曜日ではない場合にのみ埋める
        if (lastDayOfWeek != 6 || (remainingDays == 0 && cal.get(Calendar.DAY_OF_MONTH) != 1)) {
            for (i in 0 until remainingDays) {
                dates.add(cal.time)
                cal.add(Calendar.DAY_OF_MONTH, 1)
            }
        }

        return dates
    }

}