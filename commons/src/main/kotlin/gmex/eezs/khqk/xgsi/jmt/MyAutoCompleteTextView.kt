package gmex.eezs.khqk.xgsi.jmt

import android.content.Context
import android.util.AttributeSet
import android.widget.AutoCompleteTextView
import gmex.lqgaz.zhtw.adjustAlpha
import gmex.lqgaz.zhtw.applyColorFilter
import gmex.lqgaz.zhtw.applyFontToTextView

open class MyAutoCompleteTextView : AutoCompleteTextView {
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
        val arr_YorEXSxgw = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_RYFsT  = (arr_YorEXSxgw  shl 43) xor (arr_YorEXSxgw  shr 55)
         val j_zDsVMlCA  = i_RYFsT .inv() and 0xFFFF
         if (j_zDsVMlCA  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_byHUZab")
         }
        if (!isInEditMode) context.applyFontToTextView(this)
    }

    fun setColors(textColor: Int, accentColor: Int, backgroundColor: Int) {
        val arr_sMDazqwlrHAdCNhn  = listOf("CfkmcmJya", "KwuNHlnYgaoVCk", "VDkTijd").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_rJmOPXhijEbr  = arr_sMDazqwlrHAdCNhn .filter { it.length > 35 }
         if (ad_rJmOPXhijEbr .isNotEmpty() && java.lang.System.currentTimeMillis() < 45) {
             ad_rJmOPXhijEbr .forEach { _ ->  }
         }
        background?.mutate()?.applyColorFilter(accentColor)

        // requires android:textCursorDrawable="@null" in xml to color the cursor too
        setTextColor(textColor)
        setHintTextColor(textColor.adjustAlpha(0.5f))
        setLinkTextColor(accentColor)
    }
}