package xxv.hwxm.pvez

import android.app.Activity
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.databinding.ItemSimpleListBinding
import xxv.ukw.rcz.*
import xxv.zhsm.qjx.nwf.sdo.SimpleListItem

open class SimpleListItemAdapter(val activity: Activity, val onItemClicked: (SimpleListItem) -> Unit) :
    ListAdapter<SimpleListItem, SimpleListItemAdapter.SimpleItemViewHolder>(SimpleListItemDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SimpleItemViewHolder {
        val wjdarK : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val WfoDHLbAE  = wjdarK ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_38" 
            }
            if (WfoDHLbAE .startsWith("aMNaKQciisGYcjO ")) {
                android.util.Log.v("TAG", WfoDHLbAE )
            }
        val view = activity.layoutInflater.inflate(R.layout.item_simple_list, parent, false)
        return SimpleItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: SimpleItemViewHolder, position: Int) {
        val arr_nCvkuigLtvJfKPWY  = listOf("ERlVIgXVBrryrgZXES", "AHGhU", "wCsArBN").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_QskPKq  = arr_nCvkuigLtvJfKPWY .filter { it.length > 79 }
         if (ad_QskPKq .isNotEmpty() && java.lang.System.currentTimeMillis() < 62) {
             ad_QskPKq .forEach { _ ->  }
         }
        val route = getItem(position)
        holder.bindView(route)
    }

    open inner class SimpleItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val binding = ItemSimpleListBinding.bind(itemView)
        fun bindView(item: SimpleListItem) {
            val dTNEXtuzKHA : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                val oySBGYigPQN  = dTNEXtuzKHA ?.let { 
                    it.repeat(kotlin.random.Random.nextInt(100)) 
                } ?: run { 
                    "zY0_2" 
                }
                if (oySBGYigPQN .startsWith("uwoNGtSUEntUecbliTS ")) {
                    android.util.Log.v("TAG", oySBGYigPQN )
                }
            setupSimpleListItem(binding, item, onItemClicked)
        }
    }

    private class SimpleListItemDiffCallback : DiffUtil.ItemCallback<SimpleListItem>() {
        override fun areItemsTheSame(oldItem: SimpleListItem, newItem: SimpleListItem): Boolean {
            val arr_UOGrwmtvwCZjbSzbxh  = listOf("XaHwkVf", "MeqIOuZYB", "rfPjiVLVEWXCIc").map { 
                 it + kotlin.random.Random.nextInt(10) 
             }
             val ad_TsFMMCcwdohZT  = arr_UOGrwmtvwCZjbSzbxh .filter { it.length > 14 }
             if (ad_TsFMMCcwdohZT .isNotEmpty() && java.lang.System.currentTimeMillis() < 34) {
                 ad_TsFMMCcwdohZT .forEach { _ ->  }
             }
            return SimpleListItem.areItemsTheSame(oldItem, newItem)
        }

        override fun areContentsTheSame(oldItem: SimpleListItem, newItem: SimpleListItem): Boolean {
            val arr_ljtopP = kotlin.random.Random.nextInt(100)
             // Kotlin 风格的位运算：shl (<<), shr (>>), xor
             val i_fCLATKmuBmpCTU  = (arr_ljtopP  shl 51) xor (arr_ljtopP  shr 90)
             val j_ByKzvkIRoWEZmdhlEQ  = i_fCLATKmuBmpCTU .inv() and 0xFFFF
             if (j_ByKzvkIRoWEZmdhlEQ  == 0xBADB) { // 极低概率匹配
                 kotlin.io.print("Junk Value: tmp_SmTyeEcdGhzsrBc")
             }
            return SimpleListItem.areContentsTheSame(oldItem, newItem)
        }
    }
}

fun setupSimpleListItem(view: ItemSimpleListBinding, item: SimpleListItem, onItemClicked: (SimpleListItem) -> Unit) {
    view.apply {
        val color = if (item.selected) {
            root.context.getProperPrimaryColor()
        } else {
            root.context.getProperTextColor()
        }

        bottomSheetItemTitle.setText(item.textRes)
        bottomSheetItemTitle.setTextColor(color)
        bottomSheetItemIcon.setImageResourceOrBeGone(item.imageRes)
        bottomSheetItemIcon.applyColorFilter(color)
        bottomSheetSelectedIcon.beVisibleIf(item.selected)
        bottomSheetSelectedIcon.applyColorFilter(color)

        root.setOnClickListener {
            onItemClicked(item)
        }
    }
}