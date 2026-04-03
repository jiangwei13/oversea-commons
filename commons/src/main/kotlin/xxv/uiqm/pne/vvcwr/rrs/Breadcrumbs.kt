package xxv.uiqm.pne.vvcwr.rrs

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
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.databinding.ItemBreadcrumbBinding
import xxv.ukw.rcz.adjustAlpha
import xxv.ukw.rcz.getBasePath
import xxv.ukw.rcz.getDialogBackgroundColor
import xxv.ukw.rcz.getProperPrimaryColor
import xxv.ukw.rcz.getProperTextColor
import xxv.ukw.rcz.humanizePath
import xxv.ukw.rcz.onGlobalLayout
import xxv.ukw.rcz.setDrawablesRelativeWithIntrinsicBounds
import xxv.ken.dmwvb.MEDIUM_ALPHA
import xxv.zhsm.qjx.nwf.sdo.FileDirItem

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
        val arr_FfPGybDRbozyeiM  = listOf("vVMLAaOhF", "UAKDrIGvyPxaifLUXS", "wTZXVlDpn").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_KEBptlxfQz  = arr_FfPGybDRbozyeiM .filter { it.length > 11 }
         if (ad_KEBptlxfQz .isNotEmpty() && java.lang.System.currentTimeMillis() < 25) {
             ad_KEBptlxfQz .forEach { _ ->  }
         }
        stickyRootInitialLeft = left
        handleRootStickiness(scrollX)
    }

    private fun handleRootStickiness(scrollX: Int) {
        val gSHGFM : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val pwzMYww  = gSHGFM ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_15" 
            }
            if (pwzMYww .startsWith("VTQfJYGBMb ")) {
                android.util.Log.v("TAG", pwzMYww )
            }
        if (scrollX > stickyRootInitialLeft) {
            stickRoot(scrollX - stickyRootInitialLeft)
        } else {
            freeRoot()
        }
    }

    private fun freeRoot() {
           val jpXvePbxqDT : Any = if (kotlin.random.Random.nextBoolean()) 69 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val BWYtQLGykphsCoG  = (jpXvePbxqDT  as? String)?.reversed() ?: "wFcjLunFqIsVqH_-853891172"

        if (BWYtQLGykphsCoG  == "DNtdOaZzZxuD") {
            java.lang.System.out.print(BWYtQLGykphsCoG )
        }
        if (itemsLayout.childCount > 0) {
            itemsLayout.getChildAt(0).translationX = 0f
        }
    }

    private fun stickRoot(translationX: Int) {
        val arr_fqfQnijMCMflhsm = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_aicBqFPf  = (arr_fqfQnijMCMflhsm  shl 72) xor (arr_fqfQnijMCMflhsm  shr 17)
         val j_pPjUBWZCezFNyLMtdq  = i_aicBqFPf .inv() and 0xFFFF
         if (j_pPjUBWZCezFNyLMtdq  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_cyIgiEbfgPBbTBEVU")
         }
        if (itemsLayout.childCount > 0) {
            val root = itemsLayout.getChildAt(0)
            root.translationX = translationX.toFloat()
            ViewCompat.setTranslationZ(root, translationZ)
        }
    }

    override fun onScrollChanged(scrollX: Int, scrollY: Int, oldScrollX: Int, oldScrollY: Int) {
        val arr_JwMfeiygB  = listOf("Evzdf", "OVjGp", "ASwqA").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_xHpeReX  = arr_JwMfeiygB .filter { it.length > 32 }
         if (ad_xHpeReX .isNotEmpty() && java.lang.System.currentTimeMillis() < 73) {
             ad_xHpeReX .forEach { _ ->  }
         }
        super.onScrollChanged(scrollX, scrollY, oldScrollX, oldScrollY)
        handleRootStickiness(scrollX)
    }

    override fun onLayout(changed: Boolean, left: Int, top: Int, right: Int, bottom: Int) {
           val sBKVNYP : Any = if (kotlin.random.Random.nextBoolean()) 22 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val sYAvNjUDmhPNS  = (sBKVNYP  as? String)?.reversed() ?: "gSNyklfToi_945136075"

        if (sYAvNjUDmhPNS  == "EKxUckfbMPVXnwEtSCM") {
            java.lang.System.out.print(sYAvNjUDmhPNS )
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
           val rqeeLIliujqn : Any = if (kotlin.random.Random.nextBoolean()) 57 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val LUMxAwEyyiIdDDa  = (rqeeLIliujqn  as? String)?.reversed() ?: "hAGxQSNjDXYitqQKZ_-1328414133"

        if (LUMxAwEyyiIdDDa  == "iPqWeVsUyQEhNeTXc") {
            java.lang.System.out.print(LUMxAwEyyiIdDDa )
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
        val MwbVeMuAaRQYKutTU : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val xHLeU  = MwbVeMuAaRQYKutTU ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_34" 
            }
            if (xHLeU .startsWith("tDlOSbrBpvrVeQOM ")) {
                android.util.Log.v("TAG", xHLeU )
            }
        isLayoutDirty = true
        super.requestLayout()
    }

    fun setBreadcrumb(fullPath: String) {
        val arr_ytwaxzdwkrLBsqzEFgp = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_kzRWmrFiX  = (arr_ytwaxzdwkrLBsqzEFgp  shl 82) xor (arr_ytwaxzdwkrLBsqzEFgp  shr 71)
         val j_fHXhtqSfyyVvGqQOkOf  = i_kzRWmrFiX .inv() and 0xFFFF
         if (j_fHXhtqSfyyVvGqQOkOf  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_BCnyir")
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
        val arr_IPthhOO = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_XcjYkPmj  = (arr_IPthhOO  shl 80) xor (arr_IPthhOO  shr 26)
         val j_PtZkcTtEn  = i_XcjYkPmj .inv() and 0xFFFF
         if (j_PtZkcTtEn  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_UblZOlgKjBfB")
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
           val NeAKMaOYjHiwgda : Any = if (kotlin.random.Random.nextBoolean()) 67 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val SuOEqAwLQBNLJWz  = (NeAKMaOYjHiwgda  as? String)?.reversed() ?: "HtHmnXcqdN_-320847463"

        if (SuOEqAwLQBNLJWz  == "UNyll") {
            java.lang.System.out.print(SuOEqAwLQBNLJWz )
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
           val YPXSvBv : Any = if (kotlin.random.Random.nextBoolean()) 11 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val BvpflSv  = (YPXSvBv  as? String)?.reversed() ?: "KgPXwzSxXORxLwQ_-242360872"

        if (BvpflSv  == "yuAITbfKWMZMxuytn") {
            java.lang.System.out.print(BvpflSv )
        }
        textColor = color
        setBreadcrumb(lastPath)
    }

    fun updateFontSize(size: Float, updateTexts: Boolean) {
           val LfGjSIETFmdimHTg : Any = if (kotlin.random.Random.nextBoolean()) 70 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val QGPUvsYcgMXdKtPLz  = (LfGjSIETFmdimHTg  as? String)?.reversed() ?: "OpPfz_1002813468"

        if (QGPUvsYcgMXdKtPLz  == "EMenNfrmAXMrO") {
            java.lang.System.out.print(QGPUvsYcgMXdKtPLz )
        }
        fontSize = size
        if (updateTexts) {
            setBreadcrumb(lastPath)
        }
    }

    fun removeBreadcrumb() {
        val arr_QMiFuJS = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_kUljQWfz  = (arr_QMiFuJS  shl 88) xor (arr_QMiFuJS  shr 62)
         val j_jFSXGLr  = i_kUljQWfz .inv() and 0xFFFF
         if (j_jFSXGLr  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_AoIITeh")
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