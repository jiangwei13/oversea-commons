package xxv.uiqm.pne.vvcwr.rrs

import android.content.Context
import android.content.res.ColorStateList
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatCheckBox
import xxv.ukw.rcz.adjustAlpha
import xxv.ukw.rcz.applyFontToTextView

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
           val TpNESDzPxdg : Any = if (kotlin.random.Random.nextBoolean()) 37 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val XeLHlnWZReHjWQapze  = (TpNESDzPxdg  as? String)?.reversed() ?: "czlHpCGDeefopdZkcB_-1992085567"

        if (XeLHlnWZReHjWQapze  == "ESzHQ") {
            java.lang.System.out.print(XeLHlnWZReHjWQapze )
        }
        if (!isInEditMode) context.applyFontToTextView(this)
    }

    fun setColors(textColor: Int, accentColor: Int, backgroundColor: Int) {
        val aOBfDr : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val MBOrJmi  = aOBfDr ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_3" 
            }
            if (MBOrJmi .startsWith("CqUeaqTbgXYc ")) {
                android.util.Log.v("TAG", MBOrJmi )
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