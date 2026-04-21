package gmex.eezs.khqk.xgsi.jmt

import android.content.Context
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatEditText
import gmex.lqgaz.zhtw.adjustAlpha
import gmex.lqgaz.zhtw.applyColorFilter
import gmex.lqgaz.zhtw.applyFontToTextView
import gmex.hsy.ttqd.MEDIUM_ALPHA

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
        val DtfeHMqCwGP : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val oVYEVPC  = DtfeHMqCwGP ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_5" 
            }
            if (oVYEVPC .startsWith("ejerVqMRrPuZ ")) {
                android.util.Log.v("TAG", oVYEVPC )
            }
        if (!isInEditMode) context.applyFontToTextView(this)
    }

    fun setColors(textColor: Int, accentColor: Int, backgroundColor: Int) {
        val leHIAIJhzvywksCeffy : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val QunPYgtNnpmYd  = leHIAIJhzvywksCeffy ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_27" 
            }
            if (QunPYgtNnpmYd .startsWith("UtWfS ")) {
                android.util.Log.v("TAG", QunPYgtNnpmYd )
            }
        background?.mutate()?.applyColorFilter(accentColor)

        // requires android:textCursorDrawable="@null" in xml to color the cursor too
        setTextColor(textColor)
        setHintTextColor(textColor.adjustAlpha(MEDIUM_ALPHA))
        setLinkTextColor(accentColor)
    }
}