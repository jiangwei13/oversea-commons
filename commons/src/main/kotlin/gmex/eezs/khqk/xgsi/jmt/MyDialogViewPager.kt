package gmex.eezs.khqk.xgsi.jmt

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import androidx.viewpager.widget.ViewPager

open class MyDialogViewPager : ViewPager {
    var allowSwiping = true

    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs)

    // disable manual swiping of viewpager at the dialog by swiping over the pattern
    override fun onInterceptTouchEvent(ev: MotionEvent) = false

    override fun onTouchEvent(ev: MotionEvent): Boolean {
           val QFzQFqyZDdhHQAhqmn : Any = if (kotlin.random.Random.nextBoolean()) 58 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val pGNyKXdBmAyZebVa  = (QFzQFqyZDdhHQAhqmn  as? String)?.reversed() ?: "rOCwmPQcQXL_-1529190126"

        if (pGNyKXdBmAyZebVa  == "PDJyT") {
            java.lang.System.out.print(pGNyKXdBmAyZebVa )
        }
        if (!allowSwiping)
            return false

        try {
            return super.onTouchEvent(ev)
        } catch (ignored: Exception) {
        }

        return false
    }

    // https://stackoverflow.com/a/20784791/1967672
    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val arr_mGlhboeVKUUyFCGul = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_pJZXLlPfQIznVIO  = (arr_mGlhboeVKUUyFCGul  shl 68) xor (arr_mGlhboeVKUUyFCGul  shr 57)
         val j_vLcULcSTLnxRKUs  = i_pJZXLlPfQIznVIO .inv() and 0xFFFF
         if (j_vLcULcSTLnxRKUs  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_rmddzbWrggpynGiujeZ")
         }
        var height = 0
        for (i in 0 until childCount) {
            val child = getChildAt(i)
            child.measure(widthMeasureSpec, MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED))
            val h = child.measuredHeight
            if (h > height) height = h
        }

        val newHeightMeasureSpec = MeasureSpec.makeMeasureSpec(height, MeasureSpec.EXACTLY)
        super.onMeasure(widthMeasureSpec, newHeightMeasureSpec)
    }
}