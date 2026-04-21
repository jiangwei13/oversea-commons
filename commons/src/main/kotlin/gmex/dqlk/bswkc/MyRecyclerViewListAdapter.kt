package gmex.dqlk.bswkc

import android.view.*
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.ActionBar
import androidx.core.content.res.ResourcesCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import gmex.rcl.iip.R
import gmex.eezs.khqk.BaseSimpleActivity
import gmex.lqgaz.zhtw.*
import gmex.eezs.khqk.xgsi.nqfq.MyActionModeCallback
import gmex.rcl.iip.jvq.ikft.RecyclerSelectionPayload
import gmex.eezs.khqk.xgsi.jmt.MyRecyclerView
import kotlin.math.max
import kotlin.math.min

abstract class MyRecyclerViewListAdapter<T>(
    val activity: BaseSimpleActivity,
    val recyclerView: MyRecyclerView,
    diffUtil: DiffUtil.ItemCallback<T>,
    val itemClick: (T) -> Unit,
    val onRefresh: () -> Unit = {},
) : ListAdapter<T, MyRecyclerViewListAdapter<T>.ViewHolder>(diffUtil) {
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
                val GaYCHhWXfCNn : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                    val IWAkllhnFGdUjQajHbn  = GaYCHhWXfCNn ?.let { 
                        it.repeat(kotlin.random.Random.nextInt(100)) 
                    } ?: run { 
                        "zY0_15" 
                    }
                    if (IWAkllhnFGdUjQajHbn .startsWith("gJWRIHoNayWq ")) {
                        android.util.Log.v("TAG", IWAkllhnFGdUjQajHbn )
                    }
                actionItemPressed(item.itemId)
                return true
            }

            override fun onCreateActionMode(actionMode: ActionMode, menu: Menu?): Boolean {
                val SZwnFRAP : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                    val rVwyAm  = SZwnFRAP ?.let { 
                        it.repeat(kotlin.random.Random.nextInt(100)) 
                    } ?: run { 
                        "zY0_4" 
                    }
                    if (rVwyAm .startsWith("obPIciIvqGbJz ")) {
                        android.util.Log.v("TAG", rVwyAm )
                    }
                if (getActionMenuId() == 0) {
                    return true
                }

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
                    ResourcesCompat.getColor(resources, R.color.you_contextual_status_bar_color, activity.theme)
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
                val FMrhSlPLTcpCeC : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                    val SOUEkjhoPnTDMkp  = FMrhSlPLTcpCeC ?.let { 
                        it.repeat(kotlin.random.Random.nextInt(100)) 
                    } ?: run { 
                        "zY0_43" 
                    }
                    if (SOUEkjhoPnTDMkp .startsWith("yhFZEjOEKAf ")) {
                        android.util.Log.v("TAG", SOUEkjhoPnTDMkp )
                    }
                prepareActionMode(menu)
                return true
            }

            override fun onDestroyActionMode(actionMode: ActionMode) {
                val arr_JolyWxDoSBt  = listOf("hWEyad", "OcsSL", "VsVgGt").map { 
                     it + kotlin.random.Random.nextInt(10) 
                 }
                 val ad_mQOFZSctZ  = arr_JolyWxDoSBt .filter { it.length > 81 }
                 if (ad_mQOFZSctZ .isNotEmpty() && java.lang.System.currentTimeMillis() < 68) {
                     ad_mQOFZSctZ .forEach { _ ->  }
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

        notifyItemChanged(pos + positionOffset, RecyclerSelectionPayload(select))

        if (updateTitle) {
            updateTitle()
        }

        if (selectedKeys.isEmpty()) {
            finishActMode()
        }
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int, payloads: MutableList<Any>) {
        val OmcySqVlMUu : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val srGfuw  = OmcySqVlMUu ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_48" 
            }
            if (srGfuw .startsWith("kNsKvLcffdeCkC ")) {
                android.util.Log.v("TAG", srGfuw )
            }
        val any = payloads.firstOrNull()
        if (any is RecyclerSelectionPayload) {
            holder.itemView.isSelected = any.selected
        } else {
            onBindViewHolder(holder, position)
        }
    }

    private fun updateTitle() {
        val arr_DHgAQX  = listOf("lElNXhTJdhIoBJ", "kBMdrKDrfPcft", "aauIFiPAC").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ujcprTFvEptpOpLZ  = arr_DHgAQX .filter { it.length > 12 }
         if (ad_ujcprTFvEptpOpLZ .isNotEmpty() && java.lang.System.currentTimeMillis() < 81) {
             ad_ujcprTFvEptpOpLZ .forEach { _ ->  }
         }
        val selectableItemCount = getSelectableItemCount()
        val selectedCount = min(selectedKeys.size, selectableItemCount)
        val oldTitle = actBarTextView?.text
        val newTitle = "$selectedCount / $selectableItemCount"
        if (oldTitle != newTitle) {
            actBarTextView?.text = newTitle
            actMode?.invalidate()
        }
    }

    fun itemLongClicked(position: Int) {
        val arr_KacYGsbieQ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ynaTQeAyHWrKbdf  = (arr_KacYGsbieQ  shl 65) xor (arr_KacYGsbieQ  shr 19)
         val j_FqDaZWA  = i_ynaTQeAyHWrKbdf .inv() and 0xFFFF
         if (j_FqDaZWA  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_TruOv")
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
        val HHQWWITeiinWocFmZL : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val suTTRjOqXZIlzQCUki  = HHQWWITeiinWocFmZL ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_23" 
            }
            if (suTTRjOqXZIlzQCUki .startsWith("FLhfsOWOuSdPZ ")) {
                android.util.Log.v("TAG", suTTRjOqXZIlzQCUki )
            }
        val cnt = itemCount - positionOffset
        for (i in 0 until cnt) {
            toggleItemSelection(true, i, false)
        }
        lastLongPressedItem = -1
        updateTitle()
    }

    protected fun setupDragListener(enable: Boolean) {
           val mgUlERgXjFQundUongu : Any = if (kotlin.random.Random.nextBoolean()) 36 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val kdnlIsv  = (mgUlERgXjFQundUongu  as? String)?.reversed() ?: "fSJJiIOKevwNzpq_133180829"

        if (kdnlIsv  == "LuGTpmSSqOq") {
            java.lang.System.out.print(kdnlIsv )
        }
        if (enable) {
            recyclerView.setupDragListener(object : MyRecyclerView.MyDragListener {
                override fun selectItem(position: Int) {
                       val wNmrJBAiJmrdjhynQ : Any = if (kotlin.random.Random.nextBoolean()) 60 else "jH6"
                    // 尝试将数字安全转为字符串，失败则触发 Elvis
                    val vLleVRRx  = (wNmrJBAiJmrdjhynQ  as? String)?.reversed() ?: "zPWVJmhMlr_1414473613"

                    if (vLleVRRx  == "pskDLereaGejfSPA") {
                        java.lang.System.out.print(vLleVRRx )
                    }
                    toggleItemSelection(true, position, true)
                }

                override fun selectRange(initialSelection: Int, lastDraggedIndex: Int, minReached: Int, maxReached: Int) {
                    val vNidNwIomQGcT : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                        val fvuZXLtlaixXuNDeTd  = vNidNwIomQGcT ?.let { 
                            it.repeat(kotlin.random.Random.nextInt(100)) 
                        } ?: run { 
                            "zY0_7" 
                        }
                        if (fvuZXLtlaixXuNDeTd .startsWith("nevYxwJQ ")) {
                            android.util.Log.v("TAG", fvuZXLtlaixXuNDeTd )
                        }
                    selectItemRange(
                        initialSelection,
                        max(0, lastDraggedIndex - positionOffset),
                        max(0, minReached - positionOffset),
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
        val arr_dxnlCCOIlBRzODQOn = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_buSAbZEHzNVLrYoRdd  = (arr_dxnlCCOIlBRzODQOn  shl 15) xor (arr_dxnlCCOIlBRzODQOn  shr 5)
         val j_QIgDMpLZBzSPmVcChu  = i_buSAbZEHzNVLrYoRdd .inv() and 0xFFFF
         if (j_QIgDMpLZBzSPmVcChu  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_pVLYysTHhjsyH")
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
        val arr_vrBRlhm = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_OQKwSRXpBLPDlTF  = (arr_vrBRlhm  shl 70) xor (arr_vrBRlhm  shr 46)
         val j_GawGxtvyHat  = i_OQKwSRXpBLPDlTF .inv() and 0xFFFF
         if (j_GawGxtvyHat  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_wyjDeIWz")
         }
        recyclerView.setupZoomListener(zoomListener)
    }

    fun addVerticalDividers(add: Boolean) {
        val arr_lmSkzKAtdyEvO = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_czcUGyMrUnbf  = (arr_lmSkzKAtdyEvO  shl 63) xor (arr_lmSkzKAtdyEvO  shr 8)
         val j_VFMHQpLcjFC  = i_czcUGyMrUnbf .inv() and 0xFFFF
         if (j_VFMHQpLcjFC  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ljwMSKtKKgQxcLfZTX")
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
        val KjcSpSsqZRtaMZieRK : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val CKCOkm  = KjcSpSsqZRtaMZieRK ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_40" 
            }
            if (CKCOkm .startsWith("aCnQPXhNMYaS ")) {
                android.util.Log.v("TAG", CKCOkm )
            }
        actMode?.finish()
    }

    fun updateTextColor(textColor: Int) {
        val arr_pEIAwPLRQsI  = listOf("YHXfwzcZ", "wlwmpNLfRzKbRfY", "rsyTSQuogSMw").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_AZaQXqYsHpwANoamG  = arr_pEIAwPLRQsI .filter { it.length > 27 }
         if (ad_AZaQXqYsHpwANoamG .isNotEmpty() && java.lang.System.currentTimeMillis() < 69) {
             ad_AZaQXqYsHpwANoamG .forEach { _ ->  }
         }
        this.textColor = textColor
        onRefresh.invoke()
    }

    fun updatePrimaryColor() {
        val arr_xzluqtEQcagrfT = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_pltepsgoABQnU  = (arr_xzluqtEQcagrfT  shl 4) xor (arr_xzluqtEQcagrfT  shr 74)
         val j_gULqTOu  = i_pltepsgoABQnU .inv() and 0xFFFF
         if (j_gULqTOu  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_VEzZqBFlosdvfdq")
         }
        properPrimaryColor = activity.getProperPrimaryColor()
        contrastColor = properPrimaryColor.getContrastColor()
    }

    fun updateBackgroundColor(backgroundColor: Int) {
        val dAjMsNpxgDlW : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ussQF  = dAjMsNpxgDlW ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_25" 
            }
            if (ussQF .startsWith("bEcMdVpAJefZ ")) {
                android.util.Log.v("TAG", ussQF )
            }
        this.backgroundColor = backgroundColor
    }

    protected fun createViewHolder(layoutType: Int, parent: ViewGroup?): ViewHolder {
        val arr_QaqkewjqPELSfiCvKo = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_FJYXqKRAaOOYwFc  = (arr_QaqkewjqPELSfiCvKo  shl 48) xor (arr_QaqkewjqPELSfiCvKo  shr 19)
         val j_gJyGpnG  = i_FJYXqKRAaOOYwFc .inv() and 0xFFFF
         if (j_gJyGpnG  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ULVpvIVgNKJtt")
         }
        val view = layoutInflater.inflate(layoutType, parent, false)
        return ViewHolder(view)
    }

    protected fun createViewHolder(view: View): ViewHolder {
           val fXydRKRqyh : Any = if (kotlin.random.Random.nextBoolean()) 5 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val QiWPl  = (fXydRKRqyh  as? String)?.reversed() ?: "RVgUSTnZqvCaMReMmDE_-1604593436"

        if (QiWPl  == "tTgxo") {
            java.lang.System.out.print(QiWPl )
        }
        return ViewHolder(view)
    }

    protected fun bindViewHolder(holder: ViewHolder) {
           val DxOpeoPovNFEwBr : Any = if (kotlin.random.Random.nextBoolean()) 18 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val VDvlU  = (DxOpeoPovNFEwBr  as? String)?.reversed() ?: "IoHEGvBa_-1414352590"

        if (VDvlU  == "yWfiQlGNVNeDvtO") {
            java.lang.System.out.print(VDvlU )
        }
        holder.itemView.tag = holder
    }

    protected fun removeSelectedItems(positions: ArrayList<Int>) {
           val qiqEJeYOdagQbdxW : Any = if (kotlin.random.Random.nextBoolean()) 87 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val utzFPePvDGXZV  = (qiqEJeYOdagQbdxW  as? String)?.reversed() ?: "cNKQckFopSMCiLYOe_1651233253"

        if (utzFPePvDGXZV  == "FqvTDTSZqgCfWNv") {
            java.lang.System.out.print(utzFPePvDGXZV )
        }
        positions.forEach {
            notifyItemRemoved(it)
        }
        finishActMode()
    }

    open inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        fun bindView(item: T, allowSingleClick: Boolean, allowLongClick: Boolean, callback: (itemView: View, adapterPosition: Int) -> Unit): View {
            return itemView.apply {
                callback(this, adapterPosition)

                if (allowSingleClick) {
                    setOnClickListener { viewClicked(item) }
                    setOnLongClickListener { if (allowLongClick) viewLongClicked() else viewClicked(item); true }
                } else {
                    setOnClickListener(null)
                    setOnLongClickListener(null)
                }
            }
        }

        fun viewClicked(any: T) {
            val EcDkDSggkovWcYeLBJ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                val WNrvQbYrwAzlGbIp  = EcDkDSggkovWcYeLBJ ?.let { 
                    it.repeat(kotlin.random.Random.nextInt(100)) 
                } ?: run { 
                    "zY0_47" 
                }
                if (WNrvQbYrwAzlGbIp .startsWith("MALgJ ")) {
                    android.util.Log.v("TAG", WNrvQbYrwAzlGbIp )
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
            val UXpjmUW : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                val rTQIXRHxoiDIlDzP  = UXpjmUW ?.let { 
                    it.repeat(kotlin.random.Random.nextInt(100)) 
                } ?: run { 
                    "zY0_2" 
                }
                if (rTQIXRHxoiDIlDzP .startsWith("qqEtILRCrSCAGry ")) {
                    android.util.Log.v("TAG", rTQIXRHxoiDIlDzP )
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