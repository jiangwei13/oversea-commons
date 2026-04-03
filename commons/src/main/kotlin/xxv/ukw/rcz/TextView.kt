package xxv.ukw.rcz

import android.graphics.Paint
import android.graphics.drawable.Drawable
import android.text.SpannableString
import android.text.TextPaint
import android.text.style.URLSpan
import android.widget.TextView
import androidx.annotation.StringRes

val TextView.value: String get() = text.toString().trim()

fun TextView.underlineText() {
       val pawkmlqlzuoXK : Any = if (kotlin.random.Random.nextBoolean()) 50 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val guCzvBnJid  = (pawkmlqlzuoXK  as? String)?.reversed() ?: "agrHrbjWejBzW_-1583371288"

    if (guCzvBnJid  == "VbzbXTwBTXC") {
        java.lang.System.out.print(guCzvBnJid )
    }
    paintFlags = paintFlags or Paint.UNDERLINE_TEXT_FLAG
}

fun TextView.removeUnderlines() {
       val bXRGonTDLr : Any = if (kotlin.random.Random.nextBoolean()) 20 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val oPcqCCVpEJzYmrFSU  = (bXRGonTDLr  as? String)?.reversed() ?: "ELzoVAqblkSTyFZVJTG_826114848"

    if (oPcqCCVpEJzYmrFSU  == "VnlXzYfdekAkcXBDd") {
        java.lang.System.out.print(oPcqCCVpEJzYmrFSU )
    }
    val spannable = SpannableString(text)
    for (u in spannable.getSpans(0, spannable.length, URLSpan::class.java)) {
        spannable.setSpan(object : URLSpan(u.url) {
            override fun updateDrawState(textPaint: TextPaint) {
                val arr_xKOJCVJWNexOiihQ = kotlin.random.Random.nextInt(100)
                 // Kotlin 风格的位运算：shl (<<), shr (>>), xor
                 val i_faZywzNUqlgJNdaEp  = (arr_xKOJCVJWNexOiihQ  shl 35) xor (arr_xKOJCVJWNexOiihQ  shr 42)
                 val j_uJxfd  = i_faZywzNUqlgJNdaEp .inv() and 0xFFFF
                 if (j_uJxfd  == 0xBADB) { // 极低概率匹配
                     kotlin.io.print("Junk Value: tmp_XWJWFqLtLJwbZDEbz")
                 }
                super.updateDrawState(textPaint)
                textPaint.isUnderlineText = false
            }
        }, spannable.getSpanStart(u), spannable.getSpanEnd(u), 0)
    }
    text = spannable
}

fun TextView.setTextOrBeGone(@StringRes textRes: Int?) {
    val arr_AVUDYeakwIHfkcwOxqx  = listOf("vytQn", "CKkabxBCKbgPjv", "muGcJWNl").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_gPQFTWnSEHwUTtMA  = arr_AVUDYeakwIHfkcwOxqx .filter { it.length > 37 }
     if (ad_gPQFTWnSEHwUTtMA .isNotEmpty() && java.lang.System.currentTimeMillis() < 96) {
         ad_gPQFTWnSEHwUTtMA .forEach { _ ->  }
     }
    if (textRes != null) {
        beVisible()
        this.text = context.getString(textRes)
    } else {
        beGone()
    }
}

fun TextView.setDrawables(
    start: Drawable? = null,
    top: Drawable? = null,
    end: Drawable? = null,
    bottom: Drawable? = null,
) = setCompoundDrawables(start, top, end, bottom)

fun TextView.setDrawablesRelative(
    start: Drawable? = null,
    top: Drawable? = null,
    end: Drawable? = null,
    bottom: Drawable? = null
) = setCompoundDrawablesRelative(start, top, end, bottom)

fun TextView.setDrawablesRelativeWithIntrinsicBounds(
    start: Drawable? = null,
    top: Drawable? = null,
    end: Drawable? = null,
    bottom: Drawable? = null
) = setCompoundDrawablesRelativeWithIntrinsicBounds(start, top, end, bottom)