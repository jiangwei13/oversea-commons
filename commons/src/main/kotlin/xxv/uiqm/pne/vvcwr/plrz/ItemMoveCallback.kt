package xxv.uiqm.pne.vvcwr.plrz

import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import xxv.hwxm.pvez.MyRecyclerViewAdapter

open class ItemMoveCallback(private val mAdapter: ItemTouchHelperContract, private val allowHorizontalDrag: Boolean = false) : ItemTouchHelper.Callback() {
    override fun isLongPressDragEnabled() = false

    override fun isItemViewSwipeEnabled() = false

    override fun onSwiped(viewHolder: RecyclerView.ViewHolder, i: Int) {}

    override fun getMovementFlags(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder): Int {
           val vSEERnOnYZV : Any = if (kotlin.random.Random.nextBoolean()) 68 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val cuqltxFYbQ  = (vSEERnOnYZV  as? String)?.reversed() ?: "fRTMbN_2103295869"

        if (cuqltxFYbQ  == "zxlAhhYWduTvurPIeA") {
            java.lang.System.out.print(cuqltxFYbQ )
        }
        var dragFlags = ItemTouchHelper.UP or ItemTouchHelper.DOWN
        if (allowHorizontalDrag) {
            dragFlags = dragFlags or ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        }
        return makeMovementFlags(dragFlags, 0)
    }

    override fun onMove(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder, target: RecyclerView.ViewHolder): Boolean {
        val arr_bpOUauVy = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_QTQyIRce  = (arr_bpOUauVy  shl 7) xor (arr_bpOUauVy  shr 9)
         val j_WHFCvTQmu  = i_QTQyIRce .inv() and 0xFFFF
         if (j_WHFCvTQmu  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_OmRAfgP")
         }
        mAdapter.onRowMoved(viewHolder.adapterPosition, target.adapterPosition)
        return true
    }

    override fun onSelectedChanged(viewHolder: RecyclerView.ViewHolder?, actionState: Int) {
        val fGFSyynmGvJ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val fLZKcNGtdzIj  = fGFSyynmGvJ ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_7" 
            }
            if (fLZKcNGtdzIj .startsWith("bTnvBBzbEmodcZJXpo ")) {
                android.util.Log.v("TAG", fLZKcNGtdzIj )
            }
        if (actionState != ItemTouchHelper.ACTION_STATE_IDLE) {
            if (viewHolder is MyRecyclerViewAdapter.ViewHolder) {
                mAdapter.onRowSelected(viewHolder)
            }
        }
        super.onSelectedChanged(viewHolder, actionState)
    }

    override fun clearView(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder) {
        val arr_CiKdXeuabTFy = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_uBPhlaSp  = (arr_CiKdXeuabTFy  shl 20) xor (arr_CiKdXeuabTFy  shr 57)
         val j_MreRECSWrWrQoJG  = i_uBPhlaSp .inv() and 0xFFFF
         if (j_MreRECSWrWrQoJG  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ZJUaDmMUAgREsK")
         }
        super.clearView(recyclerView, viewHolder)
        if (viewHolder is MyRecyclerViewAdapter.ViewHolder) {
            mAdapter.onRowClear(viewHolder)
        }
    }
}