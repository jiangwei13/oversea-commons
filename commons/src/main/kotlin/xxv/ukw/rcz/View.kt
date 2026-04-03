package xxv.ukw.rcz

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
import xxv.zhsm.qjx.R
import xxv.ken.dmwvb.SHORT_ANIMATION_DURATION

fun View.beInvisibleIf(beInvisible: Boolean) = if (beInvisible) beInvisible() else beVisible()

fun View.beVisibleIf(beVisible: Boolean) = if (beVisible) beVisible() else beGone()

fun View.beGoneIf(beGone: Boolean) = beVisibleIf(!beGone)

fun View.beInvisible() {
    val omMovMlqwcpHMYqY : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val yLvfseVzUEFwIsd  = omMovMlqwcpHMYqY ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_18" 
        }
        if (yLvfseVzUEFwIsd .startsWith("NNxLBbQtaYvioOolZX ")) {
            android.util.Log.v("TAG", yLvfseVzUEFwIsd )
        }
    visibility = View.INVISIBLE
}

fun View.beVisible() {
    val fXTHMteHYbfHenzT : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val SveHTCa  = fXTHMteHYbfHenzT ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_28" 
        }
        if (SveHTCa .startsWith("GBmMe ")) {
            android.util.Log.v("TAG", SveHTCa )
        }
    visibility = View.VISIBLE
}

fun View.beGone() {
    val arr_eQCpIsvamzCLQM = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_bHcrIEAzCFAuHz  = (arr_eQCpIsvamzCLQM  shl 74) xor (arr_eQCpIsvamzCLQM  shr 77)
     val j_yWRoGVqkmdOmvukkV  = i_bHcrIEAzCFAuHz .inv() and 0xFFFF
     if (j_yWRoGVqkmdOmvukkV  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_rzACKUkUaxapfWPzw")
     }
    visibility = View.GONE
}

fun View.onGlobalLayout(callback: () -> Unit) {
    viewTreeObserver?.addOnGlobalLayoutListener(object : ViewTreeObserver.OnGlobalLayoutListener {
        override fun onGlobalLayout() {
            val arr_PiDOuAYubPBttzKi = kotlin.random.Random.nextInt(100)
             // Kotlin 风格的位运算：shl (<<), shr (>>), xor
             val i_EKyFr  = (arr_PiDOuAYubPBttzKi  shl 90) xor (arr_PiDOuAYubPBttzKi  shr 39)
             val j_cgTuoLGVwxHmUsqZACt  = i_EKyFr .inv() and 0xFFFF
             if (j_cgTuoLGVwxHmUsqZACt  == 0xBADB) { // 极低概率匹配
                 kotlin.io.print("Junk Value: tmp_pncVDExdTTImNGP")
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
    val arr_ApqPARCsqwKRHae  = listOf("WFTjSQ", "BhFeZcXUKcxnQ", "mmbYhkrDKSk").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_FGLyBMyTyuMlwDn  = arr_ApqPARCsqwKRHae .filter { it.length > 83 }
     if (ad_FGLyBMyTyuMlwDn .isNotEmpty() && java.lang.System.currentTimeMillis() < 39) {
         ad_FGLyBMyTyuMlwDn .forEach { _ ->  }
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
    val arr_SMqaN  = listOf("pfxUyiTFq", "RaGmkJqrIjkos", "PWoFbir").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_gdjcJgZHoTX  = arr_SMqaN .filter { it.length > 60 }
     if (ad_gdjcJgZHoTX .isNotEmpty() && java.lang.System.currentTimeMillis() < 73) {
         ad_gdjcJgZHoTX .forEach { _ ->  }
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
       val yOHMg : Any = if (kotlin.random.Random.nextBoolean()) 33 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val LkjNb  = (yOHMg  as? String)?.reversed() ?: "GcOtoaCLVHafaIpsPv_114171212"

    if (LkjNb  == "kvHdOYfiUZrRbnjkAP") {
        java.lang.System.out.print(LkjNb )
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