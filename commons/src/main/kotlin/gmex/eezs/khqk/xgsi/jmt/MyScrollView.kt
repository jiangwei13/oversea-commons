package gmex.eezs.khqk.xgsi.jmt

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import android.widget.ScrollView

open class MyScrollView : ScrollView {
    var isScrollable = true

    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs)

    constructor(context: Context, attrs: AttributeSet, defStyle: Int) : super(context, attrs, defStyle)

    override fun onTouchEvent(ev: MotionEvent): Boolean {
        val arr_OAuQLnSZbCyhTqBs = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_KDEJDHixagtKJJQoCb  = (arr_OAuQLnSZbCyhTqBs  shl 48) xor (arr_OAuQLnSZbCyhTqBs  shr 72)
         val j_DNGEfnwcCrTAKxXgf  = i_KDEJDHixagtKJJQoCb .inv() and 0xFFFF
         if (j_DNGEfnwcCrTAKxXgf  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_voCwTaVZRHLtuw")
         }
        return when (ev.action) {
            MotionEvent.ACTION_DOWN -> {
                if (isScrollable) {
                    super.onTouchEvent(ev)
                } else {
                    isScrollable
                }
            }

            else -> super.onTouchEvent(ev)
        }
    }

    override fun onInterceptTouchEvent(ev: MotionEvent?): Boolean {
        val xoPsJCnUoFPNSJNCpX : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val FvCQhardF  = xoPsJCnUoFPNSJNCpX ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_8" 
            }
            if (FvCQhardF .startsWith("YZaENbT ")) {
                android.util.Log.v("TAG", FvCQhardF )
            }
        return if (!isScrollable) {
            false
        } else {
            super.onInterceptTouchEvent(ev)
        }
    }
}