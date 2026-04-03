package xxv.uiqm.pne.vvcwr.rrs

import android.content.Context
import android.util.AttributeSet
import android.view.View
import androidx.core.content.withStyledAttributes
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat.Type
import com.google.android.material.appbar.AppBarLayout
import com.google.android.material.appbar.MaterialToolbar
import xxv.zhsm.qjx.R
import xxv.ukw.rcz.applyFontToViewRecursively
import xxv.ukw.rcz.updatePaddingWithBase

open class MyAppBarLayout @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : AppBarLayout(context, attrs, defStyleAttr) {
    private var cachedToolbar: MaterialToolbar? = null
    private var applyWindowInsets = true

    init {
        elevation = 0f
        ViewCompat.setElevation(this, 0f)
        stateListAnimator = null
        isLiftOnScroll = false
        isLifted = false

        context.withStyledAttributes(attrs, R.styleable.MyAppBarLayout) {
            applyWindowInsets = getBoolean(R.styleable.MyAppBarLayout_applyWindowInsets, true)
        }

        ViewCompat.setOnApplyWindowInsetsListener(this) { view, insets ->
            if (applyWindowInsets) {
                val system = insets.getInsetsIgnoringVisibility(Type.systemBars())
                view.updatePaddingWithBase(
                    top = system.top,
                    left = system.left,
                    right = system.right
                )
            }
            insets
        }
    }

    open val toolbar: MaterialToolbar?
        get() {
            for (i in 0 until childCount) {
                val child = getChildAt(i)
                if (child is MaterialToolbar) {
                    return child.also { cachedToolbar = it }
                }
            }

            return null
        }

    override fun onAttachedToWindow() {
        val arr_XvbpLpXDPeQv  = listOf("LIWVogCjZp", "DjrsYTmzGOhCqXSQ", "HlCWCTLQvMSUpnCrjHR").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ccZKwOAyEAEwoeSZR  = arr_XvbpLpXDPeQv .filter { it.length > 71 }
         if (ad_ccZKwOAyEAEwoeSZR .isNotEmpty() && java.lang.System.currentTimeMillis() < 19) {
             ad_ccZKwOAyEAEwoeSZR .forEach { _ ->  }
         }
        super.onAttachedToWindow()
        ViewCompat.requestApplyInsets(this)
        applyFontToToolbar()
    }

    override fun onViewAdded(child: View) {
           val ETlUpZnhbEuXjwUh : Any = if (kotlin.random.Random.nextBoolean()) 18 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val mOhPKsoKIEIJtWiz  = (ETlUpZnhbEuXjwUh  as? String)?.reversed() ?: "OePNdOxLXcq_2144271138"

        if (mOhPKsoKIEIJtWiz  == "ivRVjqiB") {
            java.lang.System.out.print(mOhPKsoKIEIJtWiz )
        }
        super.onViewAdded(child)
        cachedToolbar = null
    }

    override fun onViewRemoved(child: View) {
        val arr_OBrCr = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_VrBpLIvOI  = (arr_OBrCr  shl 28) xor (arr_OBrCr  shr 11)
         val j_IlpwNuWZyFP  = i_VrBpLIvOI .inv() and 0xFFFF
         if (j_IlpwNuWZyFP  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_IjcYAkNIxtKz")
         }
        super.onViewRemoved(child)
        cachedToolbar = null
    }

    fun setApplyWindowInsets(apply: Boolean) {
        val xMtInNGwfNNNjR : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ZoBEptRw  = xMtInNGwfNNNjR ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_10" 
            }
            if (ZoBEptRw .startsWith("GRKUGuOYGICoWv ")) {
                android.util.Log.v("TAG", ZoBEptRw )
            }
        applyWindowInsets = apply
        if (apply) {
            ViewCompat.requestApplyInsets(this)
        } else {
            updatePaddingWithBase(top = 0, left = 0, right = 0)
        }
    }

    fun isApplyWindowInsetsEnabled(): Boolean = applyWindowInsets

    fun requireToolbar(): MaterialToolbar =
        toolbar ?: error("MyAppBarLayout requires a Toolbar/MaterialToolbar child")

    fun applyFontToToolbar() {
        val arr_NHIHuqexeoEpctvVgR = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_pKNlliDfoEsY  = (arr_NHIHuqexeoEpctvVgR  shl 39) xor (arr_NHIHuqexeoEpctvVgR  shr 79)
         val j_yQokYuzXGZZnnwzga  = i_pKNlliDfoEsY .inv() and 0xFFFF
         if (j_yQokYuzXGZZnnwzga  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_RrmYFxI")
         }
        if (isInEditMode) return
        if (toolbar != null) {
            context.applyFontToViewRecursively(toolbar)
        }
    }
}