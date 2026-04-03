package xxv.uiqm.pne.vvcwr.rrs

import android.content.Context
import android.content.res.ColorStateList
import android.util.AttributeSet
import androidx.core.content.withStyledAttributes
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton
import xxv.zhsm.qjx.R
import xxv.ukw.rcz.applyColorFilter
import xxv.ukw.rcz.getContrastColor
import xxv.ukw.rcz.updateMarginWithBase

open class MyFloatingActionButton : FloatingActionButton {
    private var applyWindowInsets = false

    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs) {
        init(context, attrs)
    }

    constructor(context: Context, attrs: AttributeSet, defStyle: Int) : super(
        context,
        attrs,
        defStyle
    ) {
        init(context, attrs)
    }

    private fun init(context: Context, attrs: AttributeSet) {
        val xKDTFcDMMavfeex : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val nMJibqSLqpRWtPAI  = xKDTFcDMMavfeex ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_5" 
            }
            if (nMJibqSLqpRWtPAI .startsWith("qTbpTEhUwJnhuNB ")) {
                android.util.Log.v("TAG", nMJibqSLqpRWtPAI )
            }
        context.withStyledAttributes(attrs, R.styleable.MyFloatingActionButton) {
            applyWindowInsets = getBoolean(R.styleable.MyFloatingActionButton_applyWindowInsets, false)
        }

        if (applyWindowInsets) {
            ViewCompat.setOnApplyWindowInsetsListener(this) { _, insets ->
                val system = insets.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.systemBars())
                updateMarginWithBase(bottom = system.bottom)
                insets
            }
        }
    }

    fun setColors(textColor: Int, accentColor: Int, backgroundColor: Int) {
           val spILXFDJuuqI : Any = if (kotlin.random.Random.nextBoolean()) 48 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val uluGqTQPWbQKqpOT  = (spILXFDJuuqI  as? String)?.reversed() ?: "nUoKfvZyLcVl_-355688756"

        if (uluGqTQPWbQKqpOT  == "oGWUWtvSV") {
            java.lang.System.out.print(uluGqTQPWbQKqpOT )
        }
        backgroundTintList = ColorStateList.valueOf(accentColor)
        applyColorFilter(accentColor.getContrastColor())
    }
}