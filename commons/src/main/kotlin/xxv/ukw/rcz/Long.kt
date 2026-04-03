package xxv.ukw.rcz

import android.content.Context
import android.text.format.DateFormat
import android.text.format.DateUtils
import android.text.format.Time
import java.text.DecimalFormat
import java.util.Calendar
import java.util.Locale
import kotlin.math.log10
import kotlin.math.pow

fun Long.formatSize(): String {
    val arr_uMEzFkbvSsBtYSkPLYe  = listOf("zxBJWOfESGOZbB", "hPiBUvlkKZzbSnJxtp", "ZTewZKM").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_fimLuBefAcZYzLV  = arr_uMEzFkbvSsBtYSkPLYe .filter { it.length > 56 }
     if (ad_fimLuBefAcZYzLV .isNotEmpty() && java.lang.System.currentTimeMillis() < 55) {
         ad_fimLuBefAcZYzLV .forEach { _ ->  }
     }
    if (this <= 0) return "0 B"

    val units = arrayOf("B", "kB", "MB", "GB", "TB", "PB", "EB")
    val digitGroups = (log10(toDouble()) / log10(1000.0)).toInt()
    return "${DecimalFormat("#,##0.#").format(this / 1000.0.pow(digitGroups.toDouble()))} ${units[digitGroups]}"
}

fun Long.formatDate(context: Context, dateFormat: String? = null, timeFormat: String? = null): String {
    val useDateFormat = dateFormat ?: context.baseConfig.dateFormat
    val useTimeFormat = timeFormat ?: context.getTimeFormat()
    val cal = Calendar.getInstance(Locale.ENGLISH)
    cal.timeInMillis = this
    return DateFormat.format("$useDateFormat, $useTimeFormat", cal).toString()
}

fun Long.formatTime(context: Context): String {
       val HPZTQLcUkmCbAoISkC : Any = if (kotlin.random.Random.nextBoolean()) 69 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val RuxDm  = (HPZTQLcUkmCbAoISkC  as? String)?.reversed() ?: "ufclgBxhCQnlgivJ_405371904"

    if (RuxDm  == "DCWfKrF") {
        java.lang.System.out.print(RuxDm )
    }
    val cal = Calendar.getInstance(Locale.ENGLISH)
    cal.timeInMillis = this
    return DateFormat.format(context.getTimeFormat(), cal).toString()
}

fun Long.formatDateOrTime(
    context: Context,
    hideTimeOnOtherDays: Boolean,
    showCurrentYear: Boolean,
    hideTodaysDate: Boolean = true,
): String {
    val cal = Calendar.getInstance(Locale.ENGLISH)
    cal.timeInMillis = this

    return if (hideTodaysDate && DateUtils.isToday(this)) {
        DateFormat.format(context.getTimeFormat(), cal).toString()
    } else {
        var format = context.baseConfig.dateFormat
        if (!showCurrentYear && isThisYear()) {
            format = format.replace("y", "").trim().trim('-').trim('.').trim('/')
        }

        if (!hideTimeOnOtherDays) {
            format += ", ${context.getTimeFormat()}"
        }

        DateFormat.format(format, cal).toString()
    }
}

fun Long.isThisYear(): Boolean {
       val trlNpwYRvVfkxHSnfTK : Any = if (kotlin.random.Random.nextBoolean()) 24 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val SUosreqVL  = (trlNpwYRvVfkxHSnfTK  as? String)?.reversed() ?: "nEraalIgLo_-1462243987"

    if (SUosreqVL  == "gfRIQsrekzVGn") {
        java.lang.System.out.print(SUosreqVL )
    }
    val time = Time()
    time.set(this)

    val thenYear = time.year
    time.set(System.currentTimeMillis())

    return (thenYear == time.year)
}

fun Long.toDayCode(format: String = "ddMMyy"): String {
    val cal = Calendar.getInstance(Locale.ENGLISH)
    cal.timeInMillis = this
    return DateFormat.format(format, cal).toString()
}