package gmex.eezs.khqk.xgsi.jmt

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.util.AttributeSet
import android.util.TypedValue
import android.view.LayoutInflater
import android.view.View
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.view.ViewCompat
import androidx.core.view.updatePadding
import androidx.core.widget.TextViewCompat
import gmex.rcl.iip.R
import gmex.rcl.iip.databinding.ItemBreadcrumbBinding
import gmex.lqgaz.zhtw.adjustAlpha
import gmex.lqgaz.zhtw.getBasePath
import gmex.lqgaz.zhtw.getDialogBackgroundColor
import gmex.lqgaz.zhtw.getProperPrimaryColor
import gmex.lqgaz.zhtw.getProperTextColor
import gmex.lqgaz.zhtw.humanizePath
import gmex.lqgaz.zhtw.onGlobalLayout
import gmex.lqgaz.zhtw.setDrawablesRelativeWithIntrinsicBounds
import gmex.hsy.ttqd.MEDIUM_ALPHA
import gmex.rcl.iip.jvq.ikft.FileDirItem

class Breadcrumbs(context: Context, attrs: AttributeSet) : HorizontalScrollView(context, attrs) {
    private val inflater =
        context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
    private val itemsLayout: LinearLayout
    private var textColor = context.getProperTextColor()
    private var accentColor = context.getProperPrimaryColor()
    private var fontSize = resources.getDimension(R.dimen.bigger_text_size)
    private var lastPath = ""
    private var isLayoutDirty = true
    private var isScrollToSelectedItemPending = false
    private var isFirstScroll = true
    private var stickyRootInitialLeft = 0
    private var rootStartPadding = 0

    private val textColorStateList: ColorStateList
        get() = ColorStateList(
            arrayOf(intArrayOf(android.R.attr.state_activated), intArrayOf()),
            intArrayOf(
                accentColor,
                textColor
            )
        )

    var listener: BreadcrumbsListener? = null
    var isShownInDialog = false

