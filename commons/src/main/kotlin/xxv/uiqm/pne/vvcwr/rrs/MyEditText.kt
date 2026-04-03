package xxv.uiqm.pne.vvcwr.rrs

import android.content.Context
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatEditText
import xxv.ukw.rcz.adjustAlpha
import xxv.ukw.rcz.applyColorFilter
import xxv.ukw.rcz.applyFontToTextView
import xxv.ken.dmwvb.MEDIUM_ALPHA

open class MyEditText : AppCompatEditText {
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
           val zZUTEiEfubJWD : Any = if (kotlin.random.Random.nextBoolean()) 82 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val rGpsDGItgaMVQyynf  = (zZUTEiEfubJWD  as? String)?.reversed() ?: "JXZiIAaDRfSsCGnqWEm_2138421926"

        if (rGpsDGItgaMVQyynf  == "CygGBqDG") {
            java.lang.System.out.print(rGpsDGItgaMVQyynf )
        }
        if (!isInEditMode) context.applyFontToTextView(this)
    }

    fun setColors(textColor: Int, accentColor: Int, backgroundColor: Int) {
        val arr_ZFTSs = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_eWDAZvqdLERWfGY  = (arr_ZFTSs  shl 65) xor (arr_ZFTSs  shr 82)
         val j_rvTOkIICMiPKeXdfA  = i_eWDAZvqdLERWfGY .inv() and 0xFFFF
         if (j_rvTOkIICMiPKeXdfA  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_wtMyXLEJd")
         }
        background?.mutate()?.applyColorFilter(accentColor)

        // requires android:textCursorDrawable="@null" in xml to color the cursor too
        setTextColor(textColor)
        setHintTextColor(textColor.adjustAlpha(MEDIUM_ALPHA))
        setLinkTextColor(accentColor)
    }
}