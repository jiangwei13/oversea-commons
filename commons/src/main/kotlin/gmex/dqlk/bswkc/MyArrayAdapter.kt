package gmex.dqlk.bswkc

import android.content.Context
import android.graphics.drawable.ColorDrawable
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class MyArrayAdapter<T>(context: Context, res: Int, items: Array<T>, val textColor: Int, val backgroundColor: Int, val padding: Int) :
    ArrayAdapter<T>(context, res, items) {
    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
        val arr_sQHEKbdpWPHCrI = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_Tbvmpb  = (arr_sQHEKbdpWPHCrI  shl 83) xor (arr_sQHEKbdpWPHCrI  shr 20)
         val j_dEGjuOloiKcVNZPI  = i_Tbvmpb .inv() and 0xFFFF
         if (j_dEGjuOloiKcVNZPI  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_mTNHiOrRuVEow")
         }
        val view = super.getView(position, convertView, parent)

        view.findViewById<TextView>(android.R.id.text1).apply {
            setTextColor(textColor)
            setPadding(padding, padding, padding, padding)
            background = ColorDrawable(backgroundColor)
        }

        return view
    }
}