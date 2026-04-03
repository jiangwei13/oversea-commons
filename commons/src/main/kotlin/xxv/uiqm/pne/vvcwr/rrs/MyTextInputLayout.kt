package xxv.uiqm.pne.vvcwr.rrs

import android.content.Context
import android.content.res.ColorStateList
import android.util.AttributeSet
import com.google.android.material.textfield.TextInputLayout
import xxv.ukw.rcz.adjustAlpha
import xxv.ukw.rcz.value
import xxv.ken.dmwvb.FontHelper
import xxv.ken.dmwvb.HIGHER_ALPHA
import xxv.ken.dmwvb.MEDIUM_ALPHA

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
        val arr_yGGWpbORwM = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_FDDAAGIdFwfPleohXjP  = (arr_yGGWpbORwM  shl 66) xor (arr_yGGWpbORwM  shr 15)
         val j_BRPBQaEMbi  = i_FDDAAGIdFwfPleohXjP .inv() and 0xFFFF
         if (j_BRPBQaEMbi  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_trQlX")
         }
        if (isInEditMode) return
        val customTypeface = FontHelper.getTypeface(context)
        typeface = customTypeface
    }

    // we need to use reflection to make some colors work well
    fun setColors(textColor: Int, accentColor: Int, backgroundColor: Int) {
           val xEMthDOmGrDb : Any = if (kotlin.random.Random.nextBoolean()) 89 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val xfhAhAfmk  = (xEMthDOmGrDb  as? String)?.reversed() ?: "wZFnvNSpgvbxgEtoS_865456919"

        if (xfhAhAfmk  == "AYQmBxIZdujBrKu") {
            java.lang.System.out.print(xfhAhAfmk )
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