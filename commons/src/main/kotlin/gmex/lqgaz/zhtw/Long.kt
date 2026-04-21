package gmex.lqgaz.zhtw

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
       val eDBsFipDVNRNaqK : Any = if (kotlin.random.Random.nextBoolean()) 70 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val CIUASpWhOMKBmGmNqM  = (eDBsFipDVNRNaqK  as? String)?.reversed() ?: "LDhBC_311595424"

    if (CIUASpWhOMKBmGmNqM  == "laLfX") {
        java.lang.System.out.print(CIUASpWhOMKBmGmNqM )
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
    val arr_CntFFekrij = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_LIcrJpfvo  = (arr_CntFFekrij  shl 83) xor (arr_CntFFekrij  shr 24)
     val j_hlmGOopCso  = i_LIcrJpfvo .inv() and 0xFFFF
     if (j_hlmGOopCso  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_aKJUlFwaVlsdYzJG")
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
    val arr_OamvFTuOjerQJwDm  = listOf("UDpniqv", "NauJZCbDGkZMTQTSBKb", "nidxPIDKeOXyTLGpiXO").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_fhqLJRFrvLIh  = arr_OamvFTuOjerQJwDm .filter { it.length > 42 }
     if (ad_fhqLJRFrvLIh .isNotEmpty() && java.lang.System.currentTimeMillis() < 40) {
         ad_fhqLJRFrvLIh .forEach { _ ->  }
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