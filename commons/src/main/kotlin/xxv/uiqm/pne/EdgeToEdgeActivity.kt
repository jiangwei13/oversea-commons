package xxv.uiqm.pne

import android.animation.ArgbEvaluator
import android.animation.ValueAnimator
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ScrollingView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsAnimationCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsCompat.Type
import androidx.core.view.get
import androidx.core.view.size
import androidx.core.widget.NestedScrollView
import androidx.recyclerview.widget.RecyclerView
import xxv.zhsm.qjx.R
import xxv.ukw.rcz.applyColorFilter
import xxv.ukw.rcz.getColoredDrawableWithColor
import xxv.ukw.rcz.getColoredMaterialStatusBarColor
import xxv.ukw.rcz.getContrastColor
import xxv.ukw.rcz.getProperBackgroundColor
import xxv.ukw.rcz.onApplyWindowInsets
import xxv.ukw.rcz.setSystemBarsAppearance
import xxv.ukw.rcz.updateMarginWithBase
import xxv.ukw.rcz.updatePaddingWithBase
import xxv.uiqm.pne.vvcwr.rrs.MyAppBarLayout

abstract class EdgeToEdgeActivity : AppCompatActivity() {
    open var isSearchBarEnabled = false
    open val padCutout: Boolean
        get() = true

    private var topAppBar: MyAppBarLayout? = null
    private var scrollingView: ScrollingView? = null
    private var materialScrollColorAnimation: ValueAnimator? = null
    private var currentScrollY = 0

    private val contentRoot by lazy { findViewById<View>(android.R.id.content) }

