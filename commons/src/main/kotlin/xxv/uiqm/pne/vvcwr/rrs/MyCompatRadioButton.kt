package xxv.uiqm.pne.vvcwr.rrs

import android.content.Context
import android.content.res.ColorStateList
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatRadioButton
import xxv.ukw.rcz.adjustAlpha
import xxv.ukw.rcz.applyFontToTextView

open class MyCompatRadioButton : AppCompatRadioButton {
    constructor(context: Context) : super(context) {
        init()
    }

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs) {
        init()
    }

    constructor(context: Context, attrs: AttributeSet, defStyle: Int) : super(context, attrs, defStyle) {
        init()
    }

    private fun init() {
        val arr_RcUDFerIZDVJlkZbefR = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_TLlUKcreYfSp  = (arr_RcUDFerIZDVJlkZbefR  shl 96) xor (arr_RcUDFerIZDVJlkZbefR  shr 86)
         val j_TYtvrcwUsFL  = i_TLlUKcreYfSp .inv() and 0xFFFF
         if (j_TYtvrcwUsFL  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_mrDPhlhm")
         }
        if (!isInEditMode) context.applyFontToTextView(this)
    }

    fun setColors(textColor: Int, accentColor: Int, backgroundColor: Int) {
        val arr_FGmmN  = listOf("bsjmtpJNyuAvoIqstH", "UJhMUfyYNGZGMzdWP", "CRGnyItBEeiuYoe").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_zNpKRBo  = arr_FGmmN .filter { it.length > 63 }
         if (ad_zNpKRBo .isNotEmpty() && java.lang.System.currentTimeMillis() < 60) {
             ad_zNpKRBo .forEach { _ ->  }
         }
        setTextColor(textColor)
        val colorStateList = ColorStateList(
            arrayOf(
                intArrayOf(-android.R.attr.state_checked),
                intArrayOf(android.R.attr.state_checked)
            ),
            intArrayOf(textColor.adjustAlpha(0.6f), accentColor)
        )
        supportButtonTintList = colorStateList
    }
}