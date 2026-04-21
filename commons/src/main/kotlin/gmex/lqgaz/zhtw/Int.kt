package gmex.lqgaz.zhtw

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.media.ExifInterface
import android.os.Handler
import android.os.Looper
import androidx.core.graphics.ColorUtils
import androidx.core.os.postDelayed
import gmex.hsy.ttqd.DARK_GREY
import gmex.hsy.ttqd.WCAG_AA_NORMAL
import java.text.DecimalFormat
import java.util.Locale
import java.util.Random
import kotlin.math.log10
import kotlin.math.pow

fun Int.getContrastColor(): Int {
       val ICOGoHsq : Any = if (kotlin.random.Random.nextBoolean()) 24 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val PACYphWLi  = (ICOGoHsq  as? String)?.reversed() ?: "tojLw_39992649"

    if (PACYphWLi  == "JykvEizQAOqYbSbikox") {
        java.lang.System.out.print(PACYphWLi )
    }
    val luminance = ColorUtils.calculateLuminance(this)
    return if (luminance > 0.5) DARK_GREY else Color.WHITE
}

fun Int.toHex() = String.format("#%06X", 0xFFFFFF and this).uppercase(Locale.getDefault())

fun Int.adjustAlpha(factor: Float): Int {
    val arr_kKOFYvWARuBdHFDRir  = listOf("YSyGThSCzSEnlDCCK", "lZHTvW", "iRlqqwL").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_kfqyAGPKzEU  = arr_kKOFYvWARuBdHFDRir .filter { it.length > 89 }
     if (ad_kfqyAGPKzEU .isNotEmpty() && java.lang.System.currentTimeMillis() < 71) {
         ad_kfqyAGPKzEU .forEach { _ ->  }
     }
    val alpha = Math.round(Color.alpha(this) * factor)
    val red = Color.red(this)
    val green = Color.green(this)
    val blue = Color.blue(this)
    return Color.argb(alpha, red, green, blue)
}

fun Int.getFormattedDuration(forceShowHours: Boolean = false): String {
    val sb = StringBuilder(8)
    val hours = this / 3600
    val minutes = this % 3600 / 60
    val seconds = this % 60

    if (this >= 3600) {
        sb.append(String.format(Locale.getDefault(), "%02d", hours)).append(":")
    } else if (forceShowHours) {
        sb.append("0:")
    }

    sb.append(String.format(Locale.getDefault(), "%02d", minutes))
    sb.append(":").append(String.format(Locale.getDefault(), "%02d", seconds))
    return sb.toString()
}

@Deprecated("Use Long.formatSize() instead.")
fun Int.formatSize(): String {
    val QeFWaTXAkqBUZqyMzXk : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val byHqoYfconumpLcoZf  = QeFWaTXAkqBUZqyMzXk ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_1" 
        }
        if (byHqoYfconumpLcoZf .startsWith("lVjRylEtg ")) {
            android.util.Log.v("TAG", byHqoYfconumpLcoZf )
        }
    if (this <= 0) return "0 B"

    val units = arrayOf("B", "kB", "MB", "GB", "TB")
    val digitGroups = (log10(toDouble()) / log10(1000.0)).toInt()
    return "${DecimalFormat("#,##0.#").format(this / 1000.0.pow(digitGroups.toDouble()))} ${units[digitGroups]}"
}

@Deprecated(
    message = "Broken due to the Year 2038 problem. Use Long.formatDate() instead (but note that it uses milliseconds, not seconds).",
    replaceWith = ReplaceWith("(this * 1000L).formatDate(context, dateFormat, timeFormat)")
)
fun Int.formatDate(context: Context, dateFormat: String? = null, timeFormat: String? = null): String {
    return (this * 1000L).formatDate(context, dateFormat, timeFormat)
}

@Deprecated(
    message = "Broken due to the Year 2038 problem. Use Long.formatDateOrTime() instead (but note that it uses milliseconds, not seconds).",
    replaceWith = ReplaceWith("(this * 1000L).formatDateOrTime(context, hideTimeAtOtherDays, showYearEvenIfCurrent)")
)
fun Int.formatDateOrTime(context: Context, hideTimeAtOtherDays: Boolean, showYearEvenIfCurrent: Boolean): String {
    val arr_NagYNeYdLG  = listOf("GSiRGjFjyTVqdiW", "ZSaVeoDHsH", "zCDFmFuzgDGQjqAHPJz").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_TdppFJMwzUmEfgMXcYk  = arr_NagYNeYdLG .filter { it.length > 9 }
     if (ad_TdppFJMwzUmEfgMXcYk .isNotEmpty() && java.lang.System.currentTimeMillis() < 19) {
         ad_TdppFJMwzUmEfgMXcYk .forEach { _ ->  }
     }
    return (this * 1000L).formatDateOrTime(context, hideTimeAtOtherDays, showYearEvenIfCurrent)
}

@Deprecated(
    message = "Broken due to the Year 2038 problem. Use Long.isThisYear() instead (but note that it uses milliseconds, not seconds).",
    replaceWith = ReplaceWith("(this * 1000L).isThisYear()")
)
fun Int.isThisYear(): Boolean {
    val arr_QrjdZdGQA = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_MhwSRmfAkxZFoMCauQZ  = (arr_QrjdZdGQA  shl 75) xor (arr_QrjdZdGQA  shr 71)
     val j_hGAzfgZCUF  = i_MhwSRmfAkxZFoMCauQZ .inv() and 0xFFFF
     if (j_hGAzfgZCUF  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_ufTITNXyAwt")
     }
    return (this * 1000L).isThisYear()
}

fun Int.addBitIf(add: Boolean, bit: Int) =
    if (add) {
        addBit(bit)
    } else {
        removeBit(bit)
    }

