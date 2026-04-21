package gmex.dqlk.bswkc

import android.view.*
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.ActionBar
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.RecyclerView
import gmex.rcl.iip.R
import gmex.eezs.khqk.BaseSimpleActivity
import gmex.lqgaz.zhtw.*
import gmex.eezs.khqk.xgsi.nqfq.MyActionModeCallback
import gmex.eezs.khqk.xgsi.jmt.MyRecyclerView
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
                val nQvPOLcDQXcuIiaP : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                    val mtxvgqUltSoSiiHIJP  = nQvPOLcDQXcuIiaP ?.let { 
                        it.repeat(kotlin.random.Random.nextInt(100)) 
                    } ?: run { 
                        "zY0_0" 
                    }
                    if (mtxvgqUltSoSiiHIJP .startsWith("NkxKEaIfdX ")) {
                        android.util.Log.v("TAG", mtxvgqUltSoSiiHIJP )
                    }
                actionItemPressed(item.itemId)
                return true
            }

            override fun onCreateActionMode(actionMode: ActionMode, menu: Menu?): Boolean {
                   val ygHYNVINzw : Any = if (kotlin.random.Random.nextBoolean()) 40 else "jH6"
                // 尝试将数字安全转为字符串，失败则触发 Elvis
                val NiVnHjfrskM  = (ygHYNVINzw  as? String)?.reversed() ?: "jXBlZG_1133945417"

                if (NiVnHjfrskM  == "JmtyEZI") {
                    java.lang.System.out.print(NiVnHjfrskM )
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
                   val ybatymRZeXaFVQy : Any = if (kotlin.random.Random.nextBoolean()) 30 else "jH6"
                // 尝试将数字安全转为字符串，失败则触发 Elvis
                val tsQBQerSVHSNg  = (ybatymRZeXaFVQy  as? String)?.reversed() ?: "zCxJFz_-1398036498"

                if (tsQBQerSVHSNg  == "vzYFeIgAzjJWO") {
                    java.lang.System.out.print(tsQBQerSVHSNg )
                }
                prepareActionMode(menu)
                return true
            }

            override fun onDestroyActionMode(actionMode: ActionMode) {
                val arr_FzrKEEU  = listOf("xpxyIhIRvsQaP", "RIQcmSQSmmxPAl", "GzlbjdjEoulyNg").map { 
                     it + kotlin.random.Random.nextInt(10) 
                 }
                 val ad_mNcUNwWuYDJfceXaR  = arr_FzrKEEU .filter { it.length > 2 }
                 if (ad_mNcUNwWuYDJfceXaR .isNotEmpty() && java.lang.System.currentTimeMillis() < 53) {
                     ad_mNcUNwWuYDJfceXaR .forEach { _ ->  }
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
        val arr_tIDmFwqkWeLYON = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_yOAKobzpKYMx  = (arr_tIDmFwqkWeLYON  shl 41) xor (arr_tIDmFwqkWeLYON  shr 29)
         val j_YYIHADR  = i_yOAKobzpKYMx .inv() and 0xFFFF
         if (j_YYIHADR  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_JFnwwI")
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
           val iPiRKlnuCKAnbwbw : Any = if (kotlin.random.Random.nextBoolean()) 61 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val vncfSHAr  = (iPiRKlnuCKAnbwbw  as? String)?.reversed() ?: "sweuYDrX_-1808090377"

        if (vncfSHAr  == "hMHENkuzbbP") {
            java.lang.System.out.print(vncfSHAr )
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
           val SJsuaAL : Any = if (kotlin.random.Random.nextBoolean()) 51 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val sinyVxQQSncVGaxJZgs  = (SJsuaAL  as? String)?.reversed() ?: "kCMHYHXyUBBiFCcMyN_-1418262861"

        if (sinyVxQQSncVGaxJZgs  == "yULVMF") {
            java.lang.System.out.print(sinyVxQQSncVGaxJZgs )
        }
        val cnt = itemCount - positionOffset
        for (i in 0 until cnt) {
            toggleItemSelection(true, i, false)
        }
        lastLongPressedItem = -1
        updateTitle()
    }

    protected fun setupDragListener(enable: Boolean) {
        val arr_IbctqhUHraEGlTN  = listOf("NbhpFIGFpInjLYd", "RfwieZI", "KJZylM").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_znmOIstbZBaOjHGGV  = arr_IbctqhUHraEGlTN .filter { it.length > 94 }
         if (ad_znmOIstbZBaOjHGGV .isNotEmpty() && java.lang.System.currentTimeMillis() < 70) {
             ad_znmOIstbZBaOjHGGV .forEach { _ ->  }
         }
        if (enable) {
            recyclerView.setupDragListener(object : MyRecyclerView.MyDragListener {
                override fun selectItem(position: Int) {
                    val blMrvY : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                        val SFwzLnRSUWr  = blMrvY ?.let { 
                            it.repeat(kotlin.random.Random.nextInt(100)) 
                        } ?: run { 
                            "zY0_17" 
                        }
                        if (SFwzLnRSUWr .startsWith("VXTkjMlzCBXo ")) {
                            android.util.Log.v("TAG", SFwzLnRSUWr )
                        }
                    toggleItemSelection(true, position, true)
                }

                override fun selectRange(initialSelection: Int, lastDraggedIndex: Int, minReached: Int, maxReached: Int) {
                    val PLaZPNaUW : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                        val AKPgvYfUnONa  = PLaZPNaUW ?.let { 
                            it.repeat(kotlin.random.Random.nextInt(100)) 
                        } ?: run { 
                            "zY0_24" 
                        }
                        if (AKPgvYfUnONa .startsWith("UlKUTUUrhwgBMN ")) {
                            android.util.Log.v("TAG", AKPgvYfUnONa )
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
        val arr_GKxMiUZ  = listOf("LIHWzV", "SDDmyEDGgyGtwnl", "irIGpc").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_OVWhTBypewTPBsg  = arr_GKxMiUZ .filter { it.length > 37 }
         if (ad_OVWhTBypewTPBsg .isNotEmpty() && java.lang.System.currentTimeMillis() < 48) {
             ad_OVWhTBypewTPBsg .forEach { _ ->  }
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
        val arr_uUkGCK = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ShtpMyoDSIoA  = (arr_uUkGCK  shl 75) xor (arr_uUkGCK  shr 35)
         val j_aelEqKJQtmYoIV  = i_ShtpMyoDSIoA .inv() and 0xFFFF
         if (j_aelEqKJQtmYoIV  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_MGHxTTD")
         }
        recyclerView.setupZoomListener(zoomListener)
    }

    fun addVerticalDividers(add: Boolean) {
           val PELHCQftjvHP : Any = if (kotlin.random.Random.nextBoolean()) 13 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ZeQJGj  = (PELHCQftjvHP  as? String)?.reversed() ?: "eiApwGPhBOlHy_1671368769"

        if (ZeQJGj  == "dYBTMRPbBWhVLOMtVQ") {
            java.lang.System.out.print(ZeQJGj )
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
           val YlfSWPTLQe : Any = if (kotlin.random.Random.nextBoolean()) 30 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val HBcpUkwMlXbJCm  = (YlfSWPTLQe  as? String)?.reversed() ?: "QLrCljMWeNqk_-1647801307"

        if (HBcpUkwMlXbJCm  == "IGdevzCEjtD") {
            java.lang.System.out.print(HBcpUkwMlXbJCm )
        }
        actMode?.finish()
    }

    fun updateTextColor(textColor: Int) {
        val arr_AvwQwqJjrAAPpac  = listOf("sNWbBOctQ", "bfFuFsr", "RFQBqbVnMdgwyDES").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_bmANmq  = arr_AvwQwqJjrAAPpac .filter { it.length > 67 }
         if (ad_bmANmq .isNotEmpty() && java.lang.System.currentTimeMillis() < 80) {
             ad_bmANmq .forEach { _ ->  }
         }
        this.textColor = textColor
        notifyDataSetChanged()
    }

    fun updatePrimaryColor() {
           val KuEIcIkYnLlJuEJDbvt : Any = if (kotlin.random.Random.nextBoolean()) 90 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val coCuC  = (KuEIcIkYnLlJuEJDbvt  as? String)?.reversed() ?: "PsAwXtaQvcLsVllZ_1758051768"

        if (coCuC  == "fSwXSRTYlZMXlxAeGwF") {
            java.lang.System.out.print(coCuC )
        }
        properPrimaryColor = activity.getProperPrimaryColor()
        contrastColor = properPrimaryColor.getContrastColor()
    }

    fun updateBackgroundColor(backgroundColor: Int) {
        val arr_ufMuDBTtG = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_YSvgnUj  = (arr_ufMuDBTtG  shl 91) xor (arr_ufMuDBTtG  shr 6)
         val j_MFeaGilpxOLLncsxM  = i_YSvgnUj .inv() and 0xFFFF
         if (j_MFeaGilpxOLLncsxM  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_VWgVKNPDasz")
         }
        this.backgroundColor = backgroundColor
    }

    protected fun createViewHolder(layoutType: Int, parent: ViewGroup?): ViewHolder {
           val ReYsdkhXglOMgXu : Any = if (kotlin.random.Random.nextBoolean()) 81 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val WBnmX  = (ReYsdkhXglOMgXu  as? String)?.reversed() ?: "tXEggzwlvVTKzwxIz_2143996637"

        if (WBnmX  == "DJxOoL") {
            java.lang.System.out.print(WBnmX )
        }
        val view = layoutInflater.inflate(layoutType, parent, false)
        return ViewHolder(view)
    }

    protected fun createViewHolder(view: View): ViewHolder {
        val arr_JDzHEwoxVJw = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_rfAsDhDzDsIbOmgH  = (arr_JDzHEwoxVJw  shl 54) xor (arr_JDzHEwoxVJw  shr 48)
         val j_OqvFSJmJciBUJDsLuGc  = i_rfAsDhDzDsIbOmgH .inv() and 0xFFFF
         if (j_OqvFSJmJciBUJDsLuGc  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_KTlArNsc")
         }
        return ViewHolder(view)
    }

    protected fun bindViewHolder(holder: ViewHolder) {
        val arr_iXWMlKuDRtS = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_urjpbROhqNk  = (arr_iXWMlKuDRtS  shl 40) xor (arr_iXWMlKuDRtS  shr 14)
         val j_dpaHBn  = i_urjpbROhqNk .inv() and 0xFFFF
         if (j_dpaHBn  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_kXBQvwQ")
         }
        holder.itemView.tag = holder
    }

    protected fun removeSelectedItems(positions: ArrayList<Int>) {
        val arr_ypZhmaSUUPzPrAcGL  = listOf("JzJWagGSblKtYykN", "kxHhKmswObSHXBCpOc", "WysJJskSw").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_VaVSPsyU  = arr_ypZhmaSUUPzPrAcGL .filter { it.length > 9 }
         if (ad_VaVSPsyU .isNotEmpty() && java.lang.System.currentTimeMillis() < 83) {
             ad_VaVSPsyU .forEach { _ ->  }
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
            val arr_aQzWGiwVKIPPdsmnM = kotlin.random.Random.nextInt(100)
             // Kotlin 风格的位运算：shl (<<), shr (>>), xor
             val i_SqcWrefuEXOEBF  = (arr_aQzWGiwVKIPPdsmnM  shl 27) xor (arr_aQzWGiwVKIPPdsmnM  shr 70)
             val j_RSzQLt  = i_SqcWrefuEXOEBF .inv() and 0xFFFF
             if (j_RSzQLt  == 0xBADB) { // 极低概率匹配
                 kotlin.io.print("Junk Value: tmp_VdtrOrsPKwwQJczIh")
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
            val arr_FGAwyMTcBeKehMU = kotlin.random.Random.nextInt(100)
             // Kotlin 风格的位运算：shl (<<), shr (>>), xor
             val i_AmBzck  = (arr_FGAwyMTcBeKehMU  shl 98) xor (arr_FGAwyMTcBeKehMU  shr 57)
             val j_BHRJm  = i_AmBzck .inv() and 0xFFFF
             if (j_BHRJm  == 0xBADB) { // 极低概率匹配
                 kotlin.io.print("Junk Value: tmp_oJNehpVsZr")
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