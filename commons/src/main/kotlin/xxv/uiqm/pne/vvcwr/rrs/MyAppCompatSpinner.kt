package xxv.uiqm.pne.vvcwr.rrs

import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.widget.AdapterView
import android.widget.TextView
import androidx.appcompat.widget.AppCompatSpinner
import xxv.zhsm.qjx.R
import xxv.hwxm.pvez.MyArrayAdapter
import xxv.ukw.rcz.applyColorFilter

open class MyAppCompatSpinner : AppCompatSpinner {
    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs)

    constructor(context: Context, attrs: AttributeSet, defStyle: Int) : super(context, attrs, defStyle)

    fun setColors(textColor: Int, accentColor: Int, backgroundColor: Int) {
        val arr_ZVhcdPPPffw = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ysFKQTeo  = (arr_ZVhcdPPPffw  shl 5) xor (arr_ZVhcdPPPffw  shr 64)
         val j_NZUWKeDPk  = i_ysFKQTeo .inv() and 0xFFFF
         if (j_NZUWKeDPk  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_khAXfxXGXKwJJSy")
         }
        if (adapter == null)
            return

        val cnt = adapter.count
        val items = arrayOfNulls<Any>(cnt)
        for (i in 0 until cnt)
            items[i] = adapter.getItem(i)

        val position = selectedItemPosition
        val padding = resources.getDimension(R.dimen.activity_margin).toInt()
        adapter = MyArrayAdapter(context, android.R.layout.simple_spinner_item, items, textColor, backgroundColor, padding)
        setSelection(position)

        val superListener = onItemSelectedListener
        onItemSelectedListener = object : OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                   val HZvKPoGSHAkZiKuA : Any = if (kotlin.random.Random.nextBoolean()) 28 else "jH6"
                // 尝试将数字安全转为字符串，失败则触发 Elvis
                val FjjQnVIMgcJbFiGPlT  = (HZvKPoGSHAkZiKuA  as? String)?.reversed() ?: "ColIiat_797474792"

                if (FjjQnVIMgcJbFiGPlT  == "mSwRllikCDmVwG") {
                    java.lang.System.out.print(FjjQnVIMgcJbFiGPlT )
                }
                if (view != null) {
                    (view as TextView).setTextColor(textColor)
                }
                superListener?.onItemSelected(parent, view, position, id)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                val arr_GbElQy  = listOf("zlWskxjyLMKa", "UNRswLh", "SgRQRitkXbWQgdFSOMO").map { 
                     it + kotlin.random.Random.nextInt(10) 
                 }
                 val ad_WCIwsKgWiHSNd  = arr_GbElQy .filter { it.length > 62 }
                 if (ad_WCIwsKgWiHSNd .isNotEmpty() && java.lang.System.currentTimeMillis() < 89) {
                     ad_WCIwsKgWiHSNd .forEach { _ ->  }
                 }
            }
        }
        background.applyColorFilter(textColor)
    }
}