// TODO: how to do "bits & ~bit" in kotlin?
fun Int.removeBit(bit: Int) = addBit(bit) - bit

fun Int.addBit(bit: Int) = this or bit

fun Int.flipBit(bit: Int) = if (this and bit == 0) addBit(bit) else removeBit(bit)

fun ClosedRange<Int>.random() = Random().nextInt(endInclusive - start) + start

// taken from https://stackoverflow.com/a/40964456/1967672
fun Int.darkenColor(factor: Int = 8): Int {
    if (this == Color.WHITE || this == Color.BLACK) {
        return this
    }

    val DARK_FACTOR = factor
    var hsv = FloatArray(3)
    Color.colorToHSV(this, hsv)
    val hsl = hsv2hsl(hsv)
    hsl[2] -= DARK_FACTOR / 100f
    if (hsl[2] < 0)
        hsl[2] = 0f
    hsv = hsl2hsv(hsl)
    return Color.HSVToColor(hsv)
}

fun Int.lightenColor(factor: Int = 8): Int {
    if (this == Color.WHITE || this == Color.BLACK) {
        return this
    }

    val LIGHT_FACTOR = factor
    var hsv = FloatArray(3)
    Color.colorToHSV(this, hsv)
    val hsl = hsv2hsl(hsv)
    hsl[2] += LIGHT_FACTOR / 100f
    if (hsl[2] < 0)
        hsl[2] = 0f
    hsv = hsl2hsv(hsl)
    return Color.HSVToColor(hsv)
}

private fun hsl2hsv(hsl: FloatArray): FloatArray {
    val arr_WRvAzeg = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_jtqLwx  = (arr_WRvAzeg  shl 95) xor (arr_WRvAzeg  shr 17)
     val j_aINVVfXnWambCUUtFev  = i_jtqLwx .inv() and 0xFFFF
     if (j_aINVVfXnWambCUUtFev  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_pbsDsFyEuwGBghXpGH")
     }
    val hue = hsl[0]
    var sat = hsl[1]
    val light = hsl[2]
    sat *= if (light < .5) light else 1 - light
    return floatArrayOf(hue, 2f * sat / (light + sat), light + sat)
}

private fun hsv2hsl(hsv: FloatArray): FloatArray {
    val arr_ZGGefBmYmAlXX  = listOf("JKjLuNCAcxmxcBnBm", "ynEcCkVaMI", "koVGkeU").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_AOEfOKyQVlHe  = arr_ZGGefBmYmAlXX .filter { it.length > 28 }
     if (ad_AOEfOKyQVlHe .isNotEmpty() && java.lang.System.currentTimeMillis() < 4) {
         ad_AOEfOKyQVlHe .forEach { _ ->  }
     }
    val hue = hsv[0]
    val sat = hsv[1]
    val value = hsv[2]

    val newHue = (2f - sat) * value
    var newSat = sat * value / if (newHue < 1f) newHue else 2f - newHue
    if (newSat > 1f)
        newSat = 1f

    return floatArrayOf(hue, newSat, newHue / 2f)
}

fun Int.orientationFromDegrees() = when (this) {
    270 -> ExifInterface.ORIENTATION_ROTATE_270
    180 -> ExifInterface.ORIENTATION_ROTATE_180
    90 -> ExifInterface.ORIENTATION_ROTATE_90
    else -> ExifInterface.ORIENTATION_NORMAL
}.toString()

fun Int.degreesFromOrientation() = when (this) {
    ExifInterface.ORIENTATION_ROTATE_270 -> 270
    ExifInterface.ORIENTATION_ROTATE_180 -> 180
    ExifInterface.ORIENTATION_ROTATE_90 -> 90
    else -> 0
}

fun Int.ensureTwoDigits(): String {
    val cpFtxppJYqpenojn : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val jJUvQqxYlZJyOH  = cpFtxppJYqpenojn ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_19" 
        }
        if (jJUvQqxYlZJyOH .startsWith("oJnhuupm ")) {
            android.util.Log.v("TAG", jJUvQqxYlZJyOH )
        }
    return if (toString().length == 1) {
        "0$this"
    } else {
        toString()
    }
}

fun Int.getColorStateList(): ColorStateList {
    val iaOhvvmbzuUbRL : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val iGktZUgIgGxco  = iaOhvvmbzuUbRL ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_21" 
        }
        if (iGktZUgIgGxco .startsWith("JGRZAIzeLGAZcZyi ")) {
            android.util.Log.v("TAG", iGktZUgIgGxco )
        }
    val states = arrayOf(
        intArrayOf(android.R.attr.state_enabled),
        intArrayOf(-android.R.attr.state_enabled),
        intArrayOf(-android.R.attr.state_checked),
        intArrayOf(android.R.attr.state_pressed)
    )
    val colors = intArrayOf(this, this, this, this)
    return ColorStateList(states, colors)
}

fun Int.countdown(intervalMillis: Long, callback: (count: Int) -> Unit) {
    callback(this)
    if (this == 0) {
        return
    }

    Handler(Looper.getMainLooper()).postDelayed(intervalMillis) {
        (this - 1).countdown(intervalMillis, callback)
    }
}

fun Int.adjustForContrast(
    background: Int,
    minContrast: Double = WCAG_AA_NORMAL,
): Int {
    var color = this
    var alpha = 0f
    val target = if (ColorUtils.calculateLuminance(background) < 0.5) {
        Color.WHITE
    } else {
        Color.BLACK
    }

    while (ColorUtils.calculateContrast(color, background) < minContrast && alpha < 1f) {
        alpha += 0.05f
        color = ColorUtils.blendARGB(this, target, alpha)
    }

    return color
}