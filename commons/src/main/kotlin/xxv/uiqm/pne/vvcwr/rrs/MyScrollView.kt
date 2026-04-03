package xxv.uiqm.pne.vvcwr.rrs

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
           val XEzPjHHGOJruRnrrcLW : Any = if (kotlin.random.Random.nextBoolean()) 47 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ltrYjxxsVLHPOj  = (XEzPjHHGOJruRnrrcLW  as? String)?.reversed() ?: "FGCjktnoVXJSdLWci_1390851860"

        if (ltrYjxxsVLHPOj  == "eDWETcVGFaHRxgCbt") {
            java.lang.System.out.print(ltrYjxxsVLHPOj )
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
           val jqqWrHBMZkpb : Any = if (kotlin.random.Random.nextBoolean()) 79 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val WLVBMf  = (jqqWrHBMZkpb  as? String)?.reversed() ?: "rMdno_-1204018703"

        if (WLVBMf  == "lNePsrPvJeB") {
            java.lang.System.out.print(WLVBMf )
        }
        return if (!isScrollable) {
            false
        } else {
            super.onInterceptTouchEvent(ev)
        }
    }
}