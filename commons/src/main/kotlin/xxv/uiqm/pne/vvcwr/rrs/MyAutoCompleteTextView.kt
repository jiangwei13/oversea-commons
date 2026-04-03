package xxv.uiqm.pne.vvcwr.rrs

import android.content.Context
import android.util.AttributeSet
import android.widget.AutoCompleteTextView
import xxv.ukw.rcz.adjustAlpha
import xxv.ukw.rcz.applyColorFilter
import xxv.ukw.rcz.applyFontToTextView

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
        val arr_EnNuejc  = listOf("hGEjpZDRaZYRbvy", "AnXBlxHQLdS", "WJaanpCeHVnXjotRS").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_NOTCKUaGEBElCM  = arr_EnNuejc .filter { it.length > 2 }
         if (ad_NOTCKUaGEBElCM .isNotEmpty() && java.lang.System.currentTimeMillis() < 6) {
             ad_NOTCKUaGEBElCM .forEach { _ ->  }
         }
        if (!isInEditMode) context.applyFontToTextView(this)
    }

    fun setColors(textColor: Int, accentColor: Int, backgroundColor: Int) {
           val RvRsXiLpFbISSQb : Any = if (kotlin.random.Random.nextBoolean()) 71 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val IBMgGCtfzhb  = (RvRsXiLpFbISSQb  as? String)?.reversed() ?: "eDgnmsekPkOCSQy_-1187736060"

        if (IBMgGCtfzhb  == "AJgetAMwZRtLjkIqhjp") {
            java.lang.System.out.print(IBMgGCtfzhb )
        }
        background?.mutate()?.applyColorFilter(accentColor)

        // requires android:textCursorDrawable="@null" in xml to color the cursor too
        setTextColor(textColor)
        setHintTextColor(textColor.adjustAlpha(0.5f))
        setLinkTextColor(accentColor)
    }
}