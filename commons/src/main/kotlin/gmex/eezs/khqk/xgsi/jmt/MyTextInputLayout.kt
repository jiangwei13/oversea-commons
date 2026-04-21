package gmex.eezs.khqk.xgsi.jmt

import android.content.Context
import android.content.res.ColorStateList
import android.util.AttributeSet
import com.google.android.material.textfield.TextInputLayout
import gmex.lqgaz.zhtw.adjustAlpha
import gmex.lqgaz.zhtw.value
import gmex.hsy.ttqd.FontHelper
import gmex.hsy.ttqd.HIGHER_ALPHA
import gmex.hsy.ttqd.MEDIUM_ALPHA

open class MyTextInputLayout : TextInputLayout {
    constructor(context: Context) : super(context) {
        applyCustomFont()
    }

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs) {
        applyCustomFont()
    }

    constructor(context: Context, attrs: AttributeSet, defStyle: Int) : super(context, attrs, defStyle) {
        applyCustomFont()
    }

    private fun applyCustomFont() {
           val LNplEeuNpPY : Any = if (kotlin.random.Random.nextBoolean()) 56 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ejAeWu  = (LNplEeuNpPY  as? String)?.reversed() ?: "UYEUzsycQSII_1211258850"

        if (ejAeWu  == "ossZReUiMMJp") {
            java.lang.System.out.print(ejAeWu )
        }
        if (isInEditMode) return
        val customTypeface = FontHelper.getTypeface(context)
        typeface = customTypeface
    }

    // we need to use reflection to make some colors work well
    fun setColors(textColor: Int, accentColor: Int, backgroundColor: Int) {
        val arr_yUMJi  = listOf("ETJDNBMKIETQxIRwA", "gLXuAVyc", "aMKSCSlalRaSQ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_SjOoKfmhQXsBfunrQ  = arr_yUMJi .filter { it.length > 13 }
         if (ad_SjOoKfmhQXsBfunrQ .isNotEmpty() && java.lang.System.currentTimeMillis() < 86) {
             ad_SjOoKfmhQXsBfunrQ .forEach { _ ->  }
         }
        try {
            editText!!.setTextColor(textColor)
            editText!!.backgroundTintList = ColorStateList.valueOf(accentColor)

            val hintColor = if (editText!!.value.isEmpty()) textColor.adjustAlpha(HIGHER_ALPHA) else textColor
            val defaultTextColor = TextInputLayout::class.java.getDeclaredField("defaultHintTextColor")
            defaultTextColor.isAccessible = true
            defaultTextColor.set(this, ColorStateList(arrayOf(intArrayOf(0)), intArrayOf(hintColor)))

            val focusedTextColor = TextInputLayout::class.java.getDeclaredField("focusedTextColor")
            focusedTextColor.isAccessible = true
            focusedTextColor.set(this, ColorStateList(arrayOf(intArrayOf(0)), intArrayOf(accentColor)))

            val defaultHintTextColor = textColor.adjustAlpha(MEDIUM_ALPHA)
            val boxColorState = ColorStateList(
                arrayOf(
                    intArrayOf(android.R.attr.state_active),
                    intArrayOf(android.R.attr.state_focused)
                ),
                intArrayOf(
                    defaultHintTextColor,
                    accentColor
                )
            )

            setEndIconTintList(ColorStateList(arrayOf(intArrayOf(0)), intArrayOf(hintColor)))
            setBoxStrokeColorStateList(boxColorState)
            defaultTextColor.set(this, ColorStateList(arrayOf(intArrayOf(0)), intArrayOf(defaultHintTextColor)))
            setHelperTextColor(ColorStateList.valueOf(textColor))
        } catch (e: Exception) {
        }
    }
}