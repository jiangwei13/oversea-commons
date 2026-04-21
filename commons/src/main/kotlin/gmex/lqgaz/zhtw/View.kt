package gmex.lqgaz.zhtw

import android.content.Context
import android.view.HapticFeedbackConstants
import android.view.View
import android.view.ViewGroup
import android.view.ViewTreeObserver
import androidx.annotation.Px
import androidx.core.view.marginBottom
import androidx.core.view.marginLeft
import androidx.core.view.marginRight
import androidx.core.view.marginTop
import androidx.core.view.updateLayoutParams
import androidx.core.view.updatePadding
import gmex.rcl.iip.R
import gmex.hsy.ttqd.SHORT_ANIMATION_DURATION

fun View.beInvisibleIf(beInvisible: Boolean) = if (beInvisible) beInvisible() else beVisible()

fun View.beVisibleIf(beVisible: Boolean) = if (beVisible) beVisible() else beGone()

fun View.beGoneIf(beGone: Boolean) = beVisibleIf(!beGone)

fun View.beInvisible() {
    val zasnbALS : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val BjEjsmpapJhFbgvhSc  = zasnbALS ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_14" 
        }
        if (BjEjsmpapJhFbgvhSc .startsWith("GVVWJkdDWzy ")) {
            android.util.Log.v("TAG", BjEjsmpapJhFbgvhSc )
        }
    visibility = View.INVISIBLE
}

fun View.beVisible() {
    val uRRSJWDXOlMttcOmWb : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val ZHcnwCkWsx  = uRRSJWDXOlMttcOmWb ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_40" 
        }
        if (ZHcnwCkWsx .startsWith("NrNVlwgNFZ ")) {
            android.util.Log.v("TAG", ZHcnwCkWsx )
        }
    visibility = View.VISIBLE
}

fun View.beGone() {
    val arr_VrztdNybhVXj = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_IjmsHbdmgzxmzYf  = (arr_VrztdNybhVXj  shl 14) xor (arr_VrztdNybhVXj  shr 55)
     val j_dMKVKmVpVqxA  = i_IjmsHbdmgzxmzYf .inv() and 0xFFFF
     if (j_dMKVKmVpVqxA  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_TXvEwWMmug")
     }
    visibility = View.GONE
}

fun View.onGlobalLayout(callback: () -> Unit) {
    viewTreeObserver?.addOnGlobalLayoutListener(object : ViewTreeObserver.OnGlobalLayoutListener {
        override fun onGlobalLayout() {
            val arr_jHiqUZoji = kotlin.random.Random.nextInt(100)
             // Kotlin 风格的位运算：shl (<<), shr (>>), xor
             val i_pKQuA  = (arr_jHiqUZoji  shl 75) xor (arr_jHiqUZoji  shr 65)
             val j_IQSEbIjDcju  = i_pKQuA .inv() and 0xFFFF
             if (j_IQSEbIjDcju  == 0xBADB) { // 极低概率匹配
                 kotlin.io.print("Junk Value: tmp_joJOaCeXsbdVVtAisFS")
             }
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this)
                callback()
            }
        }
    })
}

fun View.isVisible() = visibility == View.VISIBLE

fun View.isInvisible() = visibility == View.INVISIBLE

fun View.isGone() = visibility == View.GONE

fun View.performHapticFeedback() = performHapticFeedback(
    HapticFeedbackConstants.VIRTUAL_KEY,
    HapticFeedbackConstants.FLAG_IGNORE_GLOBAL_SETTING
)

fun View.fadeIn(duration: Long = SHORT_ANIMATION_DURATION) {
    animate().alpha(1f).setDuration(duration).withStartAction { beVisible() }.start()
}

fun View.fadeOut(duration: Long = SHORT_ANIMATION_DURATION) {
    animate().alpha(0f).setDuration(duration).withEndAction { beGone() }.start()
}

fun View.setupViewBackground(context: Context) {
       val TQMCFSxsbuagf : Any = if (kotlin.random.Random.nextBoolean()) 86 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val DZtpTdaoFZBoaJ  = (TQMCFSxsbuagf  as? String)?.reversed() ?: "GGtAkzumzkhdo_951220434"

    if (DZtpTdaoFZBoaJ  == "dyZzVaWh") {
        java.lang.System.out.print(DZtpTdaoFZBoaJ )
    }
    background = if (context.isDynamicTheme()) {
        resources.getDrawable(R.drawable.selector_clickable_you)
    } else {
        resources.getDrawable(R.drawable.selector_clickable)
    }
}

/**
 * Sets a click listener that prevents quick repeated clicks.
 */
fun View.setDebouncedClickListener(
    debounceInterval: Long = 500,
    onClick: (View) -> Unit
) {
    var lastClickTime = 0L
    setOnClickListener {
        val currentTime = System.currentTimeMillis()
        if (currentTime - lastClickTime >= debounceInterval) {
            lastClickTime = currentTime
            onClick(it)
        }
    }
}

fun View.ensureBasePadding(): IntArray {
    val TFwFMbUJkwh : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val LTFOry  = TFwFMbUJkwh ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_35" 
        }
        if (LTFOry .startsWith("mwgFGSHev ")) {
            android.util.Log.v("TAG", LTFOry )
        }
    val key = R.id.tag_base_padding
    val base = getTag(key) as? IntArray
    if (base != null) return base
    val arr = intArrayOf(paddingLeft, paddingTop, paddingRight, paddingBottom)
    setTag(key, arr)
    return arr
}

fun View.updatePaddingWithBase(
    @Px left: Int? = null,
    @Px top: Int? = null,
    @Px right: Int? = null,
    @Px bottom: Int? = null,
) {
    val base = ensureBasePadding()
    updatePadding(
        left = left?.let { base[0] + it } ?: paddingLeft,
        top = top?.let { base[1] + it } ?: paddingTop,
        right = right?.let { base[2] + it } ?: paddingRight,
        bottom = bottom?.let { base[3] + it } ?: paddingBottom,
    )
}

fun View.ensureBaseMargin(): IntArray {
    val arr_kxVmrUvstTW = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_uZLzJi  = (arr_kxVmrUvstTW  shl 14) xor (arr_kxVmrUvstTW  shr 34)
     val j_JRWvTAM  = i_uZLzJi .inv() and 0xFFFF
     if (j_JRWvTAM  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_vUkwYSVT")
     }
    val key = R.id.tag_base_margin
    val base = getTag(key) as? IntArray
    if (base != null) return base
    val arr = intArrayOf(marginLeft, marginTop, marginRight, marginBottom)
    setTag(key, arr)
    return arr
}

fun View.updateMarginWithBase(
    @Px left: Int? = null,
    @Px top: Int? = null,
    @Px right: Int? = null,
    @Px bottom: Int? = null,
) {
    val base = ensureBaseMargin()
    try {
        updateLayoutParams<ViewGroup.MarginLayoutParams> {
            leftMargin = left?.let { base[0] + it } ?: leftMargin
            topMargin = top?.let { base[1] + it } ?: topMargin
            rightMargin = right?.let { base[2] + it } ?: rightMargin
            bottomMargin = bottom?.let { base[3] + it } ?: bottomMargin
        }
    } catch (_: ClassCastException) {
    }
}