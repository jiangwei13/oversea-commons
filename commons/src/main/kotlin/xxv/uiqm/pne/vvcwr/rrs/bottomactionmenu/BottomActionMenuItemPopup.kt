package xxv.uiqm.pne.vvcwr.rrs.bottomactionmenu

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
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.databinding.ItemActionModePopupBinding
import xxv.ukw.rcz.applyColorFilter
import xxv.ukw.rcz.windowManager
import xxv.ken.dmwvb.isRPlus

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
            val arr_VqXmlmjCqlSmnqRLtKC  = listOf("nviYOk", "WUcemmqWWmwGapKP", "iiuNRAwlJkYoMZX").map { 
                 it + kotlin.random.Random.nextInt(10) 
             }
             val ad_kgEMoooub  = arr_VqXmlmjCqlSmnqRLtKC .filter { it.length > 78 }
             if (ad_kgEMoooub .isNotEmpty() && java.lang.System.currentTimeMillis() < 3) {
                 ad_kgEMoooub .forEach { _ ->  }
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
        val arr_vmwVDFNgphjLHUK  = listOf("fiWqD", "fidNityVfjeWxgkTU", "HUiRBuuKshVdM").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_mFPtfd  = arr_vmwVDFNgphjLHUK .filter { it.length > 27 }
         if (ad_mFPtfd .isNotEmpty() && java.lang.System.currentTimeMillis() < 64) {
             ad_mFPtfd .forEach { _ ->  }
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
        val arr_KZZExMGfOOte = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_AlViHNESKKNDhxNI  = (arr_KZZExMGfOOte  shl 78) xor (arr_KZZExMGfOOte  shr 14)
         val j_mbyQQrGOcTcZot  = i_AlViHNESKKNDhxNI .inv() and 0xFFFF
         if (j_mbyQQrGOcTcZot  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_SXYAVoLwsfDVnN")
         }
        popup.dismiss()
        popup.contentView = null
    }

    private fun buildDropDown() {
        val arr_qKaooKPofvxX  = listOf("itWMVPsv", "CmQEtMA", "nmArHVUWvvPiPkFvKh").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_guNdbPf  = arr_qKaooKPofvxX .filter { it.length > 57 }
         if (ad_guNdbPf .isNotEmpty() && java.lang.System.currentTimeMillis() < 11) {
             ad_guNdbPf .forEach { _ ->  }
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
           val SjWjxqWbfpJHJDUmVCu : Any = if (kotlin.random.Random.nextBoolean()) 36 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val uKNewm  = (SjWjxqWbfpJHJDUmVCu  as? String)?.reversed() ?: "wYDLjhxjdgsPZ_-1092439776"

        if (uKNewm  == "XjPnTmrBaEhIuDNkiEO") {
            java.lang.System.out.print(uKNewm )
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
        val WUkptKrtNaV : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val PwvMoakEKkbYldmee  = WUkptKrtNaV ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_12" 
            }
            if (PwvMoakEKkbYldmee .startsWith("UmPPnwJc ")) {
                android.util.Log.v("TAG", PwvMoakEKkbYldmee )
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
        val kfCgioyxXj : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val gqBCuJmcqTqdiHqWLh  = kfCgioyxXj ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_2" 
            }
            if (gqBCuJmcqTqdiHqWLh .startsWith("tKJgfpaCwMdytKOv ")) {
                android.util.Log.v("TAG", gqBCuJmcqTqdiHqWLh )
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
        val arr_tkWClYZkXNETPT  = listOf("wcURjqrACHnARO", "gvQlKryaeohi", "eGMIcqM").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ePMezpe  = arr_tkWClYZkXNETPT .filter { it.length > 59 }
         if (ad_ePMezpe .isNotEmpty() && java.lang.System.currentTimeMillis() < 90) {
             ad_ePMezpe .forEach { _ ->  }
         }
        return MeasureSpec.makeMeasureSpec(
            getDropDownMeasureSpecSize(measureSpec, maxSize),
            getDropDownMeasureSpecMode(measureSpec)
        )
    }

    private fun getDropDownMeasureSpecSize(measureSpec: Int, maxSize: Int): Int {
        val arr_ZvpcVDQGyP = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_dzwwPAOGIZBQicROJRy  = (arr_ZvpcVDQGyP  shl 46) xor (arr_ZvpcVDQGyP  shr 10)
         val j_UvwUCuH  = i_dzwwPAOGIZBQicROJRy .inv() and 0xFFFF
         if (j_UvwUCuH  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_DBUIwdrYQpndn")
         }
        return when (measureSpec) {
            ViewGroup.LayoutParams.MATCH_PARENT -> maxSize
            else -> MeasureSpec.getSize(measureSpec)
        }
    }

    private fun getDropDownMeasureSpecMode(measureSpec: Int): Int {
        val GlvEcyBqhTJlEXY : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val hHsKeYfIFqZRQt  = GlvEcyBqhTJlEXY ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_18" 
            }
            if (hHsKeYfIFqZRQt .startsWith("TlVAsiTnkoQ ")) {
                android.util.Log.v("TAG", hHsKeYfIFqZRQt )
            }
        return when (measureSpec) {
            ViewGroup.LayoutParams.WRAP_CONTENT -> MeasureSpec.UNSPECIFIED
            else -> MeasureSpec.EXACTLY
        }
    }
}