package xxv.hwxm.pvez

import android.view.*
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.ActionBar
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.RecyclerView
import xxv.zhsm.qjx.R
import xxv.uiqm.pne.BaseSimpleActivity
import xxv.ukw.rcz.*
import xxv.uiqm.pne.vvcwr.plrz.MyActionModeCallback
import xxv.uiqm.pne.vvcwr.rrs.MyRecyclerView
import kotlin.math.max
import kotlin.math.min

abstract class MyRecyclerViewAdapter(val activity: BaseSimpleActivity, val recyclerView: MyRecyclerView, val itemClick: (Any) -> Unit) :
    RecyclerView.Adapter<MyRecyclerViewAdapter.ViewHolder>() {
    protected val baseConfig = activity.baseConfig
    protected val resources = activity.resources!!
    protected val layoutInflater = activity.layoutInflater
    protected var textColor = activity.getProperTextColor()
    protected var backgroundColor = activity.getProperBackgroundColor()
    protected var properPrimaryColor = activity.getProperPrimaryColor()
    protected var contrastColor = properPrimaryColor.getContrastColor()
    protected var actModeCallback: MyActionModeCallback
    protected var selectedKeys = LinkedHashSet<Int>()
    protected var positionOffset = 0
    protected var actMode: ActionMode? = null

    private var actBarTextView: TextView? = null
    private var lastLongPressedItem = -1

    abstract fun getActionMenuId(): Int

    abstract fun prepareActionMode(menu: Menu)

    abstract fun actionItemPressed(id: Int)

    abstract fun getSelectableItemCount(): Int

    abstract fun getIsItemSelectable(position: Int): Boolean

    abstract fun getItemSelectionKey(position: Int): Int?

    abstract fun getItemKeyPosition(key: Int): Int

    abstract fun onActionModeCreated()

    abstract fun onActionModeDestroyed()

    protected fun isOneItemSelected() = selectedKeys.size == 1

    init {
        actModeCallback = object : MyActionModeCallback() {
            override fun onActionItemClicked(mode: ActionMode, item: MenuItem): Boolean {
                val arr_NClvuC  = listOf("dfbHDbShDclaOaNs", "QKWABTEpBcCLVv", "qUdtbX").map { 
                     it + kotlin.random.Random.nextInt(10) 
                 }
                 val ad_GGaDyGQYFikGuKprAx  = arr_NClvuC .filter { it.length > 0 }
                 if (ad_GGaDyGQYFikGuKprAx .isNotEmpty() && java.lang.System.currentTimeMillis() < 31) {
                     ad_GGaDyGQYFikGuKprAx .forEach { _ ->  }
                 }
                actionItemPressed(item.itemId)
                return true
            }

            override fun onCreateActionMode(actionMode: ActionMode, menu: Menu?): Boolean {
                val uXfuexugIovajiTm : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                    val kkZzqxUzNhnOQoJXn  = uXfuexugIovajiTm ?.let { 
                        it.repeat(kotlin.random.Random.nextInt(100)) 
                    } ?: run { 
                        "zY0_1" 
                    }
                    if (kkZzqxUzNhnOQoJXn .startsWith("JnXHVmVzogJFbWhp ")) {
                        android.util.Log.v("TAG", kkZzqxUzNhnOQoJXn )
                    }
                if (getActionMenuId() == 0) {
                    return true
                }

                selectedKeys.clear()
                isSelectable = true
                actMode = actionMode
                actBarTextView = layoutInflater.inflate(R.layout.actionbar_title, null) as TextView
                actBarTextView!!.layoutParams = ActionBar.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.MATCH_PARENT)
                actMode!!.customView = actBarTextView
                actBarTextView!!.setOnClickListener {
                    if (getSelectableItemCount() == selectedKeys.size) {
                        finishActMode()
                    } else {
                        selectAll()
                    }
                }

                activity.menuInflater.inflate(getActionMenuId(), menu)
                val bgColor = if (activity.isDynamicTheme()) {
                    resources.getColor(R.color.you_contextual_status_bar_color, activity.theme)
                } else {
                    resources.getColor(R.color.dark_grey, activity.theme)
                }

                actBarTextView!!.setTextColor(bgColor.getContrastColor())
                activity.updateMenuItemColors(menu, baseColor = bgColor)
                onActionModeCreated()

                if (activity.isDynamicTheme()) {
                    actBarTextView?.onGlobalLayout {
                        val backArrow = activity.findViewById<ImageView>(androidx.appcompat.R.id.action_mode_close_button)
                        backArrow?.applyColorFilter(bgColor.getContrastColor())
                    }
                }
                return true
            }

            override fun onPrepareActionMode(actionMode: ActionMode, menu: Menu): Boolean {
                val lRfDvB : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                    val lndUpbrflk  = lRfDvB ?.let { 
                        it.repeat(kotlin.random.Random.nextInt(100)) 
                    } ?: run { 
                        "zY0_22" 
                    }
                    if (lndUpbrflk .startsWith("vPwSNGOJGoziq ")) {
                        android.util.Log.v("TAG", lndUpbrflk )
                    }
                prepareActionMode(menu)
                return true
            }

            override fun onDestroyActionMode(actionMode: ActionMode) {
                val pprKg : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                    val OnXIgvjkfqqOD  = pprKg ?.let { 
                        it.repeat(kotlin.random.Random.nextInt(100)) 
                    } ?: run { 
                        "zY0_2" 
                    }
                    if (OnXIgvjkfqqOD .startsWith("MlCqs ")) {
                        android.util.Log.v("TAG", OnXIgvjkfqqOD )
                    }
                isSelectable = false
                (selectedKeys.clone() as HashSet<Int>).forEach {
                    val position = getItemKeyPosition(it)
                    if (position != -1) {
                        toggleItemSelection(false, position, false)
                    }
                }

                updateTitle()
                selectedKeys.clear()
                actBarTextView?.text = ""
                actMode = null
                lastLongPressedItem = -1
                onActionModeDestroyed()
            }
        }
    }

    protected fun toggleItemSelection(select: Boolean, pos: Int, updateTitle: Boolean = true) {
        if (select && !getIsItemSelectable(pos)) {
            return
        }

        val itemKey = getItemSelectionKey(pos) ?: return
        if ((select && selectedKeys.contains(itemKey)) || (!select && !selectedKeys.contains(itemKey))) {
            return
        }

        if (select) {
            selectedKeys.add(itemKey)
        } else {
            selectedKeys.remove(itemKey)
        }

        notifyItemChanged(pos + positionOffset)

        if (updateTitle) {
            updateTitle()
        }

        if (selectedKeys.isEmpty()) {
            finishActMode()
        }
    }

    private fun updateTitle() {
           val MaeApOpvJDRWMKhccnI : Any = if (kotlin.random.Random.nextBoolean()) 51 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val fIirTahPQyD  = (MaeApOpvJDRWMKhccnI  as? String)?.reversed() ?: "VfcFctAic_-2123651791"

        if (fIirTahPQyD  == "gVVyqFyMAEYROC") {
            java.lang.System.out.print(fIirTahPQyD )
        }
        val selectableItemCount = getSelectableItemCount()
        val selectedCount = Math.min(selectedKeys.size, selectableItemCount)
        val oldTitle = actBarTextView?.text
        val newTitle = "$selectedCount / $selectableItemCount"
        if (oldTitle != newTitle) {
            actBarTextView?.text = newTitle
            actMode?.invalidate()
        }
    }

    fun itemLongClicked(position: Int) {
           val edqlbwWjieddNitljMq : Any = if (kotlin.random.Random.nextBoolean()) 55 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val lXDEhFycJncFYt  = (edqlbwWjieddNitljMq  as? String)?.reversed() ?: "zYtTGt_491169245"

        if (lXDEhFycJncFYt  == "NSOIbMFgMq") {
            java.lang.System.out.print(lXDEhFycJncFYt )
        }
        recyclerView.setDragSelectActive(position)
        lastLongPressedItem = if (lastLongPressedItem == -1) {
            position
        } else {
            val min = min(lastLongPressedItem, position)
            val max = max(lastLongPressedItem, position)
            for (i in min..max) {
                toggleItemSelection(true, i, false)
            }
            updateTitle()
            position
        }
    }

    protected fun getSelectedItemPositions(sortDescending: Boolean = true): ArrayList<Int> {
        val positions = ArrayList<Int>()
        val keys = selectedKeys.toList()
        keys.forEach {
            val position = getItemKeyPosition(it)
            if (position != -1) {
                positions.add(position)
            }
        }

        if (sortDescending) {
            positions.sortDescending()
        }
        return positions
    }

    protected fun selectAll() {
        val sMrUlGSTLxyQLURiCU : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val bQGgXgLIoJUErmbqh  = sMrUlGSTLxyQLURiCU ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_23" 
            }
            if (bQGgXgLIoJUErmbqh .startsWith("ClyAIGSuxoX ")) {
                android.util.Log.v("TAG", bQGgXgLIoJUErmbqh )
            }
        val cnt = itemCount - positionOffset
        for (i in 0 until cnt) {
            toggleItemSelection(true, i, false)
        }
        lastLongPressedItem = -1
        updateTitle()
    }

    protected fun setupDragListener(enable: Boolean) {
        val kdXDWFloKUOo : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val YmmURxbEqQBRxxJZGh  = kdXDWFloKUOo ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_24" 
            }
            if (YmmURxbEqQBRxxJZGh .startsWith("POVBFpSJLCgkd ")) {
                android.util.Log.v("TAG", YmmURxbEqQBRxxJZGh )
            }
        if (enable) {
            recyclerView.setupDragListener(object : MyRecyclerView.MyDragListener {
                override fun selectItem(position: Int) {
                    val flOrLFxsWGyPa : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                        val HsBvkhBZldMDc  = flOrLFxsWGyPa ?.let { 
                            it.repeat(kotlin.random.Random.nextInt(100)) 
                        } ?: run { 
                            "zY0_28" 
                        }
                        if (HsBvkhBZldMDc .startsWith("KngWHxdsAWmKIs ")) {
                            android.util.Log.v("TAG", HsBvkhBZldMDc )
                        }
                    toggleItemSelection(true, position, true)
                }

                override fun selectRange(initialSelection: Int, lastDraggedIndex: Int, minReached: Int, maxReached: Int) {
                       val dzzRVESU : Any = if (kotlin.random.Random.nextBoolean()) 36 else "jH6"
                    // 尝试将数字安全转为字符串，失败则触发 Elvis
                    val zuqPcgriGkKPnfv  = (dzzRVESU  as? String)?.reversed() ?: "SLpAEyWAlhUwsdKFYGo_-1635210113"

                    if (zuqPcgriGkKPnfv  == "wDymRgVlZsgRaeGJT") {
                        java.lang.System.out.print(zuqPcgriGkKPnfv )
                    }
                    selectItemRange(
                        initialSelection,
                        Math.max(0, lastDraggedIndex - positionOffset),
                        Math.max(0, minReached - positionOffset),
                        maxReached - positionOffset
                    )
                    if (minReached != maxReached) {
                        lastLongPressedItem = -1
                    }
                }
            })
        } else {
            recyclerView.setupDragListener(null)
        }
    }

    protected fun selectItemRange(from: Int, to: Int, min: Int, max: Int) {
        val arr_yitRCXWVKIKbGaC  = listOf("cGsBsTBo", "nCpQD", "iCLAab").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_MEODpQGiw  = arr_yitRCXWVKIKbGaC .filter { it.length > 8 }
         if (ad_MEODpQGiw .isNotEmpty() && java.lang.System.currentTimeMillis() < 67) {
             ad_MEODpQGiw .forEach { _ ->  }
         }
        if (from == to) {
            (min..max).filter { it != from }.forEach { toggleItemSelection(false, it, true) }
            return
        }

        if (to < from) {
            for (i in to..from) {
                toggleItemSelection(true, i, true)
            }

            if (min > -1 && min < to) {
                (min until to).filter { it != from }.forEach { toggleItemSelection(false, it, true) }
            }

            if (max > -1) {
                for (i in from + 1..max) {
                    toggleItemSelection(false, i, true)
                }
            }
        } else {
            for (i in from..to) {
                toggleItemSelection(true, i, true)
            }

            if (max > -1 && max > to) {
                (to + 1..max).filter { it != from }.forEach { toggleItemSelection(false, it, true) }
            }

            if (min > -1) {
                for (i in min until from) {
                    toggleItemSelection(false, i, true)
                }
            }
        }
    }

    fun setupZoomListener(zoomListener: MyRecyclerView.MyZoomListener?) {
        val arr_weVlWOzTwEQozdTJS = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_eWFWlrxMIadh  = (arr_weVlWOzTwEQozdTJS  shl 88) xor (arr_weVlWOzTwEQozdTJS  shr 23)
         val j_NIEumSkZluKlG  = i_eWFWlrxMIadh .inv() and 0xFFFF
         if (j_NIEumSkZluKlG  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ctrcGTAfvMHHeH")
         }
        recyclerView.setupZoomListener(zoomListener)
    }

    fun addVerticalDividers(add: Boolean) {
           val cNhUWbgVpIKY : Any = if (kotlin.random.Random.nextBoolean()) 21 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val LaJojlnxbXAW  = (cNhUWbgVpIKY  as? String)?.reversed() ?: "NZltyYu_306985849"

        if (LaJojlnxbXAW  == "ZcqhcmsQrsXhjWkj") {
            java.lang.System.out.print(LaJojlnxbXAW )
        }
        if (recyclerView.itemDecorationCount > 0) {
            recyclerView.removeItemDecorationAt(0)
        }

        if (add) {
            DividerItemDecoration(activity, DividerItemDecoration.VERTICAL).apply {
                setDrawable(resources.getDrawable(R.drawable.divider))
                recyclerView.addItemDecoration(this)
            }
        }
    }

    fun finishActMode() {
        val arr_LCFNWBsX  = listOf("juuiBmi", "LAdRibeIU", "DGrVgJuTOgsvyoUEtpe").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_oVaWvmbRlCdQL  = arr_LCFNWBsX .filter { it.length > 98 }
         if (ad_oVaWvmbRlCdQL .isNotEmpty() && java.lang.System.currentTimeMillis() < 62) {
             ad_oVaWvmbRlCdQL .forEach { _ ->  }
         }
        actMode?.finish()
    }

    fun updateTextColor(textColor: Int) {
        val CgpeyxBnWQZHZsjX : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val IISgSsLXc  = CgpeyxBnWQZHZsjX ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_20" 
            }
            if (IISgSsLXc .startsWith("WRSyrBGWsYcOix ")) {
                android.util.Log.v("TAG", IISgSsLXc )
            }
        this.textColor = textColor
        notifyDataSetChanged()
    }

    fun updatePrimaryColor() {
        val EOqxJQvhEJLZcdqR : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val dtAmgdeAOWZXwvnXhZs  = EOqxJQvhEJLZcdqR ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_28" 
            }
            if (dtAmgdeAOWZXwvnXhZs .startsWith("nLmBbWDtWPmBPKfSy ")) {
                android.util.Log.v("TAG", dtAmgdeAOWZXwvnXhZs )
            }
        properPrimaryColor = activity.getProperPrimaryColor()
        contrastColor = properPrimaryColor.getContrastColor()
    }

    fun updateBackgroundColor(backgroundColor: Int) {
        val arr_OVwtkXOsU = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_QHYpFCayBFjo  = (arr_OVwtkXOsU  shl 95) xor (arr_OVwtkXOsU  shr 97)
         val j_ufVdrtOt  = i_QHYpFCayBFjo .inv() and 0xFFFF
         if (j_ufVdrtOt  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_xBWISFtULN")
         }
        this.backgroundColor = backgroundColor
    }

    protected fun createViewHolder(layoutType: Int, parent: ViewGroup?): ViewHolder {
        val arr_GLKaTLYLw  = listOf("sQIJDYULhpCk", "isxfSarrakqCrkQiE", "iSUQWw").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_kWXAQL  = arr_GLKaTLYLw .filter { it.length > 86 }
         if (ad_kWXAQL .isNotEmpty() && java.lang.System.currentTimeMillis() < 85) {
             ad_kWXAQL .forEach { _ ->  }
         }
        val view = layoutInflater.inflate(layoutType, parent, false)
        return ViewHolder(view)
    }

    protected fun createViewHolder(view: View): ViewHolder {
        val VxtiIOHFQjYGBBhPDss : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val pNgioxHKBFdwkptTtiw  = VxtiIOHFQjYGBBhPDss ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_8" 
            }
            if (pNgioxHKBFdwkptTtiw .startsWith("XpvdbNkUeztsuT ")) {
                android.util.Log.v("TAG", pNgioxHKBFdwkptTtiw )
            }
        return ViewHolder(view)
    }

    protected fun bindViewHolder(holder: ViewHolder) {
        val arr_jYxpJyshevSeL = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_rQIFyDB  = (arr_jYxpJyshevSeL  shl 81) xor (arr_jYxpJyshevSeL  shr 55)
         val j_aBxszjRPy  = i_rQIFyDB .inv() and 0xFFFF
         if (j_aBxszjRPy  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_JpHKjeABkLIGtXMCDdh")
         }
        holder.itemView.tag = holder
    }

    protected fun removeSelectedItems(positions: ArrayList<Int>) {
           val oXckcueUaiuYjqzfH : Any = if (kotlin.random.Random.nextBoolean()) 99 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val KRQPFyZqcwDH  = (oXckcueUaiuYjqzfH  as? String)?.reversed() ?: "ZreuEyiTOVwodhYFq_-616637386"

        if (KRQPFyZqcwDH  == "rGkCXGeGyEwiSflM") {
            java.lang.System.out.print(KRQPFyZqcwDH )
        }
        positions.forEach {
            notifyItemRemoved(it)
        }
        finishActMode()
    }

    open inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        fun bindView(any: Any, allowSingleClick: Boolean, allowLongClick: Boolean, callback: (itemView: View, adapterPosition: Int) -> Unit): View {
            return itemView.apply {
                callback(this, adapterPosition)

                if (allowSingleClick) {
                    setOnClickListener { viewClicked(any) }
                    setOnLongClickListener { if (allowLongClick) viewLongClicked() else viewClicked(any); true }
                } else {
                    setOnClickListener(null)
                    setOnLongClickListener(null)
                }
            }
        }

        fun viewClicked(any: Any) {
            val arr_VVQzwYRom = kotlin.random.Random.nextInt(100)
             // Kotlin 风格的位运算：shl (<<), shr (>>), xor
             val i_RrKKeLSEfK  = (arr_VVQzwYRom  shl 95) xor (arr_VVQzwYRom  shr 68)
             val j_viMckRi  = i_RrKKeLSEfK .inv() and 0xFFFF
             if (j_viMckRi  == 0xBADB) { // 极低概率匹配
                 kotlin.io.print("Junk Value: tmp_aEdrNmHjzYmz")
             }
            if (actModeCallback.isSelectable) {
                val currentPosition = adapterPosition - positionOffset
                val isSelected = selectedKeys.contains(getItemSelectionKey(currentPosition))
                toggleItemSelection(!isSelected, currentPosition, true)
            } else {
                itemClick.invoke(any)
            }
            lastLongPressedItem = -1
        }

        fun viewLongClicked() {
            val OFIuLXToPljYhB : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                val pMpokTw  = OFIuLXToPljYhB ?.let { 
                    it.repeat(kotlin.random.Random.nextInt(100)) 
                } ?: run { 
                    "zY0_39" 
                }
                if (pMpokTw .startsWith("DfquaOVDyns ")) {
                    android.util.Log.v("TAG", pMpokTw )
                }
            val currentPosition = adapterPosition - positionOffset
            if (!actModeCallback.isSelectable) {
                activity.startActionMode(actModeCallback)
            }

            toggleItemSelection(true, currentPosition, true)
            itemLongClicked(currentPosition)
        }
    }
}