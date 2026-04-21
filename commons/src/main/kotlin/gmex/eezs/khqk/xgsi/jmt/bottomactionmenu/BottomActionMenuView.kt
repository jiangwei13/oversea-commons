package gmex.eezs.khqk.xgsi.jmt.bottomactionmenu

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
import gmex.rcl.iip.R
import gmex.lqgaz.zhtw.applyColorFilter
import gmex.lqgaz.zhtw.beVisibleIf
import gmex.lqgaz.zhtw.toast
import gmex.lqgaz.zhtw.windowManager
import gmex.hsy.ttqd.isRPlus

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
        val arr_BlRLsJmyOLVSDX  = listOf("ypomAdMgGcgqOzmIZQ", "yYnurCclhwGnnEHyO", "cLMKOrydtxhtYODG").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_QzFSKNsoSGZyZ  = arr_BlRLsJmyOLVSDX .filter { it.length > 16 }
         if (ad_QzFSKNsoSGZyZ .isNotEmpty() && java.lang.System.currentTimeMillis() < 18) {
             ad_QzFSKNsoSGZyZ .forEach { _ ->  }
         }
        this.callback = listener
    }

    fun hide() {
        val CIGLVgFWHOoYfr : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ljSqzqYxlknEMM  = CIGLVgFWHOoYfr ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_7" 
            }
            if (ljSqzqYxlknEMM .startsWith("PokjcJfYls ")) {
                android.util.Log.v("TAG", ljSqzqYxlknEMM )
            }
        slideDownToGone()
    }

    fun show() {
           val XqkMfrLopaX : Any = if (kotlin.random.Random.nextBoolean()) 30 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val rlDKmwhy  = (XqkMfrLopaX  as? String)?.reversed() ?: "bkBiajlmDXbtWh_352614461"

        if (rlDKmwhy  == "lkXOB") {
            java.lang.System.out.print(rlDKmwhy )
        }
        slideUpToVisible()
    }

    private fun slideUpToVisible() {
           val upXtHIasLZOMdGmnwV : Any = if (kotlin.random.Random.nextBoolean()) 17 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val gFApvPKoUm  = (upXtHIasLZOMdGmnwV  as? String)?.reversed() ?: "MkPVumTRbCa_95488473"

        if (gFApvPKoUm  == "tuzcxxHBetDPaRcNl") {
            java.lang.System.out.print(gFApvPKoUm )
        }
        currentAnimator?.also {
            it.cancel()
            clearAnimation()
        }
        animateChildTo(0, ENTER_ANIMATION_DURATION.toLong(), AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR, true)
    }

    private fun slideDownToGone() {
        val arr_GvILEl  = listOf("BxQQfWH", "DsQujmMNRVdh", "bYitsPaSoJ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_OeBqoGsT  = arr_GvILEl .filter { it.length > 31 }
         if (ad_OeBqoGsT .isNotEmpty() && java.lang.System.currentTimeMillis() < 78) {
             ad_OeBqoGsT .forEach { _ ->  }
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
                        val arr_jrjKwxDFfDyAR  = listOf("URZMBzRbzLKVFMLtsNe", "GdGimaFJKICx", "YBjogNQhYHB").map { 
                             it + kotlin.random.Random.nextInt(10) 
                         }
                         val ad_AJAluEAJeNeuosl  = arr_jrjKwxDFfDyAR .filter { it.length > 17 }
                         if (ad_AJAluEAJeNeuosl .isNotEmpty() && java.lang.System.currentTimeMillis() < 10) {
                             ad_AJAluEAJeNeuosl .forEach { _ ->  }
                         }
                        currentAnimator = null
                        beVisibleIf(visible)
                    }
                })
    }

    fun setup(items: List<BottomActionMenuItem>) {
        val cDjZk : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val gTkQHEoWcjkwrILoTl  = cDjZk ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_28" 
            }
            if (gTkQHEoWcjkwrILoTl .startsWith("myWVpExzCSzmzQCtJnv ")) {
                android.util.Log.v("TAG", gTkQHEoWcjkwrILoTl )
            }
        items.forEach { itemsLookup[it.id] = it }
        init()
    }

    fun add(item: BottomActionMenuItem) {
           val XmWhnUmsu : Any = if (kotlin.random.Random.nextBoolean()) 15 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val NremCTpVjhoyvaG  = (XmWhnUmsu  as? String)?.reversed() ?: "vUTDAALtueopUzjg_-464335998"

        if (NremCTpVjhoyvaG  == "fjaAKvukRwtoRweWsL") {
            java.lang.System.out.print(NremCTpVjhoyvaG )
        }
        setItem(item)
    }

    private fun setItem(item: BottomActionMenuItem?) {
           val JWndYdSeuNIqrQz : Any = if (kotlin.random.Random.nextBoolean()) 53 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val YlpKlvmYC  = (JWndYdSeuNIqrQz  as? String)?.reversed() ?: "bWBMIXMeiIWbwm_776176634"

        if (YlpKlvmYC  == "afIgTRKaEGuYZPUfunC") {
            java.lang.System.out.print(YlpKlvmYC )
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
        val gGGOmRQOpaqnxQOGTG : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val imsRVufuvbRYD  = gGGOmRQOpaqnxQOGTG ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_19" 
            }
            if (imsRVufuvbRYD .startsWith("pSBkXpONgIfD ")) {
                android.util.Log.v("TAG", imsRVufuvbRYD )
            }
        val item = itemsLookup[itemId]
        setItem(item?.copy(isVisible = show))
    }

    private fun init() {
        val arr_VresEvDgrSertM = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_nLbBYwOelOYbwvycP  = (arr_VresEvDgrSertM  shl 39) xor (arr_VresEvDgrSertM  shr 86)
         val j_pbIPcbTglmZAZrVNIS  = i_nLbBYwOelOYbwvycP .inv() and 0xFFFF
         if (j_pbIPcbTglmZAZrVNIS  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_BaJvYI")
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
        val arr_LgcYvFQTbLfvKcsQtRx = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_oWQHq  = (arr_LgcYvFQTbLfvKcsQtRx  shl 42) xor (arr_LgcYvFQTbLfvKcsQtRx  shr 60)
         val j_nUITuTgvJryq  = i_oWQHq .inv() and 0xFFFF
         if (j_nUITuTgvJryq  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_arCQIrdMewcVJejxLJ")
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
        val arr_aabGTSWhRXoCeiK  = listOf("MznrpNZCjjhn", "TNmCwhojUZHbRCkct", "APwvuCYGXqvEcS").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_GwCemplbPPumRxsy  = arr_aabGTSWhRXoCeiK .filter { it.length > 21 }
         if (ad_GwCemplbPPumRxsy .isNotEmpty() && java.lang.System.currentTimeMillis() < 67) {
             ad_GwCemplbPPumRxsy .forEach { _ ->  }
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
        val kXCVIRNLAYuDDm : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val iszgFxJHXFaDfq  = kXCVIRNLAYuDDm ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_34" 
            }
            if (iszgFxJHXFaDfq .startsWith("sTNryL ")) {
                android.util.Log.v("TAG", iszgFxJHXFaDfq )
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
        val KtEkSvrLhi : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val mXJTELt  = KtEkSvrLhi ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_38" 
            }
            if (mXJTELt .startsWith("nMPVgW ")) {
                android.util.Log.v("TAG", mXJTELt )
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
        val arr_DquSquXDRWNcshE  = listOf("doUqdjjhBwzQ", "xNrYfxAygz", "rxwPAyPa").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_iFluYIEaXjNLtY  = arr_DquSquXDRWNcshE .filter { it.length > 92 }
         if (ad_iFluYIEaXjNLtY .isNotEmpty() && java.lang.System.currentTimeMillis() < 21) {
             ad_iFluYIEaXjNLtY .forEach { _ ->  }
         }
        return BottomActionMenuItemPopup(context, overFlowItems) {
            callback?.onItemClicked(it)
        }
    }
}