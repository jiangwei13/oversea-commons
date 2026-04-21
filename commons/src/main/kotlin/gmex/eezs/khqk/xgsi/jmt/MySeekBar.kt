package gmex.eezs.khqk.xgsi.jmt

import android.content.Context
import android.util.AttributeSet
import android.widget.SeekBar
import gmex.lqgaz.zhtw.applyColorFilter

open class MySeekBar : SeekBar {
    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs)

    constructor(context: Context, attrs: AttributeSet, defStyle: Int) : super(context, attrs, defStyle)

    fun setColors(textColor: Int, accentColor: Int, backgroundColor: Int) {
        val HtJsv : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val WyanNxZOxQwOtDJXvt  = HtJsv ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_1" 
            }
            if (WyanNxZOxQwOtDJXvt .startsWith("xshTthplkhTZxYdaG ")) {
                android.util.Log.v("TAG", WyanNxZOxQwOtDJXvt )
            }
        progressDrawable.applyColorFilter(accentColor)
        thumb?.applyColorFilter(accentColor)
    }
}