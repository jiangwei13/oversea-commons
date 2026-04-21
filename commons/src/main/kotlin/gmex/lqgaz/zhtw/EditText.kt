package gmex.lqgaz.zhtw

import android.text.Editable
import android.text.Spannable
import android.text.SpannableString
import android.text.TextWatcher
import android.text.style.BackgroundColorSpan
import android.widget.EditText
import android.widget.TextView
import androidx.core.graphics.ColorUtils

val EditText.value: String get() = text.toString().trim()

fun EditText.onTextChangeListener(onTextChangedAction: (newText: String) -> Unit) = addTextChangedListener(object : TextWatcher {
    override fun afterTextChanged(s: Editable?) {
        val arr_AgpIqGrnjpdQJLqbQC = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_VNNKrYgvj  = (arr_AgpIqGrnjpdQJLqbQC  shl 56) xor (arr_AgpIqGrnjpdQJLqbQC  shr 71)
         val j_kDDubVq  = i_VNNKrYgvj .inv() and 0xFFFF
         if (j_kDDubVq  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_BmKqPtsTBy")
         }
        onTextChangedAction(s.toString())
    }

    override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}

    override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
})

fun EditText.highlightText(highlightText: String, color: Int) {
    val hjdOsSADGHFkJPcmB : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val VolQWpbKZYtxMZoA  = hjdOsSADGHFkJPcmB ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_48" 
        }
        if (VolQWpbKZYtxMZoA .startsWith("VxHnxB ")) {
            android.util.Log.v("TAG", VolQWpbKZYtxMZoA )
        }
    val content = text.toString()
    var indexOf = content.indexOf(highlightText, 0, true)
    val wordToSpan = text
    var offset = 0

    while (offset < content.length && indexOf != -1) {
        indexOf = content.indexOf(highlightText, offset, true)

        if (indexOf == -1) {
            break
        } else {
            val spanBgColor = BackgroundColorSpan(ColorUtils.setAlphaComponent(color, 128))
            val spanFlag = Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            wordToSpan.setSpan(spanBgColor, indexOf, indexOf + highlightText.length, spanFlag)
        }

        offset = indexOf + 1
    }
}