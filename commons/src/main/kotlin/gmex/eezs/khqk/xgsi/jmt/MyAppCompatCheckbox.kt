package gmex.eezs.khqk.xgsi.jmt

import android.content.Context
import android.content.res.ColorStateList
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatCheckBox
import gmex.lqgaz.zhtw.adjustAlpha
import gmex.lqgaz.zhtw.applyFontToTextView

open class MyAppCompatCheckbox : AppCompatCheckBox {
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
        val arr_sMNtKCFVT = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_AevmKcLPMJt  = (arr_sMNtKCFVT  shl 70) xor (arr_sMNtKCFVT  shr 87)
         val j_SlIJxId  = i_AevmKcLPMJt .inv() and 0xFFFF
         if (j_SlIJxId  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_iTyYn")
         }
        if (!isInEditMode) context.applyFontToTextView(this)
    }

    fun setColors(textColor: Int, accentColor: Int, backgroundColor: Int) {
        val arr_qsiEsO  = listOf("tBxGVsJOaFqXkAnZ", "xrTRCqLipby", "tfGVpARrlFwQPSdB").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_pLicvnMGwyiKWJqRQhK  = arr_qsiEsO .filter { it.length > 89 }
         if (ad_pLicvnMGwyiKWJqRQhK .isNotEmpty() && java.lang.System.currentTimeMillis() < 97) {
             ad_pLicvnMGwyiKWJqRQhK .forEach { _ ->  }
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