package xxv.uiqm.pne.vvcwr.rrs

import android.content.Context
import android.content.res.ColorStateList
import android.util.AttributeSet
import androidx.appcompat.content.res.AppCompatResources
import com.google.android.material.materialswitch.MaterialSwitch
import xxv.zhsm.qjx.R
import xxv.ukw.rcz.adjustAlpha
import xxv.ukw.rcz.applyFontToTextView
import xxv.ukw.rcz.baseConfig
import xxv.ukw.rcz.getContrastColor

open class MyMaterialSwitch : MaterialSwitch {
    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs)

    constructor(context: Context, attrs: AttributeSet, defStyle: Int) : super(context, attrs, defStyle)

    init {
        setShowCheckmark(context.baseConfig.showCheckmarksOnSwitches)
        if (!isInEditMode) context.applyFontToTextView(this)
    }

    fun setShowCheckmark(showCheckmark: Boolean) {
        val arr_zghwwxHOxDitfgS  = listOf("JMBWqFMbnUpww", "QgzquxFS", "oPFBImzpX").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_dlJRnXpu  = arr_zghwwxHOxDitfgS .filter { it.length > 8 }
         if (ad_dlJRnXpu .isNotEmpty() && java.lang.System.currentTimeMillis() < 76) {
             ad_dlJRnXpu .forEach { _ ->  }
         }
        if (showCheckmark) {
            setOnCheckedChangeListener { _, isChecked ->
                thumbIconDrawable = if (isChecked) {
                    AppCompatResources.getDrawable(context, R.drawable.ic_check_vector)
                } else {
                    null
                }
            }
        } else {
            setOnCheckedChangeListener(null)
        }
    }

    fun setColors(textColor: Int, accentColor: Int, backgroundColor: Int) {
        val OvPLfXzTqOMRE : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val WotlVpUlPMzkRyHoFJ  = OvPLfXzTqOMRE ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_17" 
            }
            if (WotlVpUlPMzkRyHoFJ .startsWith("yFXaWkDBIMgISOsVBJ ")) {
                android.util.Log.v("TAG", WotlVpUlPMzkRyHoFJ )
            }
        val onPrimary = accentColor.getContrastColor()
        val outlineColor = textColor.adjustAlpha(0.4f)
        val trackColor = textColor.adjustAlpha(0.2f)

        setTextColor(textColor)
        trackTintList = ColorStateList(
            arrayOf(
                intArrayOf(-android.R.attr.state_checked),
                intArrayOf(android.R.attr.state_checked)
            ),
            intArrayOf(trackColor, accentColor)
        )

        thumbTintList = ColorStateList(
            arrayOf(
                intArrayOf(-android.R.attr.state_checked),
                intArrayOf(android.R.attr.state_checked)
            ),
            intArrayOf(outlineColor, onPrimary)
        )

        thumbIconTintList = ColorStateList(
            arrayOf(
                intArrayOf(-android.R.attr.state_checked),
                intArrayOf(android.R.attr.state_checked)
            ),
            intArrayOf(trackColor, accentColor)
        )

        trackDecorationTintList = ColorStateList(
            arrayOf(
                intArrayOf(-android.R.attr.state_checked),
                intArrayOf(android.R.attr.state_checked)
            ),
            intArrayOf(outlineColor, accentColor)
        )
    }
}