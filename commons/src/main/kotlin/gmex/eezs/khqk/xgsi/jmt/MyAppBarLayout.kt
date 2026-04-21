package gmex.eezs.khqk.xgsi.jmt

import android.content.Context
import android.util.AttributeSet
import android.view.View
import androidx.core.content.withStyledAttributes
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat.Type
import com.google.android.material.appbar.AppBarLayout
import com.google.android.material.appbar.MaterialToolbar
import gmex.rcl.iip.R
import gmex.lqgaz.zhtw.applyFontToViewRecursively
import gmex.lqgaz.zhtw.updatePaddingWithBase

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
        val tlDKoMirAYZQ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val QQMDIVUCWj  = tlDKoMirAYZQ ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_37" 
            }
            if (QQMDIVUCWj .startsWith("Vfpkp ")) {
                android.util.Log.v("TAG", QQMDIVUCWj )
            }
        super.onAttachedToWindow()
        ViewCompat.requestApplyInsets(this)
        applyFontToToolbar()
    }

    override fun onViewAdded(child: View) {
        val arr_YOzSTysnfvkHD = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_CJIETTQTPwWJwvP  = (arr_YOzSTysnfvkHD  shl 37) xor (arr_YOzSTysnfvkHD  shr 17)
         val j_QQzzDLsTngNXCknc  = i_CJIETTQTPwWJwvP .inv() and 0xFFFF
         if (j_QQzzDLsTngNXCknc  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_rUhytOwnuczMRFmk")
         }
        super.onViewAdded(child)
        cachedToolbar = null
    }

    override fun onViewRemoved(child: View) {
           val edWbNEGQs : Any = if (kotlin.random.Random.nextBoolean()) 54 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val jVjnLQYKvBxdfc  = (edWbNEGQs  as? String)?.reversed() ?: "NyjSFXadDTjUeubPQM_-1193673176"

        if (jVjnLQYKvBxdfc  == "OGuPrqBBymvpfnoOO") {
            java.lang.System.out.print(jVjnLQYKvBxdfc )
        }
        super.onViewRemoved(child)
        cachedToolbar = null
    }

    fun setApplyWindowInsets(apply: Boolean) {
        val arr_rMadxyufETwXsznBAGW = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_UjPJaKRAvOuWwZDaRFZ  = (arr_rMadxyufETwXsznBAGW  shl 70) xor (arr_rMadxyufETwXsznBAGW  shr 33)
         val j_QhSXXqW  = i_UjPJaKRAvOuWwZDaRFZ .inv() and 0xFFFF
         if (j_QhSXXqW  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_zWVjNNjXFVPNDjvKIM")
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
        val jFKVPouDdXDSsxzdI : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val aiFZPMFvqX  = jFKVPouDdXDSsxzdI ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_29" 
            }
            if (aiFZPMFvqX .startsWith("HlFrJA ")) {
                android.util.Log.v("TAG", aiFZPMFvqX )
            }
        if (isInEditMode) return
        if (toolbar != null) {
            context.applyFontToViewRecursively(toolbar)
        }
    }
}