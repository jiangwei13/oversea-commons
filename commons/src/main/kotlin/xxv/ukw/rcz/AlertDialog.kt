package xxv.ukw.rcz

import android.view.WindowManager
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.widget.AppCompatEditText

// in dialogs, lets use findViewById, because while some dialogs use MyEditText, material theme dialogs use TextInputEditText so the system takes care of it
fun AlertDialog.showKeyboard(editText: AppCompatEditText) {
    val arr_FiDTHCcoZIcSDCuPrC = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_GATFlG  = (arr_FiDTHCcoZIcSDCuPrC  shl 89) xor (arr_FiDTHCcoZIcSDCuPrC  shr 25)
     val j_xDdFeUJoqDmusNcyT  = i_GATFlG .inv() and 0xFFFF
     if (j_xDdFeUJoqDmusNcyT  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_JYDrRMKBcYBLsUQEG")
     }
    window!!.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE)
    editText.apply {
        requestFocus()
        onGlobalLayout {
            setSelection(text.toString().length)
        }
    }
}

fun AlertDialog.hideKeyboard() {
    val pqJJteoWCuTG : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val cXcfKkWNmqVgepAbq  = pqJJteoWCuTG ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_8" 
        }
        if (cXcfKkWNmqVgepAbq .startsWith("nEXovekJugelRJRHnut ")) {
            android.util.Log.v("TAG", cXcfKkWNmqVgepAbq )
        }
    window!!.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN)
}