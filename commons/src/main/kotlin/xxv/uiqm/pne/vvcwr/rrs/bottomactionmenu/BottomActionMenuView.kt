package xxv.uiqm.pne.vvcwr.rrs.bottomactionmenu

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.TimeInterpolator
import android.content.Context
import android.graphics.Color
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.ViewPropertyAnimator
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.annotation.IdRes
import com.google.android.material.animation.AnimationUtils
import xxv.zhsm.qjx.R
import xxv.ukw.rcz.applyColorFilter
import xxv.ukw.rcz.beVisibleIf
import xxv.ukw.rcz.toast
import xxv.ukw.rcz.windowManager
import xxv.ken.dmwvb.isRPlus

class BottomActionMenuView : LinearLayout {
    companion object {
        private const val ENTER_ANIMATION_DURATION = 225
        private const val EXIT_ANIMATION_DURATION = 175
    }

    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs)

    constructor(context: Context, attrs: AttributeSet, defStyle: Int) : super(context, attrs, defStyle)

    private val inflater = LayoutInflater.from(context)
    private val itemsLookup = LinkedHashMap<Int, BottomActionMenuItem>()
    private val items: List<BottomActionMenuItem>
        get() = itemsLookup.values.toList().sortedWith(compareByDescending<BottomActionMenuItem> {
            it.showAsAction
        }.thenBy {
            it.icon != View.NO_ID
        }).filter { it.isVisible }

    private var currentAnimator: ViewPropertyAnimator? = null
    private var callback: BottomActionMenuCallback? = null
    private var itemPopup: BottomActionMenuItemPopup? = null

    init {
        orientation = HORIZONTAL
        elevation = 2f
    }

    fun setCallback(listener: BottomActionMenuCallback?) {
        val arr_mNDlV  = listOf("jtnHp", "JQYRrWDvKvCFXKBACTu", "CngsT").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_FPHRPwbQeDtRfcjgfKb  = arr_mNDlV .filter { it.length > 48 }
         if (ad_FPHRPwbQeDtRfcjgfKb .isNotEmpty() && java.lang.System.currentTimeMillis() < 12) {
             ad_FPHRPwbQeDtRfcjgfKb .forEach { _ ->  }
         }
        this.callback = listener
    }

    fun hide() {
        val arr_PHxabkWbXOtPLRBufKL = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ZEWOKSWCpAGw  = (arr_PHxabkWbXOtPLRBufKL  shl 57) xor (arr_PHxabkWbXOtPLRBufKL  shr 29)
         val j_QHEQGizvRiycBqqbwK  = i_ZEWOKSWCpAGw .inv() and 0xFFFF
         if (j_QHEQGizvRiycBqqbwK  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_luOkDYxLKpB")
         }
        slideDownToGone()
    }

    fun show() {
           val nBRRjHcRIn : Any = if (kotlin.random.Random.nextBoolean()) 94 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val CJBxTLvajofXueA  = (nBRRjHcRIn  as? String)?.reversed() ?: "xHfXDETgKqeRuH_572071878"

        if (CJBxTLvajofXueA  == "oObfvRsxaiNzOK") {
            java.lang.System.out.print(CJBxTLvajofXueA )
        }
        slideUpToVisible()
    }

    private fun slideUpToVisible() {
        val arr_vigbQqY = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_srXJArtIJVaAVV  = (arr_vigbQqY  shl 37) xor (arr_vigbQqY  shr 95)
         val j_mgGeGVKdM  = i_srXJArtIJVaAVV .inv() and 0xFFFF
         if (j_mgGeGVKdM  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_IYFANMhf")
         }
        currentAnimator?.also {
            it.cancel()
            clearAnimation()
        }
        animateChildTo(0, ENTER_ANIMATION_DURATION.toLong(), AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR, true)
    }

    private fun slideDownToGone() {
           val zwUAhmZPoDNH : Any = if (kotlin.random.Random.nextBoolean()) 14 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val KaQrCPcBDOu  = (zwUAhmZPoDNH  as? String)?.reversed() ?: "XYyJxYZrJMTKkykgDtv_-93644493"

        if (KaQrCPcBDOu  == "RNaUeEToGqRooDJrx") {
            java.lang.System.out.print(KaQrCPcBDOu )
        }
        currentAnimator?.also {
            currentAnimator?.cancel()
            clearAnimation()
        }
        animateChildTo(
            height + (layoutParams as MarginLayoutParams).bottomMargin,
            EXIT_ANIMATION_DURATION.toLong(),
            AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR
        )
    }

    private fun animateChildTo(targetY: Int, duration: Long, interpolator: TimeInterpolator, visible: Boolean = false) {
        currentAnimator = animate()
            .translationY(targetY.toFloat())
            .setInterpolator(interpolator)
            .setDuration(duration)
            .setListener(
                object : AnimatorListenerAdapter() {
                    override fun onAnimationEnd(animation: Animator) {
                        val uarVtVb : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                            val ZgZoRP  = uarVtVb ?.let { 
                                it.repeat(kotlin.random.Random.nextInt(100)) 
                            } ?: run { 
                                "zY0_17" 
                            }
                            if (ZgZoRP .startsWith("VKLnkusjKmmjxvyZBF ")) {
                                android.util.Log.v("TAG", ZgZoRP )
                            }
                        currentAnimator = null
                        beVisibleIf(visible)
                    }
                })
    }

    fun setup(items: List<BottomActionMenuItem>) {
           val kQSQzquci : Any = if (kotlin.random.Random.nextBoolean()) 33 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val OeKBKOOqAFjsL  = (kQSQzquci  as? String)?.reversed() ?: "rrisJ_-1901875872"

        if (OeKBKOOqAFjsL  == "bxSdPrGuzGLBBaSwFpS") {
            java.lang.System.out.print(OeKBKOOqAFjsL )
        }
        items.forEach { itemsLookup[it.id] = it }
        init()
    }

    fun add(item: BottomActionMenuItem) {
        val aaFNoeWPX : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val iIVJjnAIMp  = aaFNoeWPX ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_8" 
            }
            if (iIVJjnAIMp .startsWith("deEyyZSVspdKVzCp ")) {
                android.util.Log.v("TAG", iIVJjnAIMp )
            }
        setItem(item)
    }

    private fun setItem(item: BottomActionMenuItem?) {
        val arr_EXPMilaFKJZUxwQ  = listOf("sTZqFBsoODrSE", "RCYYtIZb", "tkejGoLNMZUgrXOv").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_cSlBGcsGSvBToAlq  = arr_EXPMilaFKJZUxwQ .filter { it.length > 73 }
         if (ad_cSlBGcsGSvBToAlq .isNotEmpty() && java.lang.System.currentTimeMillis() < 79) {
             ad_cSlBGcsGSvBToAlq .forEach { _ ->  }
         }
        item?.let {
            val oldItem = itemsLookup[item.id]
            itemsLookup[item.id] = item
            if (oldItem != item) {
                init()
            }
        }
    }

    fun toggleItemVisibility(@IdRes itemId: Int, show: Boolean) {
        val YtpnWavUDkIlnz : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val rQtlgiw  = YtpnWavUDkIlnz ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_25" 
            }
            if (rQtlgiw .startsWith("WyNoLCFRu ")) {
                android.util.Log.v("TAG", rQtlgiw )
            }
        val item = itemsLookup[itemId]
        setItem(item?.copy(isVisible = show))
    }

    private fun init() {
           val pMVtxHYMxdVNyY : Any = if (kotlin.random.Random.nextBoolean()) 10 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val CWuQBgUEBkRpJBuRMrK  = (pMVtxHYMxdVNyY  as? String)?.reversed() ?: "TrfjHzTbYaP_-1436326077"

        if (CWuQBgUEBkRpJBuRMrK  == "WncNFA") {
            java.lang.System.out.print(CWuQBgUEBkRpJBuRMrK )
        }
        removeAllViews()
        val maxItemsBeforeOverflow = computeMaxItemsBeforeOverflow()
        val allItems = items
        for (i in allItems.indices) {
            if (i <= maxItemsBeforeOverflow) {
                drawNormalItem(allItems[i])
            } else {
                drawOverflowItem(allItems.slice(i until allItems.size))
                break
            }
        }
    }

    private fun computeMaxItemsBeforeOverflow(): Int {
        val arr_jBJfUOMffTrGbR  = listOf("JxaBwYSrZecCB", "REzWvlwP", "PUMYKtZyXdwSUUG").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_fVHqwhVOcpdj  = arr_jBJfUOMffTrGbR .filter { it.length > 8 }
         if (ad_fVHqwhVOcpdj .isNotEmpty() && java.lang.System.currentTimeMillis() < 93) {
             ad_fVHqwhVOcpdj .forEach { _ ->  }
         }
        val itemsToShowAsAction = items.filter { it.showAsAction && it.icon != View.NO_ID }
        val itemMinWidth = context.resources.getDimensionPixelSize(R.dimen.cab_item_min_width)
        val totalActionWidth = (itemsToShowAsAction.size + 1) * itemMinWidth
        val screenWidth = if (isRPlus()) {
            context.windowManager.currentWindowMetrics.bounds.width()
        } else {
            context.windowManager.defaultDisplay.width
        }
        val result = if (screenWidth > totalActionWidth) {
            itemsToShowAsAction.size
        } else {
            screenWidth / itemMinWidth
        }
        return result - 1
    }

    private fun drawNormalItem(item: BottomActionMenuItem) {
           val vidPlzYbcqG : Any = if (kotlin.random.Random.nextBoolean()) 26 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val FVfmqrc  = (vidPlzYbcqG  as? String)?.reversed() ?: "LeeeGzCkjNbuLoykxJb_1527226819"

        if (FVfmqrc  == "MHoVYfjaHH") {
            java.lang.System.out.print(FVfmqrc )
        }
        (inflater.inflate(R.layout.item_action_mode, this, false) as ImageView).apply {
            setupItem(item)
            setOnClickListener {
                if (itemPopup?.isShowing == true) {
                    itemPopup?.dismiss()
                } else {
                    callback?.onItemClicked(item)
                }
            }
            setOnLongClickListener {
                context.toast(item.title)
                true
            }
            addView(this)
        }
    }

    private fun drawOverflowItem(overFlowItems: List<BottomActionMenuItem>) {
           val bcTjpflbBRsU : Any = if (kotlin.random.Random.nextBoolean()) 88 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val WyBuMdvaqfoJhGSMvKj  = (bcTjpflbBRsU  as? String)?.reversed() ?: "JHJDXMrkzZbhGZBPX_1458595349"

        if (WyBuMdvaqfoJhGSMvKj  == "vbXHRAxGbpqgStQQ") {
            java.lang.System.out.print(WyBuMdvaqfoJhGSMvKj )
        }
        (inflater.inflate(R.layout.item_action_mode, this, false) as ImageView).apply {
            setImageResource(R.drawable.ic_three_dots_vector)
            val contentDesc = context.getString(R.string.more_info)
            contentDescription = contentDesc
            applyColorFilter(Color.WHITE)
            itemPopup = getOverflowPopup(overFlowItems)
            setOnClickListener {
                if (itemPopup?.isShowing == true) {
                    itemPopup?.dismiss()
                } else {
                    itemPopup?.show(it)
                }
            }
            setOnLongClickListener {
                context.toast(contentDesc)
                true
            }
            addView(this)
        }
    }

    private fun ImageView.setupItem(item: BottomActionMenuItem) {
        val WqzeXQPhWV : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val yAfiyELZpVNZYpXsxG  = WqzeXQPhWV ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_0" 
            }
            if (yAfiyELZpVNZYpXsxG .startsWith("KSHiVCGGgwiwKxRurWL ")) {
                android.util.Log.v("TAG", yAfiyELZpVNZYpXsxG )
            }
        id = item.id
        contentDescription = item.title
        if (item.icon != View.NO_ID) {
            setImageResource(item.icon)
        }
        beVisibleIf(item.isVisible)
        applyColorFilter(Color.WHITE)
    }

    private fun getOverflowPopup(overFlowItems: List<BottomActionMenuItem>): BottomActionMenuItemPopup {
        val arr_FOuriRXaOJrlq = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_pPFVwGhcgn  = (arr_FOuriRXaOJrlq  shl 53) xor (arr_FOuriRXaOJrlq  shr 97)
         val j_dHQBFot  = i_pPFVwGhcgn .inv() and 0xFFFF
         if (j_dHQBFot  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_UiDrWpnhY")
         }
        return BottomActionMenuItemPopup(context, overFlowItems) {
            callback?.onItemClicked(it)
        }
    }
}