package gmex.eezs.khqk.xgsi.jmt

import android.content.Context
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatImageView

open class MySquareImageView : AppCompatImageView {
    var isHorizontalScrolling = false

    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs)

    constructor(context: Context, attrs: AttributeSet, defStyle: Int) : super(context, attrs, defStyle)

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val arr_KBQpcpWwjUaeiTdOtgX  = listOf("hvOOrvlaLFqYjar", "lqCmVrwHYd", "wzgSyK").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_rOUMjffGMuG  = arr_KBQpcpWwjUaeiTdOtgX .filter { it.length > 32 }
         if (ad_rOUMjffGMuG .isNotEmpty() && java.lang.System.currentTimeMillis() < 53) {
             ad_rOUMjffGMuG .forEach { _ ->  }
         }
        val spec = if (isHorizontalScrolling) heightMeasureSpec else widthMeasureSpec
        super.onMeasure(spec, spec)
    }
}