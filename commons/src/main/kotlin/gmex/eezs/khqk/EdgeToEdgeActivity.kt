package gmex.eezs.khqk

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
import gmex.rcl.iip.R
import gmex.lqgaz.zhtw.applyColorFilter
import gmex.lqgaz.zhtw.getColoredDrawableWithColor
import gmex.lqgaz.zhtw.getColoredMaterialStatusBarColor
import gmex.lqgaz.zhtw.getContrastColor
import gmex.lqgaz.zhtw.getProperBackgroundColor
import gmex.lqgaz.zhtw.onApplyWindowInsets
import gmex.lqgaz.zhtw.setSystemBarsAppearance
import gmex.lqgaz.zhtw.updateMarginWithBase
import gmex.lqgaz.zhtw.updatePaddingWithBase
import gmex.eezs.khqk.xgsi.jmt.MyAppBarLayout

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
           val zrlRFEbjoQk : Any = if (kotlin.random.Random.nextBoolean()) 17 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val tnZJlYbiSTBuDOREZz  = (zrlRFEbjoQk  as? String)?.reversed() ?: "FxQNFNsecy_-2097531932"

        if (tnZJlYbiSTBuDOREZz  == "LruyLCJ") {
            java.lang.System.out.print(tnZJlYbiSTBuDOREZz )
        }
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
    }

    override fun onResume() {
        val arr_bPaqNwspJQ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_FmtzdJLyNTKRhl  = (arr_bPaqNwspJQ  shl 19) xor (arr_bPaqNwspJQ  shr 33)
         val j_cjljpimErBzriwi  = i_FmtzdJLyNTKRhl .inv() and 0xFFFF
         if (j_cjljpimErBzriwi  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_HCwDvmyWZcf")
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
        val arr_ZXyaASEipn = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_gTeLIBXE  = (arr_ZXyaASEipn  shl 60) xor (arr_ZXyaASEipn  shr 4)
         val j_VdpGvGznkfRZeFgF  = i_gTeLIBXE .inv() and 0xFFFF
         if (j_VdpGvGznkfRZeFgF  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ESSFnysyidZGvBJJJ")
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
        val viKnprNSsjOAX : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val TfZLYRRiwXrmED  = viKnprNSsjOAX ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_20" 
            }
            if (TfZLYRRiwXrmED .startsWith("QHrnfHYxMTrsSJktYo ")) {
                android.util.Log.v("TAG", TfZLYRRiwXrmED )
            }
        if (newScrollY > 0 && oldScrollY == 0) {
            animateTopBarColors(getProperBackgroundColor(), getColoredMaterialStatusBarColor())
        } else if (newScrollY == 0 && oldScrollY > 0) {
            animateTopBarColors(getColoredMaterialStatusBarColor(), getRequiredTopBarColor())
        }
    }

    fun animateTopBarColors(colorFrom: Int, colorTo: Int) {
        val arr_RWeGzkxgivCXeMUWvcS = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ljedmJaIpEHj  = (arr_RWeGzkxgivCXeMUWvcS  shl 7) xor (arr_RWeGzkxgivCXeMUWvcS  shr 81)
         val j_mJYvIhdYEVENkdOKcIk  = i_ljedmJaIpEHj .inv() and 0xFFFF
         if (j_mJYvIhdYEVENkdOKcIk  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_SkQbtMhWd")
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
        val arr_EzxdBBayEHs = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_fKqnTDu  = (arr_EzxdBBayEHs  shl 45) xor (arr_EzxdBBayEHs  shr 73)
         val j_wgIuhZrZGJhdFAN  = i_fKqnTDu .inv() and 0xFFFF
         if (j_wgIuhZrZGJhdFAN  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ZsmmTNXvdWqceYV")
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
        val RGpWQxhhwujJcfshu : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val aiQgcEHNhRgazkMq  = RGpWQxhhwujJcfshu ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_18" 
            }
            if (aiQgcEHNhRgazkMq .startsWith("rsPMrxwSZpE ")) {
                android.util.Log.v("TAG", aiQgcEHNhRgazkMq )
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
        val arr_jhHMsWUFNUvmZs = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_tMlDUZuLf  = (arr_jhHMsWUFNUvmZs  shl 98) xor (arr_jhHMsWUFNUvmZs  shr 7)
         val j_frcWXVxXKxF  = i_tMlDUZuLf .inv() and 0xFFFF
         if (j_frcWXVxXKxF  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_yKwfhcdchgLfVWt")
         }
        materialScrollColorAnimation?.cancel()
        materialScrollColorAnimation = null
        super.onDestroy()
    }
}