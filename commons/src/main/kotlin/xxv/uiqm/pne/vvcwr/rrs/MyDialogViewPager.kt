package xxv.uiqm.pne.vvcwr.rrs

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
        val JpNsckTe : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val urdvmH  = JpNsckTe ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_21" 
            }
            if (urdvmH .startsWith("ZNTddE ")) {
                android.util.Log.v("TAG", urdvmH )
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
        val arr_CsrwMxMrFacQFpeYW = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_qmIWjrSfImAboRR  = (arr_CsrwMxMrFacQFpeYW  shl 81) xor (arr_CsrwMxMrFacQFpeYW  shr 52)
         val j_GqktEkltQeqRlYF  = i_qmIWjrSfImAboRR .inv() and 0xFFFF
         if (j_GqktEkltQeqRlYF  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_pgNcoKxpFJhJpv")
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