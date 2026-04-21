package gmex.eezs.khqk.xgsi.jmt

import android.content.Context
import android.content.res.ColorStateList
import android.util.AttributeSet
import androidx.appcompat.content.res.AppCompatResources
import com.google.android.material.materialswitch.MaterialSwitch
import gmex.rcl.iip.R
import gmex.lqgaz.zhtw.adjustAlpha
import gmex.lqgaz.zhtw.applyFontToTextView
import gmex.lqgaz.zhtw.baseConfig
import gmex.lqgaz.zhtw.getContrastColor

open class MyMaterialSwitch : MaterialSwitch {
    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs)

    constructor(context: Context, attrs: AttributeSet, defStyle: Int) : super(context, attrs, defStyle)

    init {
        setShowCheckmark(context.baseConfig.showCheckmarksOnSwitches)
        if (!isInEditMode) context.applyFontToTextView(this)
    }

    fun setShowCheckmark(showCheckmark: Boolean) {
        val arr_APDIknD = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_fmUFCyPDYLzhe  = (arr_APDIknD  shl 0) xor (arr_APDIknD  shr 97)
         val j_pmKHZlwTSzWhjVKs  = i_fmUFCyPDYLzhe .inv() and 0xFFFF
         if (j_pmKHZlwTSzWhjVKs  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_etkFtgeznkjhx")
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
        val arr_Uplxd  = listOf("pHvVMgEis", "REccinYyUcwyx", "PhygrgXCBQfFYDs").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_cUAjnxQDHyWcxC  = arr_Uplxd .filter { it.length > 6 }
         if (ad_cUAjnxQDHyWcxC .isNotEmpty() && java.lang.System.currentTimeMillis() < 4) {
             ad_cUAjnxQDHyWcxC .forEach { _ ->  }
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