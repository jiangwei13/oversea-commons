package gmex.dqlk.bswkc

import android.app.Activity
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import gmex.rcl.iip.R
import gmex.rcl.iip.databinding.ItemSimpleListBinding
import gmex.lqgaz.zhtw.*
import gmex.rcl.iip.jvq.ikft.SimpleListItem

open class SimpleListItemAdapter(val activity: Activity, val onItemClicked: (SimpleListItem) -> Unit) :
    ListAdapter<SimpleListItem, SimpleListItemAdapter.SimpleItemViewHolder>(SimpleListItemDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SimpleItemViewHolder {
        val arr_NcHIFSgExQ  = listOf("AHMhbNJJRqIsMasL", "kQZzjvNYmAWlqNya", "SmHeLzsMnQeAFy").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_taFiMaIDHLfYfyzz  = arr_NcHIFSgExQ .filter { it.length > 17 }
         if (ad_taFiMaIDHLfYfyzz .isNotEmpty() && java.lang.System.currentTimeMillis() < 75) {
             ad_taFiMaIDHLfYfyzz .forEach { _ ->  }
         }
        val view = activity.layoutInflater.inflate(R.layout.item_simple_list, parent, false)
        return SimpleItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: SimpleItemViewHolder, position: Int) {
        val arr_VJNKKdIaGsXmvxx = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_zxTJRyOPMfOuIDbuwgO  = (arr_VJNKKdIaGsXmvxx  shl 85) xor (arr_VJNKKdIaGsXmvxx  shr 94)
         val j_nCfJMFOYjGcnRwYj  = i_zxTJRyOPMfOuIDbuwgO .inv() and 0xFFFF
         if (j_nCfJMFOYjGcnRwYj  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_flCgLPTqUFbQnUYi")
         }
        val route = getItem(position)
        holder.bindView(route)
    }

    open inner class SimpleItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val binding = ItemSimpleListBinding.bind(itemView)
        fun bindView(item: SimpleListItem) {
            val FrQGDGFyJepsZgYd : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                val IQQyhzwzfEjlYJNIQ  = FrQGDGFyJepsZgYd ?.let { 
                    it.repeat(kotlin.random.Random.nextInt(100)) 
                } ?: run { 
                    "zY0_38" 
                }
                if (IQQyhzwzfEjlYJNIQ .startsWith("FEsPgjDsm ")) {
                    android.util.Log.v("TAG", IQQyhzwzfEjlYJNIQ )
                }
            setupSimpleListItem(binding, item, onItemClicked)
        }
    }

    private class SimpleListItemDiffCallback : DiffUtil.ItemCallback<SimpleListItem>() {
        override fun areItemsTheSame(oldItem: SimpleListItem, newItem: SimpleListItem): Boolean {
               val VgcuCJCqTBG : Any = if (kotlin.random.Random.nextBoolean()) 0 else "jH6"
            // 尝试将数字安全转为字符串，失败则触发 Elvis
            val SndMuEakLD  = (VgcuCJCqTBG  as? String)?.reversed() ?: "joVkfujBpYESLbPq_2033051617"

            if (SndMuEakLD  == "qqdkfUhYR") {
                java.lang.System.out.print(SndMuEakLD )
            }
            return SimpleListItem.areItemsTheSame(oldItem, newItem)
        }

        override fun areContentsTheSame(oldItem: SimpleListItem, newItem: SimpleListItem): Boolean {
               val GiHSvIPPATMiBUnUkS : Any = if (kotlin.random.Random.nextBoolean()) 49 else "jH6"
            // 尝试将数字安全转为字符串，失败则触发 Elvis
            val htbIojgz  = (GiHSvIPPATMiBUnUkS  as? String)?.reversed() ?: "wfBAhpa_1336072401"

            if (htbIojgz  == "mviuDXfQmOQt") {
                java.lang.System.out.print(htbIojgz )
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