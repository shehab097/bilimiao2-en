package com.a10miaomiao.bilimiao.comm.utils

import java.text.SimpleDateFormat
import java.util.*

object NumberUtil {
    fun converString(num: Long): String {
        if (num < 1_000) {
            return num.toString()
        }
        val (newNum, unit) = when {
            num >= 1_000_000_000 -> num / 1_000_000_000.0 to "B"
            num >= 1_000_000 -> num / 1_000_000.0 to "M"
            else -> num / 1_000.0 to "K"
        }
        val numStr = String.format("%." + 1 + "f", newNum)
        return numStr + unit
    }

    fun converString(num: Int): String = converString(num.toLong())

    fun converString(num: String): String {
        try {
            return converString(Integer.valueOf(num))
        } catch (e: NumberFormatException) {
            return num
        }
    }

    fun converStringOrNull(num: Long?): String? {
        if (num == null) return null
        return converString(num)
    }

    fun converStringOrNull(num: Int?): String? {
        if (num == null) return null
        return converString(num)
    }

    fun converStringOrNull(num: String?): String? {
        if (num == null) return null
        return converString(num)
    }


    fun converDuration(duration: Long): String {
        var s = (duration % 60).toString()
        var min = (duration / 60).toString()
        if (s.length == 1)
            s = "0$s"
        if (min.length == 1)
            min = "0$min"
        return "$min:$s"
    }

    fun converDuration(duration: String): String {
        return try {
            converDuration(Integer.valueOf(duration))
        } catch (e: NumberFormatException) {
            duration
        }
    }

    fun converDuration(duration: Int): String {
        var s = (duration % 60).toString()
        var min = (duration / 60).toString()
        if (s.length == 1)
            s = "0$s"
        if (min.length == 1)
            min = "0$min"
        return "$min:$s"
    }

    fun converCTime(ctime: Long?): String {
        if (ctime == null) {
            return ""
        }
        val date = Date(ctime * 1000)
        val now = Calendar.getInstance().timeInMillis
        val deltime = (now - date.time) / 1000
        return when {
            deltime > 30 * 24 * 60 * 60 -> {
                val sf = SimpleDateFormat("yyyy-MM-dd HH:mm")
                sf.format(date)
            }
            deltime > 24 * 60 * 60 -> {
                val days = (deltime / (24 * 60 * 60)).toInt()
                if (days == 1) "1 day ago" else "$days days ago"
            }
            deltime > 60 * 60 -> {
                val hours = (deltime / (60 * 60)).toInt()
                if (hours == 1) "1 hour ago" else "$hours hours ago"
            }
            deltime > 60 -> {
                val minutes = (deltime / 60).toInt()
                if (minutes == 1) "1 min ago" else "$minutes mins ago"
            }
            else -> {
                if (deltime == 1L) "1 sec ago" else "$deltime secs ago"
            }
        }
    }

    fun isNumber(text: String): Boolean {
        return text.matches(Regex("^[0-9]+$"))
    }
}