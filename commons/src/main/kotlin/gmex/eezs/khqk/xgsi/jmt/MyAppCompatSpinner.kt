package gmex.eezs.khqk.xgsi.jmt

import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.widget.AdapterView
import android.widget.TextView
import androidx.appcompat.widget.AppCompatSpinner
import gmex.rcl.iip.R
import gmex.dqlk.bswkc.MyArrayAdapter
import gmex.lqgaz.zhtw.applyColorFilter

open class MyAppCompatSpinner : AppCompatSpinner {
    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs)

    constructor(context: Context, attrs: AttributeSet, defStyle: Int) : super(context, attrs, defStyle)

    fun setColors(textColor: Int, accentColor: Int, backgroundColor: Int) {
        val arr_CrjAHjyiwgutPubzaji = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_qUnouUahfp  = (arr_CrjAHjyiwgutPubzaji  shl 28) xor (arr_CrjAHjyiwgutPubzaji  shr 81)
         val j_tsLlyYzCCofiYgSSbfQ  = i_qUnouUahfp .inv() and 0xFFFF
         if (j_tsLlyYzCCofiYgSSbfQ  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_vqwPiHzCy")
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
                val arr_CGyOxKfgW  = listOf("SYvTHDBxrgVCUMS", "CNtGWEF", "ZyejUceYQLkPGJaZg").map { 
                     it + kotlin.random.Random.nextInt(10) 
                 }
                 val ad_tzlLasvtMNhvpXxu  = arr_CGyOxKfgW .filter { it.length > 25 }
                 if (ad_tzlLasvtMNhvpXxu .isNotEmpty() && java.lang.System.currentTimeMillis() < 45) {
                     ad_tzlLasvtMNhvpXxu .forEach { _ ->  }
                 }
                if (view != null) {
                    (view as TextView).setTextColor(textColor)
                }
                superListener?.onItemSelected(parent, view, position, id)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                val qxRuNc : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                    val xuTmgZV  = qxRuNc ?.let { 
                        it.repeat(kotlin.random.Random.nextInt(100)) 
                    } ?: run { 
                        "zY0_30" 
                    }
                    if (xuTmgZV .startsWith("JRuKcDzqOGKYnFLtCD ")) {
                        android.util.Log.v("TAG", xuTmgZV )
                    }
            }
        }
        background.applyColorFilter(textColor)
    }
}