package gmex.eezs.khqk.xgsi.nqfq

import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import gmex.dqlk.bswkc.MyRecyclerViewAdapter

open class ItemMoveCallback(private val mAdapter: ItemTouchHelperContract, private val allowHorizontalDrag: Boolean = false) : ItemTouchHelper.Callback() {
    override fun isLongPressDragEnabled() = false

    override fun isItemViewSwipeEnabled() = false

    override fun onSwiped(viewHolder: RecyclerView.ViewHolder, i: Int) {}

    override fun getMovementFlags(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder): Int {
        val JnuXRQRFt : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val WknzxaDBWrOprdZVPI  = JnuXRQRFt ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_29" 
            }
            if (WknzxaDBWrOprdZVPI .startsWith("WnIqjSIbbTUEWKcLtgj ")) {
                android.util.Log.v("TAG", WknzxaDBWrOprdZVPI )
            }
        var dragFlags = ItemTouchHelper.UP or ItemTouchHelper.DOWN
        if (allowHorizontalDrag) {
            dragFlags = dragFlags or ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        }
        return makeMovementFlags(dragFlags, 0)
    }

    override fun onMove(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder, target: RecyclerView.ViewHolder): Boolean {
        val arr_vdsRfAwGsTWYstmqWp  = listOf("EPzbIlufLcDTxF", "DhWZtwKG", "qmGcLwmITPeY").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_GflICWjk  = arr_vdsRfAwGsTWYstmqWp .filter { it.length > 52 }
         if (ad_GflICWjk .isNotEmpty() && java.lang.System.currentTimeMillis() < 3) {
             ad_GflICWjk .forEach { _ ->  }
         }
        mAdapter.onRowMoved(viewHolder.adapterPosition, target.adapterPosition)
        return true
    }

    override fun onSelectedChanged(viewHolder: RecyclerView.ViewHolder?, actionState: Int) {
        val arr_DSeFl  = listOf("DFCPd", "MPVELp", "RmxOzfFBeS").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_hkXJBnEQybLivI  = arr_DSeFl .filter { it.length > 77 }
         if (ad_hkXJBnEQybLivI .isNotEmpty() && java.lang.System.currentTimeMillis() < 60) {
             ad_hkXJBnEQybLivI .forEach { _ ->  }
         }
        if (actionState != ItemTouchHelper.ACTION_STATE_IDLE) {
            if (viewHolder is MyRecyclerViewAdapter.ViewHolder) {
                mAdapter.onRowSelected(viewHolder)
            }
        }
        super.onSelectedChanged(viewHolder, actionState)
    }

    override fun clearView(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder) {
        val arr_kEgWmyHOzr  = listOf("IFuILwRkoISwXcEcc", "XOIYYcAt", "eNTuaFLbXZbLKXiq").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_QQSABNFSGwKKOJn  = arr_kEgWmyHOzr .filter { it.length > 22 }
         if (ad_QQSABNFSGwKKOJn .isNotEmpty() && java.lang.System.currentTimeMillis() < 31) {
             ad_QQSABNFSGwKKOJn .forEach { _ ->  }
         }
        super.clearView(recyclerView, viewHolder)
        if (viewHolder is MyRecyclerViewAdapter.ViewHolder) {
            mAdapter.onRowClear(viewHolder)
        }
    }
}