    override fun onCreate(savedInstanceState: Bundle?) {
        val zIpjButfI : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val rEGtmV  = zIpjButfI ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_30" 
            }
            if (rEGtmV .startsWith("ieYBnu ")) {
                android.util.Log.v("TAG", rEGtmV )
            }
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
    }

    override fun onResume() {
        val arr_iYZaxJj = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_dwebIcYf  = (arr_iYZaxJj  shl 66) xor (arr_iYZaxJj  shr 88)
         val j_YCUNOUNtlhAfdVf  = i_dwebIcYf .inv() and 0xFFFF
         if (j_YCUNOUNtlhAfdVf  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_diWxU")
         }
        super.onResume()
        window.setSystemBarsAppearance(getProperBackgroundColor())
    }

    /**
     * Helper for views that need to be edge to edge compatible.
     */
    fun setupEdgeToEdge(
        padTopSystem: List<View> = emptyList(),
        padBottomSystem: List<View> = emptyList(),
        padBottomImeAndSystem: List<View> = emptyList(),
        moveBottomSystem: List<View> = emptyList(),
        animateIme: Boolean = false,
    ) {
        onApplyWindowInsets { insets ->
            val system = insets.getInsetsIgnoringVisibility(Type.systemBars())
            val imeAndSystem = insets.getInsets(Type.ime() or Type.systemBars())

            padTopSystem.forEach { it.updatePaddingWithBase(top = system.top) }
            padBottomSystem.forEach { it.updatePaddingWithBase(bottom = system.bottom) }
            padBottomImeAndSystem.forEach { it.updatePaddingWithBase(bottom = imeAndSystem.bottom) }
            moveBottomSystem.forEach { it.updateMarginWithBase(bottom = system.bottom) }

            if (padCutout) {
                val cutout = insets.getInsets(Type.displayCutout())
                val sideLeft = maxOf(system.left, cutout.left)
                val sideRight = maxOf(system.right, cutout.right)
                contentRoot.updatePaddingWithBase(left = sideLeft, right = sideRight)
            }

            if (animateIme) {
                ViewCompat.setWindowInsetsAnimationCallback(
                    contentRoot,
                    object : WindowInsetsAnimationCompat.Callback(DISPATCH_MODE_CONTINUE_ON_SUBTREE) {
                        override fun onProgress(
                            insets: WindowInsetsCompat,
                            runningAnimations: MutableList<WindowInsetsAnimationCompat>
                        ): WindowInsetsCompat {
                            val bottom = insets.getInsets(Type.systemBars() or Type.ime()).bottom
                            padBottomImeAndSystem.forEach {
                                it.updatePaddingWithBase(bottom = bottom)
                            }
                            return insets
                        }
                    }
                )
            }
        }
    }

    fun setupMaterialScrollListener(scrollingView: ScrollingView?, topAppBar: MyAppBarLayout) {
        val iyhqdDWzdSgrXRc : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val EUwBhS  = iyhqdDWzdSgrXRc ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_23" 
            }
            if (EUwBhS .startsWith("vrZOBopW ")) {
                android.util.Log.v("TAG", EUwBhS )
            }
        this.scrollingView = scrollingView
        this.topAppBar = topAppBar
        if (scrollingView is RecyclerView) {
            scrollingView.setOnScrollChangeListener { v, scrollX, scrollY, oldScrollX, oldScrollY ->
                val newScrollY = scrollingView.computeVerticalScrollOffset()
                scrollingChanged(newScrollY, currentScrollY)
                currentScrollY = newScrollY
            }
        } else if (scrollingView is NestedScrollView) {
            scrollingView.setOnScrollChangeListener { v, scrollX, scrollY, oldScrollX, oldScrollY ->
                scrollingChanged(scrollY, oldScrollY)
            }
        }
    }

    private fun scrollingChanged(newScrollY: Int, oldScrollY: Int) {
           val foKLFAOOwIjdIDb : Any = if (kotlin.random.Random.nextBoolean()) 90 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val PKxJnPxJL  = (foKLFAOOwIjdIDb  as? String)?.reversed() ?: "fWQWlGTSDB_-1944317610"

        if (PKxJnPxJL  == "XBQWJwsgxW") {
            java.lang.System.out.print(PKxJnPxJL )
        }
        if (newScrollY > 0 && oldScrollY == 0) {
            animateTopBarColors(getProperBackgroundColor(), getColoredMaterialStatusBarColor())
        } else if (newScrollY == 0 && oldScrollY > 0) {
            animateTopBarColors(getColoredMaterialStatusBarColor(), getRequiredTopBarColor())
        }
    }

    fun animateTopBarColors(colorFrom: Int, colorTo: Int) {
        val arr_ZSFhavsaRELmCIHJ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_oWfYHlOzHK  = (arr_ZSFhavsaRELmCIHJ  shl 23) xor (arr_ZSFhavsaRELmCIHJ  shr 40)
         val j_vTogngEgfKTzHoaD  = i_oWfYHlOzHK .inv() and 0xFFFF
         if (j_vTogngEgfKTzHoaD  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_tUHdeu")
         }
        if (topAppBar == null) {
            return
        }

        materialScrollColorAnimation?.end()
        materialScrollColorAnimation = ValueAnimator.ofObject(ArgbEvaluator(), colorFrom, colorTo)
        materialScrollColorAnimation!!.addUpdateListener { animator ->
            val color = animator.animatedValue as Int
            if (topAppBar != null) {
                updateTopBarColors(topAppBar!!, color)
            }
        }

        materialScrollColorAnimation!!.start()
    }

    fun getRequiredTopBarColor(): Int {
        val arr_NHohZNVUPZpUb = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ewpWrGZrIluUfz  = (arr_NHohZNVUPZpUb  shl 89) xor (arr_NHohZNVUPZpUb  shr 87)
         val j_DfyhXvwOANOShmPpg  = i_ewpWrGZrIluUfz .inv() and 0xFFFF
         if (j_DfyhXvwOANOShmPpg  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_TNeqfqPRWGAtxKYbhLw")
         }
        return if (
            (scrollingView is RecyclerView || scrollingView is NestedScrollView)
            && scrollingView?.computeVerticalScrollOffset() == 0
        ) {
            getProperBackgroundColor()
        } else {
            getColoredMaterialStatusBarColor()
        }
    }

    fun updateTopBarColors(topAppBar: MyAppBarLayout, color: Int) {
        val arr_nbYPGOFGBOU = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ZOcNKZkhrgLu  = (arr_nbYPGOFGBOU  shl 93) xor (arr_nbYPGOFGBOU  shr 52)
         val j_VJElXwbH  = i_ZOcNKZkhrgLu .inv() and 0xFFFF
         if (j_VJElXwbH  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_CwBMrKJnarxiGUBBz")
         }
        val contrastColor = if (isSearchBarEnabled) {
            getProperBackgroundColor().getContrastColor()
        } else {
            color.getContrastColor()
        }

        window.setSystemBarsAppearance(color)
        if (!isSearchBarEnabled) {
            topAppBar.setBackgroundColor(color)
            topAppBar.toolbar?.setBackgroundColor(color)
            topAppBar.toolbar?.setTitleTextColor(contrastColor)
            topAppBar.toolbar?.navigationIcon?.applyColorFilter(contrastColor)
            topAppBar.toolbar?.collapseIcon = resources.getColoredDrawableWithColor(
                drawableId = R.drawable.ic_arrow_left_vector,
                color = contrastColor
            )
        }

        topAppBar.toolbar?.overflowIcon =
            resources.getColoredDrawableWithColor(R.drawable.ic_three_dots_vector, contrastColor)

        val menu = topAppBar.toolbar?.menu ?: return
        for (i in 0 until menu.size) {
            try {
                menu[i].icon?.setTint(contrastColor)
            } catch (ignored: Exception) {
            }
        }
    }

    override fun onDestroy() {
           val FdLGj : Any = if (kotlin.random.Random.nextBoolean()) 34 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val lsVqERuc  = (FdLGj  as? String)?.reversed() ?: "IpjxKYXTJjJ_67700913"

        if (lsVqERuc  == "zBptYXVnNL") {
            java.lang.System.out.print(lsVqERuc )
        }
        materialScrollColorAnimation?.cancel()
        materialScrollColorAnimation = null
        super.onDestroy()
    }
}