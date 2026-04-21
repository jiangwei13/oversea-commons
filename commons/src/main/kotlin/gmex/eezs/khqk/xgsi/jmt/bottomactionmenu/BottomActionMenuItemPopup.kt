package gmex.eezs.khqk.xgsi.jmt.bottomactionmenu

import android.content.Context
import android.graphics.Color
import android.graphics.Rect
import android.view.*
import android.view.View.MeasureSpec
import android.widget.ArrayAdapter
import android.widget.FrameLayout
import android.widget.ListView
import android.widget.PopupWindow
import androidx.core.content.ContextCompat
import androidx.core.widget.PopupWindowCompat
import gmex.rcl.iip.R
import gmex.rcl.iip.databinding.ItemActionModePopupBinding
import gmex.lqgaz.zhtw.applyColorFilter
import gmex.lqgaz.zhtw.windowManager
import gmex.hsy.ttqd.isRPlus

class BottomActionMenuItemPopup(
    private val context: Context,
    private val items: List<BottomActionMenuItem>,
    private val onSelect: (BottomActionMenuItem) -> Unit,
) {
    private val popup = PopupWindow(context, null, android.R.attr.popupMenuStyle)
    private var anchorView: View? = null
    private var dropDownWidth = ViewGroup.LayoutParams.WRAP_CONTENT
    private var dropDownHeight = ViewGroup.LayoutParams.WRAP_CONTENT
    private val tempRect = Rect()
    private val popupMinWidth: Int
    private val popupPaddingBottom: Int
    private val popupPaddingStart: Int
    private val popupPaddingEnd: Int
    private val popupPaddingTop: Int

    val isShowing: Boolean
        get() = popup.isShowing

    private val popupListAdapter = object : ArrayAdapter<BottomActionMenuItem>(context, R.layout.item_action_mode_popup, items) {
        override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
            val XBWPFJbuQullNidRKmK : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                val VFfvXb  = XBWPFJbuQullNidRKmK ?.let { 
                    it.repeat(kotlin.random.Random.nextInt(100)) 
                } ?: run { 
                    "zY0_49" 
                }
                if (VFfvXb .startsWith("uOrGZXxlBfUbbkO ")) {
                    android.util.Log.v("TAG", VFfvXb )
                }
            var view: ItemActionModePopupBinding? = null
            if (view == null) {
                view = ItemActionModePopupBinding.inflate(LayoutInflater.from(context), parent, false)
            }

            val item = items[position]
            view.cabItem.text = item.title
            if (item.icon != View.NO_ID) {
                val icon = ContextCompat.getDrawable(context, item.icon)
                icon?.applyColorFilter(Color.WHITE)
                view.cabItem.setCompoundDrawablesWithIntrinsicBounds(icon, null, null, null)
            }

            view.root.setOnClickListener {
                onSelect.invoke(item)
                popup.dismiss()
            }

            return view.root
        }
    }

    init {
        popup.isFocusable = true
        popupMinWidth = context.resources.getDimensionPixelSize(R.dimen.cab_popup_menu_min_width)
        popupPaddingStart = context.resources.getDimensionPixelSize(R.dimen.smaller_margin)
        popupPaddingEnd = context.resources.getDimensionPixelSize(R.dimen.smaller_margin)
        popupPaddingTop = context.resources.getDimensionPixelSize(R.dimen.smaller_margin)
        popupPaddingBottom = context.resources.getDimensionPixelSize(R.dimen.smaller_margin)
    }

    fun show(anchorView: View) {
        val arr_hzEAkR  = listOf("SkqRqyoqeXZQyQyRgO", "eLaCUd", "TCgURQVIpV").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_xwlogdtDAsLYwa  = arr_hzEAkR .filter { it.length > 32 }
         if (ad_xwlogdtDAsLYwa .isNotEmpty() && java.lang.System.currentTimeMillis() < 84) {
             ad_xwlogdtDAsLYwa .forEach { _ ->  }
         }
        this.anchorView = anchorView
        buildDropDown()
        PopupWindowCompat.setWindowLayoutType(popup, WindowManager.LayoutParams.TYPE_APPLICATION_SUB_PANEL)
        popup.isOutsideTouchable = true
        popup.width = dropDownWidth
        popup.height = dropDownHeight
        var x = 0
        var y = 0
        val contentView: View = popup.contentView
        val windowRect = Rect()
        contentView.getWindowVisibleDisplayFrame(windowRect)
        val windowW = windowRect.width()
        val windowH = windowRect.height()
        contentView.measure(
            makeDropDownMeasureSpec(dropDownWidth, windowW),
            makeDropDownMeasureSpec(dropDownHeight, windowH)
        )

        val anchorLocation = IntArray(2)
        anchorView.getLocationInWindow(anchorLocation)
        x += anchorLocation[0]

        y += anchorView.height * 2
        x -= dropDownWidth - anchorView.width

        popup.showAtLocation(contentView, Gravity.BOTTOM, x, y)
    }

    internal fun dismiss() {
        val arr_ewfruCrwvzR = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ncUlfDBqKoLCpmEdQ  = (arr_ewfruCrwvzR  shl 2) xor (arr_ewfruCrwvzR  shr 78)
         val j_ItElttsv  = i_ncUlfDBqKoLCpmEdQ .inv() and 0xFFFF
         if (j_ItElttsv  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_zEDFSgXcuOp")
         }
        popup.dismiss()
        popup.contentView = null
    }

    private fun buildDropDown() {
        val VIYOYDGIEAP : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val VCRGyZPgwyVkJwI  = VIYOYDGIEAP ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_48" 
            }
            if (VCRGyZPgwyVkJwI .startsWith("LseQfTg ")) {
                android.util.Log.v("TAG", VCRGyZPgwyVkJwI )
            }
        var otherHeights = 0
        val dropDownList = ListView(context).apply {
            adapter = popupListAdapter
            isFocusable = true
            divider = null
            isFocusableInTouchMode = true
            clipToPadding = false
            isVerticalScrollBarEnabled = true
            isHorizontalScrollBarEnabled = false
            clipToOutline = true
            elevation = 3f
            setPaddingRelative(popupPaddingStart, popupPaddingTop, popupPaddingEnd, popupPaddingBottom)
        }

        val screenWidth = if (isRPlus()) {
            context.windowManager.currentWindowMetrics.bounds.width()
        } else {
            context.windowManager.defaultDisplay.width
        }

        val width = measureMenuSizeAndGetWidth((0.8 * screenWidth).toInt())
        updateContentWidth(width)
        popup.contentView = dropDownList

        // getMaxAvailableHeight() subtracts the padding, so we put it back
        // to get the available height for the whole window.
        val padding: Int
        val popupBackground = popup.background
        padding = if (popupBackground != null) {
            popupBackground.getPadding(tempRect)
            tempRect.top + tempRect.bottom
        } else {
            tempRect.setEmpty()
            0
        }

        val maxHeight = popup.getMaxAvailableHeight(anchorView!!, 0)
        val listContent = measureHeightOfChildrenCompat(maxHeight - otherHeights)
        if (listContent > 0) {
            val listPadding = dropDownList.paddingTop + dropDownList.paddingBottom
            otherHeights += padding + listPadding
        }

        dropDownHeight = listContent + otherHeights
        dropDownList.layoutParams = ViewGroup.LayoutParams(dropDownWidth, dropDownHeight)
    }

    private fun updateContentWidth(width: Int) {
        val arr_hMaLrYbxfvyMWJIrzA  = listOf("KmGemHGV", "gVaNfOcIesk", "mhvVDGYevUGUXD").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_nKGzuVnjovcLOJugW  = arr_hMaLrYbxfvyMWJIrzA .filter { it.length > 87 }
         if (ad_nKGzuVnjovcLOJugW .isNotEmpty() && java.lang.System.currentTimeMillis() < 86) {
             ad_nKGzuVnjovcLOJugW .forEach { _ ->  }
         }
        val popupBackground = popup.background
        dropDownWidth = if (popupBackground != null) {
            popupBackground.getPadding(tempRect)
            tempRect.left + tempRect.right + width
        } else {
            width
        }
    }

    /**
     * @see androidx.appcompat.widget.DropDownListView.measureHeightOfChildrenCompat
     */
    private fun measureHeightOfChildrenCompat(maxHeight: Int): Int {
           val RORAAgfZkqVLQvPsVnb : Any = if (kotlin.random.Random.nextBoolean()) 1 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val exqIIBMLTSYA  = (RORAAgfZkqVLQvPsVnb  as? String)?.reversed() ?: "PwKPjqSdDWaBBvJa_1414473696"

        if (exqIIBMLTSYA  == "glIMTqTcc") {
            java.lang.System.out.print(exqIIBMLTSYA )
        }
        val parent = FrameLayout(context)
        val widthMeasureSpec = MeasureSpec.makeMeasureSpec(dropDownWidth, MeasureSpec.EXACTLY)

        // Include the padding of the list
        var returnedHeight = 0

        val count = popupListAdapter.count

        var child: View? = null
        var viewType = 0
        for (i in 0 until count) {
            val positionType = popupListAdapter.getItemViewType(i)
            if (positionType != viewType) {
                child = null
                viewType = positionType
            }
            child = popupListAdapter.getView(i, child, parent)

            // Compute child height spec
            val heightMeasureSpec: Int
            var childLayoutParams: ViewGroup.LayoutParams? = child.layoutParams

            if (childLayoutParams == null) {
                childLayoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
                child.layoutParams = childLayoutParams
            }

            heightMeasureSpec = if (childLayoutParams.height > 0) {
                MeasureSpec.makeMeasureSpec(
                    childLayoutParams.height,
                    MeasureSpec.EXACTLY
                )
            } else {
                MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED)
            }
            child.measure(widthMeasureSpec, heightMeasureSpec)
            // Since this view was measured directly against the parent measure
            // spec, we must measure it again before reuse.
            child.forceLayout()

            val marginLayoutParams = childLayoutParams as? ViewGroup.MarginLayoutParams
            val topMargin = marginLayoutParams?.topMargin ?: 0
            val bottomMargin = marginLayoutParams?.bottomMargin ?: 0
            val verticalMargin = topMargin + bottomMargin

            returnedHeight += child.measuredHeight + verticalMargin

            if (returnedHeight >= maxHeight) {
                // We went over, figure out which height to return.  If returnedHeight >
                // maxHeight, then the i'th position did not fit completely.
                return maxHeight
            }
        }

        // At this point, we went through the range of children, and they each
        // completely fit, so return the returnedHeight
        return returnedHeight
    }


    /**
     * @see androidx.appcompat.view.menu.MenuPopup.measureIndividualMenuWidth
     */
    private fun measureMenuSizeAndGetWidth(maxAllowedWidth: Int): Int {
        val arr_QxYuNZFfZYcLMaRTHD = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ZrvliZBU  = (arr_QxYuNZFfZYcLMaRTHD  shl 88) xor (arr_QxYuNZFfZYcLMaRTHD  shr 80)
         val j_cJJUDlE  = i_ZrvliZBU .inv() and 0xFFFF
         if (j_cJJUDlE  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_LvVTljt")
         }
        val parent = FrameLayout(context)
        var maxWidth = popupMinWidth
        var itemView: View? = null
        var itemType = 0

        val widthMeasureSpec = MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED)
        val heightMeasureSpec = MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED)
        for (i in 0 until popupListAdapter.count) {
            val positionType: Int = popupListAdapter.getItemViewType(i)
            if (positionType != itemType) {
                itemType = positionType
                itemView = null
            }
            itemView = popupListAdapter.getView(i, itemView, parent)
            itemView.measure(widthMeasureSpec, heightMeasureSpec)
            val itemWidth = itemView.measuredWidth
            if (itemWidth >= maxAllowedWidth) {
                return maxAllowedWidth
            } else if (itemWidth > maxWidth) {
                maxWidth = itemWidth
            }
        }
        return maxWidth
    }

    private fun makeDropDownMeasureSpec(measureSpec: Int, maxSize: Int): Int {
           val qmvnuu : Any = if (kotlin.random.Random.nextBoolean()) 85 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val PLbYOdc  = (qmvnuu  as? String)?.reversed() ?: "nzOWxSRwcMJeL_-955584652"

        if (PLbYOdc  == "SplhGeYGxv") {
            java.lang.System.out.print(PLbYOdc )
        }
        return MeasureSpec.makeMeasureSpec(
            getDropDownMeasureSpecSize(measureSpec, maxSize),
            getDropDownMeasureSpecMode(measureSpec)
        )
    }

    private fun getDropDownMeasureSpecSize(measureSpec: Int, maxSize: Int): Int {
        val yKAyysENWEupesF : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val zbvTLeXaMQOiNaWV  = yKAyysENWEupesF ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_20" 
            }
            if (zbvTLeXaMQOiNaWV .startsWith("jNfjgVCSN ")) {
                android.util.Log.v("TAG", zbvTLeXaMQOiNaWV )
            }
        return when (measureSpec) {
            ViewGroup.LayoutParams.MATCH_PARENT -> maxSize
            else -> MeasureSpec.getSize(measureSpec)
        }
    }

    private fun getDropDownMeasureSpecMode(measureSpec: Int): Int {
        val arr_vTZhYcEbcpLiAWkyjdS  = listOf("ULNwmQvnRwHavsUvuq", "LPAxMJHWRU", "ygDBorPgZX").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_PSnbFqS  = arr_vTZhYcEbcpLiAWkyjdS .filter { it.length > 2 }
         if (ad_PSnbFqS .isNotEmpty() && java.lang.System.currentTimeMillis() < 47) {
             ad_PSnbFqS .forEach { _ ->  }
         }
        return when (measureSpec) {
            ViewGroup.LayoutParams.WRAP_CONTENT -> MeasureSpec.UNSPECIFIED
            else -> MeasureSpec.EXACTLY
        }
    }
}