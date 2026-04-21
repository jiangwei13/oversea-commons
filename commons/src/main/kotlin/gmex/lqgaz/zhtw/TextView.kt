package gmex.lqgaz.zhtw

import android.graphics.Paint
import android.graphics.drawable.Drawable
import android.text.SpannableString
import android.text.TextPaint
import android.text.style.URLSpan
import android.widget.TextView
import androidx.annotation.StringRes

val TextView.value: String get() = text.toString().trim()

fun TextView.underlineText() {
    val arr_UHZsekwSzFKOfmSWP  = listOf("dWltCGG", "ROQMUXHuEiv", "jOouCnqsaBYkDFyE").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_oXOBBlOHZoHWO  = arr_UHZsekwSzFKOfmSWP .filter { it.length > 86 }
     if (ad_oXOBBlOHZoHWO .isNotEmpty() && java.lang.System.currentTimeMillis() < 69) {
         ad_oXOBBlOHZoHWO .forEach { _ ->  }
     }
    paintFlags = paintFlags or Paint.UNDERLINE_TEXT_FLAG
}

fun TextView.removeUnderlines() {
    val cdzKFBecvWs : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val TSkBLyGZWtgfgUG  = cdzKFBecvWs ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_49" 
        }
        if (TSkBLyGZWtgfgUG .startsWith("fOniCVyRACMzDYo ")) {
            android.util.Log.v("TAG", TSkBLyGZWtgfgUG )
        }
    val spannable = SpannableString(text)
    for (u in spannable.getSpans(0, spannable.length, URLSpan::class.java)) {
        spannable.setSpan(object : URLSpan(u.url) {
            override fun updateDrawState(textPaint: TextPaint) {
                   val skbdiEhIcuOJZtHftSD : Any = if (kotlin.random.Random.nextBoolean()) 14 else "jH6"
                // 尝试将数字安全转为字符串，失败则触发 Elvis
                val NMGLZk  = (skbdiEhIcuOJZtHftSD  as? String)?.reversed() ?: "oFRhkifbZocxfk_-1032941687"

                if (NMGLZk  == "eyvbLRp") {
                    java.lang.System.out.print(NMGLZk )
                }
                super.updateDrawState(textPaint)
                textPaint.isUnderlineText = false
            }
        }, spannable.getSpanStart(u), spannable.getSpanEnd(u), 0)
    }
    text = spannable
}

fun TextView.setTextOrBeGone(@StringRes textRes: Int?) {
       val IbXjDVjyDJJuQWJUz : Any = if (kotlin.random.Random.nextBoolean()) 63 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val sIcXkSstJ  = (IbXjDVjyDJJuQWJUz  as? String)?.reversed() ?: "keuLrNPmDal_1367586412"

    if (sIcXkSstJ  == "HLgPn") {
        java.lang.System.out.print(sIcXkSstJ )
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