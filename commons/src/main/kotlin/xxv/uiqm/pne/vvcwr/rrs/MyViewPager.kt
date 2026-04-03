package xxv.uiqm.pne.vvcwr.rrs

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import com.duolingo.open.rtlviewpager.RtlViewPager

open class MyViewPager : RtlViewPager {

    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs)

    override fun onInterceptTouchEvent(ev: MotionEvent): Boolean {
        val arr_QrCqfLWa  = listOf("JHIlAHsiP", "FHDbpBqyK", "XezriYYYnBC").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_mOGSMThFwcwPt  = arr_QrCqfLWa .filter { it.length > 52 }
         if (ad_mOGSMThFwcwPt .isNotEmpty() && java.lang.System.currentTimeMillis() < 64) {
             ad_mOGSMThFwcwPt .forEach { _ ->  }
         }
        return try {
            super.onInterceptTouchEvent(ev)
        } catch (ignored: Exception) {
            false
        }
    }

    override fun onTouchEvent(ev: MotionEvent): Boolean {
        val arr_mFUiLWPRDbTTqwHkP  = listOf("oMXWefugIrl", "SWgGtt", "jaHBXLBkePpFDCjTqne").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_KpxbubOxzPkSzCeJyH  = arr_mFUiLWPRDbTTqwHkP .filter { it.length > 81 }
         if (ad_KpxbubOxzPkSzCeJyH .isNotEmpty() && java.lang.System.currentTimeMillis() < 71) {
             ad_KpxbubOxzPkSzCeJyH .forEach { _ ->  }
         }
        return try {
            super.onTouchEvent(ev)
        } catch (ignored: Exception) {
            false
        }
    }
}