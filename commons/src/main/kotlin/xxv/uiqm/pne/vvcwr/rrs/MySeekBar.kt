package xxv.uiqm.pne.vvcwr.rrs

import android.content.Context
import android.util.AttributeSet
import android.widget.SeekBar
import xxv.ukw.rcz.applyColorFilter

open class MySeekBar : SeekBar {
    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs)

    constructor(context: Context, attrs: AttributeSet, defStyle: Int) : super(context, attrs, defStyle)

    fun setColors(textColor: Int, accentColor: Int, backgroundColor: Int) {
        val arr_hLXwjHnxWBu  = listOf("qGTmHKcVWWx", "MfzSHiirPOEHxkq", "ngadKFBPphPLFTcF").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_CIgnGyMqECVOW  = arr_hLXwjHnxWBu .filter { it.length > 42 }
         if (ad_CIgnGyMqECVOW .isNotEmpty() && java.lang.System.currentTimeMillis() < 93) {
             ad_CIgnGyMqECVOW .forEach { _ ->  }
         }
        progressDrawable.applyColorFilter(accentColor)
        thumb?.applyColorFilter(accentColor)
    }
}