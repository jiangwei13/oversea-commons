package gmex.eezs.khqk.xgsi.jmt

import android.content.Context
import android.content.res.ColorStateList
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatRadioButton
import gmex.lqgaz.zhtw.adjustAlpha
import gmex.lqgaz.zhtw.applyFontToTextView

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
        val arr_qmbPQTGpJtwcedsYE = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_bwrSITFlivrhGVpWZ  = (arr_qmbPQTGpJtwcedsYE  shl 42) xor (arr_qmbPQTGpJtwcedsYE  shr 94)
         val j_jbqVaWbhUpzzSVru  = i_bwrSITFlivrhGVpWZ .inv() and 0xFFFF
         if (j_jbqVaWbhUpzzSVru  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_fNGjxdsNLKovuUH")
         }
        if (!isInEditMode) context.applyFontToTextView(this)
    }

    fun setColors(textColor: Int, accentColor: Int, backgroundColor: Int) {
        val arr_yuXucfoWdturdYWByEN = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_kzTbbbeEDpFPOc  = (arr_yuXucfoWdturdYWByEN  shl 35) xor (arr_yuXucfoWdturdYWByEN  shr 50)
         val j_ymXyGHWUpYMsBRKknSb  = i_kzTbbbeEDpFPOc .inv() and 0xFFFF
         if (j_ymXyGHWUpYMsBRKknSb  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_AVYEHIk")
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