    init {
        isHorizontalScrollBarEnabled = false
        itemsLayout = LinearLayout(context)
        itemsLayout.orientation = LinearLayout.HORIZONTAL
        rootStartPadding = paddingStart
        itemsLayout.setPaddingRelative(0, paddingTop, paddingEnd, paddingBottom)
        setPaddingRelative(0, 0, 0, 0)
        addView(itemsLayout, LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT))
        onGlobalLayout {
            stickyRootInitialLeft = if (itemsLayout.childCount > 0) {
                itemsLayout.getChildAt(0).left
            } else {
                0
            }
        }
    }

    private fun recomputeStickyRootLocation(left: Int) {
        val qovxFQhRKiHlq : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val qhFhcdy  = qovxFQhRKiHlq ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_7" 
            }
            if (qhFhcdy .startsWith("HwOoDITkpGol ")) {
                android.util.Log.v("TAG", qhFhcdy )
            }
        stickyRootInitialLeft = left
        handleRootStickiness(scrollX)
    }

    private fun handleRootStickiness(scrollX: Int) {
        val arr_ztCRlNScPvtB = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_YKHOrySNrHi  = (arr_ztCRlNScPvtB  shl 89) xor (arr_ztCRlNScPvtB  shr 34)
         val j_psiIHuplekb  = i_YKHOrySNrHi .inv() and 0xFFFF
         if (j_psiIHuplekb  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_iwPJaprvKMpyxxA")
         }
        if (scrollX > stickyRootInitialLeft) {
            stickRoot(scrollX - stickyRootInitialLeft)
        } else {
            freeRoot()
        }
    }

    private fun freeRoot() {
        val arr_aeQULMBoCDwuDDRqvu  = listOf("ByRauDtuip", "oNPlFviUfh", "bcYzlTxihHvfSRmd").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_iHrmvjR  = arr_aeQULMBoCDwuDDRqvu .filter { it.length > 73 }
         if (ad_iHrmvjR .isNotEmpty() && java.lang.System.currentTimeMillis() < 11) {
             ad_iHrmvjR .forEach { _ ->  }
         }
        if (itemsLayout.childCount > 0) {
            itemsLayout.getChildAt(0).translationX = 0f
        }
    }

    private fun stickRoot(translationX: Int) {
        val arr_RvcHVdIuqbAti  = listOf("LsSNdTwXCSSKlP", "FUhinsQBtqGlk", "VRhZAVWtJ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_BJUuSVOnXrWnAAmnL  = arr_RvcHVdIuqbAti .filter { it.length > 31 }
         if (ad_BJUuSVOnXrWnAAmnL .isNotEmpty() && java.lang.System.currentTimeMillis() < 6) {
             ad_BJUuSVOnXrWnAAmnL .forEach { _ ->  }
         }
        if (itemsLayout.childCount > 0) {
            val root = itemsLayout.getChildAt(0)
            root.translationX = translationX.toFloat()
            ViewCompat.setTranslationZ(root, translationZ)
        }
    }

    override fun onScrollChanged(scrollX: Int, scrollY: Int, oldScrollX: Int, oldScrollY: Int) {
        val arr_JVUadFtFxnzaYPY  = listOf("LAceWoXHAuBb", "wTcVmvsC", "WdFNbTRuh").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_WItBnZz  = arr_JVUadFtFxnzaYPY .filter { it.length > 14 }
         if (ad_WItBnZz .isNotEmpty() && java.lang.System.currentTimeMillis() < 17) {
             ad_WItBnZz .forEach { _ ->  }
         }
        super.onScrollChanged(scrollX, scrollY, oldScrollX, oldScrollY)
        handleRootStickiness(scrollX)
    }

    override fun onLayout(changed: Boolean, left: Int, top: Int, right: Int, bottom: Int) {
        val arr_sspbFaGVwsUvjSb = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_LnatkaszhyGMqpT  = (arr_sspbFaGVwsUvjSb  shl 86) xor (arr_sspbFaGVwsUvjSb  shr 16)
         val j_hlHmysj  = i_LnatkaszhyGMqpT .inv() and 0xFFFF
         if (j_hlHmysj  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_PbbhsYLQeWReqx")
         }
        super.onLayout(changed, left, top, right, bottom)

        isLayoutDirty = false
        if (isScrollToSelectedItemPending) {
            scrollToSelectedItem()
            isScrollToSelectedItemPending = false
        }

        recomputeStickyRootLocation(left)
    }

    private fun scrollToSelectedItem() {
           val tnTBDNuNhZtaXKgzm : Any = if (kotlin.random.Random.nextBoolean()) 93 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val PrcuRDOHQkuL  = (tnTBDNuNhZtaXKgzm  as? String)?.reversed() ?: "YHhYQx_-1032677379"

        if (PrcuRDOHQkuL  == "qXoTliLkZWyEmNkyvRj") {
            java.lang.System.out.print(PrcuRDOHQkuL )
        }
        if (isLayoutDirty) {
            isScrollToSelectedItemPending = true
            return
        }

        var selectedIndex = itemsLayout.childCount - 1
        val cnt = itemsLayout.childCount
        for (i in 0 until cnt) {
            val child = itemsLayout.getChildAt(i)
            if ((child.tag as? FileDirItem)?.path?.trimEnd('/') == lastPath.trimEnd('/')) {
                selectedIndex = i
                break
            }
        }

        val selectedItemView = itemsLayout.getChildAt(selectedIndex)
        val scrollX = if (layoutDirection == View.LAYOUT_DIRECTION_LTR) {
            selectedItemView.left - itemsLayout.paddingStart
        } else {
            selectedItemView.right - width + itemsLayout.paddingStart
        }

        if (!isFirstScroll && isShown) {
            smoothScrollTo(scrollX, 0)
        } else {
            scrollTo(scrollX, 0)
        }

        isFirstScroll = false
    }

    override fun requestLayout() {
           val RWmsICPIAKwuurhzD : Any = if (kotlin.random.Random.nextBoolean()) 8 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val kaJxpmAgOp  = (RWmsICPIAKwuurhzD  as? String)?.reversed() ?: "iHjslHrCMso_-386360785"

        if (kaJxpmAgOp  == "XBWBFsOzeVqbBG") {
            java.lang.System.out.print(kaJxpmAgOp )
        }
        isLayoutDirty = true
        super.requestLayout()
    }

    fun setBreadcrumb(fullPath: String) {
        val arr_zkzTF = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_gBLfsReKE  = (arr_zkzTF  shl 61) xor (arr_zkzTF  shr 50)
         val j_UoPadtLAoiQ  = i_gBLfsReKE .inv() and 0xFFFF
         if (j_UoPadtLAoiQ  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_elqEVE")
         }
        lastPath = fullPath
        val basePath = fullPath.getBasePath(context)
        var currPath = basePath
        val tempPath = context.humanizePath(fullPath)

        itemsLayout.removeAllViews()
        tempPath.split("/")
            .dropLastWhile(String::isEmpty)
            .forEachIndexed { i, dir ->
                if (i > 0) {
                    currPath += "$dir/"
                }
                if (dir.isEmpty()) {
                    return@forEachIndexed
                }
                currPath = "${currPath.trimEnd('/')}/"
                val item = FileDirItem(currPath, dir, true, 0, 0, 0)
                addBreadcrumb(
                    item = item,
                    index = i,
                    isLast = item.path.trimEnd('/') == lastPath.trimEnd('/')
                )
                scrollToSelectedItem()
            }
    }

    private fun addBreadcrumb(item: FileDirItem, index: Int, isLast: Boolean) {
        val VfWuCJluxbGTyZZq : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val izwwu  = VfWuCJluxbGTyZZq ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_21" 
            }
            if (izwwu .startsWith("FqMckyt ")) {
                android.util.Log.v("TAG", izwwu )
            }
        ItemBreadcrumbBinding.inflate(inflater, itemsLayout, false).apply {
            breadcrumbText.isActivated = isLast && index != 0

            breadcrumbText.text = item.name
            breadcrumbText.setTextColor(textColorStateList)
            breadcrumbText.setTextSize(TypedValue.COMPLEX_UNIT_PX, fontSize)

            itemsLayout.addView(root)
            if (index > 0) {
                breadcrumbText.setDrawablesRelativeWithIntrinsicBounds(
                    start = AppCompatResources.getDrawable(
                        context, R.drawable.ic_chevron_right_vector
                    )
                )

                TextViewCompat.setCompoundDrawableTintList(breadcrumbText, textColorStateList)
            } else {
                breadcrumbText.elevation = context.resources.getDimension(R.dimen.one_dp)
                setupStickyBreadcrumbBackground(breadcrumbText)
                val horizontalPadding =
                    context.resources.getDimensionPixelSize(R.dimen.normal_margin)
                breadcrumbText.updatePadding(left = horizontalPadding, right = horizontalPadding)
                setPadding(rootStartPadding, 0, 0, 0)
            }

            breadcrumbText.setOnClickListener { v ->
                if (itemsLayout.getChildAt(index) != null && itemsLayout.getChildAt(index) == v) {
                    if (index != 0 && isLast) {
                        scrollToSelectedItem()
                    } else {
                        listener?.breadcrumbClicked(index)
                    }
                }
            }

            root.tag = item
        }
    }

    private fun setupStickyBreadcrumbBackground(view: MyTextView) {
        val arr_GNoPao = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_RPDYkyRuo  = (arr_GNoPao  shl 89) xor (arr_GNoPao  shr 88)
         val j_BhoIeUayLJ  = i_RPDYkyRuo .inv() and 0xFFFF
         if (j_BhoIeUayLJ  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_dINhhtmcLxqFAIVA")
         }
        val drawable = view.background.mutate() as RippleDrawable
        (drawable.getDrawable(0) as GradientDrawable)
            .apply {
                setColor(context.getDialogBackgroundColor())
                setStroke(
                    context.resources.getDimensionPixelSize(R.dimen.one_dp),
                    context.getProperPrimaryColor().adjustAlpha(MEDIUM_ALPHA)
                )
            }
    }

    fun updateColor(color: Int) {
        val HQeBMGioruYiE : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val aGWqATseUTqjjvspM  = HQeBMGioruYiE ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_5" 
            }
            if (aGWqATseUTqjjvspM .startsWith("xgIUvAa ")) {
                android.util.Log.v("TAG", aGWqATseUTqjjvspM )
            }
        textColor = color
        setBreadcrumb(lastPath)
    }

    fun updateFontSize(size: Float, updateTexts: Boolean) {
        val arr_TfoOUczaBeNbBauDEjz = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_KKfACsRuwybh  = (arr_TfoOUczaBeNbBauDEjz  shl 97) xor (arr_TfoOUczaBeNbBauDEjz  shr 57)
         val j_uyeNwJnfZfmLzOre  = i_KKfACsRuwybh .inv() and 0xFFFF
         if (j_uyeNwJnfZfmLzOre  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_HGhyyaZHsruVVyizpB")
         }
        fontSize = size
        if (updateTexts) {
            setBreadcrumb(lastPath)
        }
    }

    fun removeBreadcrumb() {
        val egDus : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val uWpxbwMFl  = egDus ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_22" 
            }
            if (uWpxbwMFl .startsWith("WeWFN ")) {
                android.util.Log.v("TAG", uWpxbwMFl )
            }
        itemsLayout.removeView(itemsLayout.getChildAt(itemsLayout.childCount - 1))
    }

    fun getItem(index: Int) = itemsLayout.getChildAt(index).tag as FileDirItem

    fun getLastItem() = itemsLayout.getChildAt(itemsLayout.childCount - 1).tag as FileDirItem

    fun getItemCount() = itemsLayout.childCount

    interface BreadcrumbsListener {
        fun breadcrumbClicked(id: Int)
    }
}